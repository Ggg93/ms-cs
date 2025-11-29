package ru.gl.ms_cs.notification;

import jakarta.mail.internet.MimeMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;
import ru.gl.ms_cs.config.MailSender;
import ru.gl.ms_cs.dto.event.EventDto;
import ru.gl.ms_cs.dto.user.UserDto;
import ru.gl.ms_cs.entity.Event;
import ru.gl.ms_cs.entity.User;
import ru.gl.ms_cs.enums.CommunicationChannelType;

@Component
public class EmailSender implements ChannelSender {

    private static final Logger log = LoggerFactory.getLogger(EmailSender.class);
    private final JavaMailSender mailSender;

    public EmailSender(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Override
    public CommunicationChannelType getType() {
        return CommunicationChannelType.EMAIL;
    }

    @Override
    public boolean send(EventDto event, UserDto user) {

        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            String subject = "MS CS: новое событие \"" + event.getType() + "\""
                    + "на узле \"" + event.getServerName() + "\"";
            helper.setSubject(subject);

            String body = buildEmailBody(event, user);
            helper.setText(body, true);

            helper.setTo(user.getEmail());
            helper.setFrom(MailSender.from);

            mailSender.send(message);
        } catch (Exception e) {
            log.error("При формировании письма произошла ошибка: ", e);
            return false;
        }

        log.info("Уведомление о событии N{} успешно отправлено пользователю N{} по почте", event.getId(), user.getId());
        return true;
    }

    private String buildEmailBody(EventDto event, UserDto user) {

        String eventDescription = event.getType() != null
                ? event.getType().getDescription()
                : event.getType().getName();

        String appInfo = "";
        if (event.getAppCode() != null) {
            appInfo = """
                    <tr>
                        <td style="font-weight: bold;">Приложение:</td>
                        <td>%s (%s)</td>
                    </tr>
                    """.formatted(
                    event.getAppName(),
                    event.getAppCode()
            );
        }

        String noteBlock = "";
        if (event.getNote() != null && !event.getNote().isBlank()) {
            noteBlock = """
                    <tr>
                        <td style="font-weight: bold;">Комментарий:</td>
                        <td>%s</td>
                    </tr>
                    """.formatted(event.getNote());
        }

        return """
                <html>
                <body style="font-family: Arial, sans-serif; font-size: 14px; color: #333;">
                
                    <p>Здравствуйте, %s!</p>
                
                    <p>Сообщаем вам о новом событии, зарегистрированном в системе мониторинга.</p>
                
                    <h3 style="color: #0b5394;">Информация о событии</h3>
                
                    <table style="border-collapse: collapse;">
                        <tr>
                            <td style="font-weight: bold; padding-right: 10px;">Тип события:</td>
                            <td>%s</td>
                        </tr>
                        <tr>
                            <td style="font-weight: bold;">Дата и время:</td>
                            <td>%s</td>
                        </tr>
                        <tr>
                            <td style="font-weight: bold;">Сервер:</td>
                            <td>%s</td>
                        </tr>
                        %s
                        %s
                    </table>
                
                    <br/>
                
                    <p>
                        Если у вас возникнут вопросы — пожалуйста, обратитесь в техническую поддержку.
                    </p>
                
                </body>
                </html>
                """.formatted(
                user.getLongName(),
                eventDescription,
                event.getCreated(),
                event.getServerName(),
                appInfo,
                noteBlock
        );
    }
}
