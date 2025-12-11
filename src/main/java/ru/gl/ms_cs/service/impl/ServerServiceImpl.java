package ru.gl.ms_cs.service.impl;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.gl.ms_cs.dto.server.ServerDto;
import ru.gl.ms_cs.entity.Customer;
import ru.gl.ms_cs.entity.Server;
import ru.gl.ms_cs.exception.BadRequestException;
import ru.gl.ms_cs.exception.ConflictException;
import ru.gl.ms_cs.exception.ForbiddenException;
import ru.gl.ms_cs.exception.RecordNotFoundException;
import ru.gl.ms_cs.mapper.ServerMapper;
import ru.gl.ms_cs.repository.CustomerRep;
import ru.gl.ms_cs.repository.ServerRep;
import ru.gl.ms_cs.service.SecurityService;
import ru.gl.ms_cs.service.ServerService;
import ru.gl.ms_cs.util.StringUtils;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class ServerServiceImpl implements ServerService {

    private static final Logger log = LoggerFactory.getLogger(ServerServiceImpl.class);
    private final SecurityService securityService;
    private final ServerRep serverRep;
    private final CustomerRep customerRep;
    private final ServerMapper serverMapper;
    private final ServerLogServiceImpl serverLogService;

    @Autowired
    public ServerServiceImpl(
            SecurityService securityService,
            ServerRep serverRep,
            CustomerRep customerRep,
            ServerMapper serverMapper,
            ServerLogServiceImpl serverLogService) {
        this.securityService = securityService;
        this.serverRep = serverRep;
        this.customerRep = customerRep;
        this.serverMapper = serverMapper;
        this.serverLogService = serverLogService;
    }

    @Transactional(readOnly = true)
    @Override
    public List<ServerDto> getServers() {
//        securityService.ensureAdmin();

        return serverRep.findAll()
                .stream()
                .sorted(Comparator.comparing(Server::getId))
                .map(serverMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    @Override
    public ServerDto getServer(Long id) {
//        securityService.ensureAdmin();

        Server server = serverRep.findById(id).orElseThrow(() -> new RecordNotFoundException("Сервер не найден"));
        return serverMapper.toDto(server);
    }

    @Transactional
    @Override
    public Long createServer(ServerDto serverDto) {
        securityService.ensureAdmin();
        validate(serverDto);

        if (serverRep.existsByIpAndPort(serverDto.getIp(), serverDto.getPort())) {
            throw new ConflictException("Сервер с таким сокетом уже существует");
        }

        Server server = serverMapper.toEntity(serverDto);
        serverRep.save(server);
        serverLogService.logCreation(server);

        return server.getId();
    }

    @Transactional
    @Override
    public void updateServer(ServerDto serverDto) {
        securityService.ensureAdmin();
        validate(serverDto);

        if (serverRep.existsByIpAndPortAndIdNot(serverDto.getIp(), serverDto.getPort(), serverDto.getId())) {
            throw new ConflictException("Сервер с таким сокетом уже существует");
        }

        Server server = serverRep
                .findById(serverDto.getId())
                .orElseThrow(() -> new RecordNotFoundException("Сервер не найден"));
        Server serverBeforeChanges = new Server(server);
        Customer customer = customerRep
                .findById(serverDto.getCustomer().getId())
                .orElseThrow(() -> new RecordNotFoundException("Клиент не найден"));

        server.setActive(serverDto.isActive());
        server.setCustomer(customer);
        server.setIp(serverDto.getIp());
        server.setHostname(serverDto.getHostname());
        server.setPort(serverDto.getPort());
        server.setName(serverDto.getName());

        serverRep.save(server);
        serverLogService.logUpdate(serverBeforeChanges, server);
    }

    @Transactional
    @Override
    public void deleteServer(Long serverId) {
        securityService.ensureAdmin();

        Server server = serverRep
                .findById(serverId)
                .orElseThrow(() -> new RecordNotFoundException("Сервер не найден"));

        serverRep.delete(server);
        serverLogService.logDeletion(server);
    }

    private void validate(ServerDto server) {
        if (server == null || server.getCustomer() == null) {
            throw new BadRequestException("Отсутствуют данные о сервере");
        }
        if (StringUtils.isNullOrEmpty(server.getName()) ||
                StringUtils.isNullOrEmpty(server.getIp()) ||
                StringUtils.isNullOrEmpty(server.getPort())) {
            throw new BadRequestException("Необходимо указать имя, IP и порт сервера");
        }

        if (server.getId() == null && serverRep.existsByIp(server.getIp())) {
            throw new ConflictException("Сервер с таким IP-адресом уже существует");
        }
    }

    @Override
    public Server getServerByRequest(HttpServletRequest request) {
        String ip = request.getRemoteAddr();
        String port = String.valueOf(request.getRemotePort());

        Optional<Server> server = serverRep.findByIp(ip);
        if (server.isEmpty()) {
            log.info("Запрос с неизвестного адреса: {}:{}", ip, port);
            throw new ForbiddenException("Авторизация отклонена");
        }

        return server.get();
    }
}
