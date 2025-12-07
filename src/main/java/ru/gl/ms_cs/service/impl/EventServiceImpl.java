package ru.gl.ms_cs.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import ru.gl.ms_cs.dto.auth.LoginRequestDto;
import ru.gl.ms_cs.dto.event.EventDto;
import ru.gl.ms_cs.dto.event.EventTypeDto;
import ru.gl.ms_cs.entity.Event;
import ru.gl.ms_cs.entity.Server;
import ru.gl.ms_cs.entity.User;
import ru.gl.ms_cs.enums.EventSortType;
import ru.gl.ms_cs.enums.EventType;
import ru.gl.ms_cs.exception.BadRequestException;
import ru.gl.ms_cs.exception.RecordNotFoundException;
import ru.gl.ms_cs.mapper.EventMapper;
import ru.gl.ms_cs.notification.NotificationDeliveryScheduler;
import ru.gl.ms_cs.repository.EventRep;
import ru.gl.ms_cs.repository.ServerRep;
import ru.gl.ms_cs.service.EventService;
import ru.gl.ms_cs.service.SecurityService;
import ru.gl.ms_cs.service.ServerLogService;
import ru.gl.ms_cs.service.UserToEventConfigService;
import ru.gl.ms_cs.util.DeliveryBox;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

@Service
public class EventServiceImpl implements EventService {

    private static final Logger log = LoggerFactory.getLogger(EventServiceImpl.class);
    private final EventRep eventRep;
    private final EventMapper eventMapper;
    private final SecurityService securityService;
    private final ServerRep serverRep;
    private final UserToEventConfigService userToEventConfigService;
    private final ServerLogService serverLogService;
    private final NotificationDeliveryScheduler notificationScheduler;

    public EventServiceImpl(
            EventRep eventRep,
            EventMapper eventMapper,
            SecurityService securityService,
            ServerRep serverRep,
            UserToEventConfigService userToEventConfigService,
            ServerLogService serverLogService,
            NotificationDeliveryScheduler notificationScheduler) {
        this.eventRep = eventRep;
        this.eventMapper = eventMapper;
        this.securityService = securityService;
        this.serverRep = serverRep;
        this.userToEventConfigService = userToEventConfigService;
        this.serverLogService = serverLogService;
        this.notificationScheduler = notificationScheduler;
    }

    @Transactional(readOnly = true)
    @Override
    public List<EventDto> getAll() {
        return eventRep.findAll().stream()
                .sorted(Comparator.comparing(Event::getCreated))
                .map(eventMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    @Override
    public List<EventTypeDto> getEventTypes() {
        return Arrays.stream(EventType.values())
                .map(type -> new EventTypeDto(type.name(), type.getDescription()))
                .toList();
    }

    @Transactional(readOnly = true)
    @Override
    public List<EventSortType> getSortTypes() {
        return Arrays.stream(EventSortType.values()).toList();
    }

    @Transactional(readOnly = true)
    @Override
    public Page<EventDto> getEventsPaged(int page, int size, EventSortType sortType) {
//        securityService.ensureAdmin();

        Sort sort = switch (sortType) {
            case ID_ASC -> Sort.by("id").ascending();
            case ID_DESC -> Sort.by("id").descending();
        };

        PageRequest pageRequest = PageRequest.of(page, size, sort);
        Page<Event> responsePage = eventRep.findAll(pageRequest);
        return responsePage.map(eventMapper::toDto);
    }

    @Transactional
    @Override
    public Event createEvent(EventDto eventDto) {
        if (eventDto == null) throw new BadRequestException("Ошибка: отсутствует событие");

        Server server = null;
        if (eventDto.getServerId() != null) {
            server = serverRep
                    .findById(eventDto.getServerId())
                    .orElseThrow(() -> new RecordNotFoundException("Сервер не найден"));
        }

        Event event = eventMapper.toEntity(eventDto);
        eventRep.save(event);
        serverLogService.logCreation(event);
        log.info("Зарегистрировано событие: N={}, сервер={}, тип={}",
                event.getId(),
                server != null ? server.getName() : "ЦС-ПУ",
                event.getType());

        // определяем подписчиков события и ставим событие в очередь на отправку уведомлений
        List<User> users = userToEventConfigService.findRecipientsByEventConfigId(event.getId());

        // если никто не подписан на этот тип событий, то сразу помечаем, что отправки уведомлений завершены (их не будет)
        if (users.isEmpty()) {
            log.info("У события N{} отсутствуют подписчики.", event.getId());
            event.setSent(true);
            eventRep.save(event);
        } else {
            notificationScheduler.submit(new DeliveryBox(event, users));
        }

        return event;
    }

    @Transactional
    @Override
    public void markEventDeliveryCompleted(Long eventId) {
        Event event = eventRep.findById(eventId)
                .orElseThrow(() -> new RecordNotFoundException("Событие не найдено"));
        Event eventBeforeChanges = new Event(event);

        if (!event.isSent()) {
            event.setSent(true);
            eventRep.save(event);
            serverLogService.logUpdate(eventBeforeChanges, event);
            log.info("Событие N{} помечено как завершившее процедуру отправок", eventId);
        }
    }

    @Transactional(readOnly = true)
    @Override
    public EventDto getEventById(Long id) {

        Event event = eventRep
                .findById(id)
                .orElseThrow(() -> new RecordNotFoundException("Событие не найдено"));

        EventDto eventDto = eventMapper.toDto(event);

        log.info("Событие N{} успешно найдено", id);
        return eventDto;
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @Override
    public void createAuthorizationEvent(LoginRequestDto request, boolean successful) {
        EventDto eventDto = new EventDto();
        eventDto.setServerId(null);
        eventDto.setServerName("ЦС-ПУ");
        eventDto.setCreated(LocalDateTime.now());

        String note = (successful
                ? "Успешная авторизация "
                : "Неудачная попытка авторизации ")
                + " на ЦС. Логин: " + request.getLogin();

        eventDto.setNote(note);
        eventDto.setSent(false);

        EventType eventType = successful
                ? EventType.AUTH_SUCCESS
                : EventType.AUTH_FAILED;

        EventTypeDto eventTypeDto = new EventTypeDto(eventType.name(), eventType.getDescription());
        eventDto.setType(eventTypeDto);

        // создаем Event, сгружаем его планировщикам
        createEvent(eventDto);
    }
}
