package ru.gl.ms_cs.scheduler;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import ru.gl.ms_cs.entity.User;
import ru.gl.ms_cs.repository.UserRep;
import ru.gl.ms_cs.service.impl.ServerLogServiceImpl;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
@EnableScheduling
public class InviteTokenCleaner {

    private static final Logger log = LoggerFactory.getLogger(InviteTokenCleaner.class);
    private final UserRep userRep;
    private final ServerLogServiceImpl serverLogService;

    public InviteTokenCleaner(UserRep userRep, ServerLogServiceImpl serverLogService) {
        this.userRep = userRep;
        this.serverLogService = serverLogService;
    }

    @Scheduled(fixedDelay = 60_000) // 1 минута
    @Transactional
    public void deleteExpiredTokens() {

        List<User> usersWithExpiredTokens = userRep.findAllExpiredTokens(LocalDateTime.now());
        if (usersWithExpiredTokens.isEmpty()) return;

        for (User user : usersWithExpiredTokens) {
            User userBeforeChanges = new User(user);

            user.setTelegramToken(null);
            user.setTelegramTokenExpiresAt(null);

            serverLogService.logUpdate(userBeforeChanges, user);
        }

        userRep.saveAll(usersWithExpiredTokens);
        log.info("Удалено устаревших токенов: {}", usersWithExpiredTokens.size());
    }
}
