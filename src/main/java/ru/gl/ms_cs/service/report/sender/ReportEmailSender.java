package ru.gl.ms_cs.service.report.sender;

import jakarta.mail.internet.MimeMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.MailSender;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;
import ru.gl.ms_cs.dto.ReportFileDto;
import ru.gl.ms_cs.entity.Report;
import ru.gl.ms_cs.entity.ReportUser;
import ru.gl.ms_cs.entity.User;
import ru.gl.ms_cs.enums.ConfigType;
import ru.gl.ms_cs.repository.ReportUserRep;
import ru.gl.ms_cs.repository.UserRep;
import ru.gl.ms_cs.service.ConfigService;
import ru.gl.ms_cs.util.StringUtils;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Component
public class ReportEmailSender implements ReportSender {

    private static final Logger log = LoggerFactory.getLogger(ReportEmailSender.class);
    private final ReportUserRep reportUserRep;
    private final JavaMailSender mailSender;

    public ReportEmailSender(ReportUserRep reportUserRep, JavaMailSender mailSender) {
        this.reportUserRep = reportUserRep;
        this.mailSender = mailSender;
    }

    @Override
    public void send(Report report, ReportFileDto reportFile) throws IOException {

        List<ReportUser> reportUsers = reportUserRep.findAllByReport_Id(report.getId());
        if (reportUsers.isEmpty()) {
            log.info("У отчета {} нет ни одного пользователя-получателя", report.getName());
            return;
        }

        List<User> users = new ArrayList<>();
        for (ReportUser ru : reportUsers) {
            if (!StringUtils.isNullOrEmpty(ru.getUser().getEmail())) {
                users.add(ru.getUser());
            }
        }
        if (users.isEmpty()) {
            log.info("Ни у одного получателя отчета {} не указана почта", report.getName());
            return;
        }



        for (User user : users) {
            try {
                MimeMessage message = mailSender.createMimeMessage();
                MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

                String subject = "Отчет: " + reportFile.getFileName();
                helper.setSubject(subject);

                String body = "Здравствуйте, " + user.getLongName() + "! Отчет во вложении.";
                helper.setText(body, true);

                helper.setTo(user.getEmail());
                helper.setFrom("noreply@ggg93.ru");

                ByteArrayResource resource = new ByteArrayResource(reportFile.getFile());
                helper.addAttachment(reportFile.getFileName(), resource);

                mailSender.send(message);
            } catch (Exception e) {
                log.error("При формировании письма произошла ошибка: ", e);
            }
        }

        log.info("Отчет {} отправлен по почте получателям", reportFile.getFileName());
    }

    @Override
    public boolean supports(Report report) {
        return report.isSendViaEmail();
    }
}
