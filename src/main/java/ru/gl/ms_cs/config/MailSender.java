package ru.gl.ms_cs.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import ru.gl.ms_cs.enums.ConfigType;
import ru.gl.ms_cs.service.ConfigService;

import java.util.Properties;

@Configuration
public class MailSender {

    public static String from;
    private final ConfigService configService;

    public MailSender(ConfigService configService) {
        this.configService = configService;
    }

    @Bean
    public JavaMailSender createMailSender() {
        JavaMailSenderImpl mailSender = new JavaMailSenderImpl();
        mailSender.setHost(configService.getStringValue(ConfigType.MAIL_SMTP_HOST.getKey()));
        mailSender.setPort(Integer.parseInt(configService.getStringValue(ConfigType.MAIL_SMTP_PORT.getKey())));
        mailSender.setUsername(configService.getStringValue(ConfigType.MAIL_SMTP_LOGIN.getKey()));
        mailSender.setPassword(configService.getStringValue(ConfigType.MAIL_SMTP_PASS.getKey()));
        from = configService.getStringValue(ConfigType.MAIL_SENDER_ADDRESS.getKey());

        Properties props = mailSender.getJavaMailProperties();
        props.put("mail.transport.protocol", "smtp");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", configService.getBooleanValue(ConfigType.MAIL_SMTP_SSL.getKey()));
        props.put("mail.debug", "false");

        return mailSender;
    }
}
