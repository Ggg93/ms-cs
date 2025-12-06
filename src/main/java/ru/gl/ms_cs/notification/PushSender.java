package ru.gl.ms_cs.notification;

import com.google.firebase.messaging.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import ru.gl.ms_cs.dto.event.EventDto;
import ru.gl.ms_cs.dto.user.UserDto;
import ru.gl.ms_cs.enums.CommunicationChannelType;
import ru.gl.ms_cs.util.StringUtils;

import java.util.HashMap;
import java.util.Map;

@Component
public class PushSender implements ChannelSender {

    private static final Logger log = LoggerFactory.getLogger(PushSender.class);

    @Override
    public CommunicationChannelType getType() {
        return CommunicationChannelType.PUSH;
    }

    @Override
    public boolean send(EventDto event, UserDto user) {

        // проверяем наличие FCM-токена
        String fcmToken = user.getPushToken();
        if (StringUtils.isNullOrEmpty(fcmToken)) {
            log.info("У пользователя N{} отсутствует FCM-токен", user.getId());
            return false;
        }

        String appName = event.getAppName() != null ? event.getAppName() : "-";
        String title = String.format("Новое событие: %s, %s", event.getServerName(), appName);
        String body = "Тип: " + event.getType().getDescription();

        Notification notification = Notification.builder()
                .setTitle(title)
                .setBody(body)
                .build();

        // собираем payload для того, чтобы МП смогло открыть экран с событием
        Map<String, String> data = new HashMap<>();
        data.put("eventId", String.valueOf(event.getId()));
        data.put("screen", "event");
        data.put("title", String.format("Новое событие: %s, %s", event.getServerName(), appName));
        data.put("body", "Тип: " + event.getType().getDescription());

        // собираем конфигурацию для Android
        AndroidNotification androidNotification = AndroidNotification.builder()
                .setClickAction("OPEN_EVENT")
                .build();

        AndroidConfig androidConfig = AndroidConfig.builder()
                .setPriority(AndroidConfig.Priority.HIGH)
                .setNotification(androidNotification)
                .build();

        // собираем конфигурацию для iOS
        ApsAlert apsAlert = ApsAlert.builder()
                .setTitle(title)
                .setBody(body)
                .build();

        Aps aps = Aps.builder()
                .setAlert(apsAlert)
                .setSound("default")
                .setContentAvailable(true)
                .build();

        Map<String, Object> dataObjects = new HashMap<>();
        data.forEach(dataObjects::put);

        ApnsConfig apnsConfig = ApnsConfig.builder()
                .setAps(aps)
                .putAllCustomData(dataObjects)
                .build();

        // собираем само сообщение
        Message message = Message.builder()
                .setToken(fcmToken)
//                .setNotification(notification) // нафиг, с flutter как-то криво работает
                .putAllData(data)
//                .setAndroidConfig(androidConfig) если убираю Notification, то и конфиги не нужны
//                .setApnsConfig(apnsConfig) если убираю Notification, то и конфиги не нужны
                .build();

        try {
            String response = FirebaseMessaging.getInstance().send(message);
            log.info("Отправили push пользователю N{}, resp={}", user.getId(), response);
            return true;

        } catch (FirebaseMessagingException e) {
            log.error("Не удалось отправить push юзеру N{} по ошибке Admin SDK", user.getId(), e);
            // можно будет попробовать разобрать e.getErrorCode (там enum)
            // и если какие-то коды будут понятны, че-нить сделать
            // например если FCM-токен невалиден, его можно сразу удалить
            // например: userService.clearPushToken(user.getId())
            // но пока я хз
            return false;
        } catch (Exception e) {
            log.error("Не удалось отправить push юзеру N{} по прочей ошибке", user.getId(), e);
            return false;
        }
    }
}
