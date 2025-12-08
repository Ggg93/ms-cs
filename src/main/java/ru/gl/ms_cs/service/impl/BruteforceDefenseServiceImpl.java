package ru.gl.ms_cs.service.impl;

import org.springframework.cglib.core.Local;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import ru.gl.ms_cs.entity.BlockedIp;
import ru.gl.ms_cs.repository.BlockedIpRep;
import ru.gl.ms_cs.service.BruteforceDefenseService;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class BruteforceDefenseServiceImpl implements BruteforceDefenseService {

    private static final int MAX_ATTEMPTS = 5;
    private static final int ATTEMPTS_WINDOW_MINUTES = 15;
    private static final int BLOCK_MINUTES = 60;

    private final BlockedIpRep rep;

    public BruteforceDefenseServiceImpl(BlockedIpRep rep) {
        this.rep = rep;
    }

    @Override
    public boolean isBlocked(String ip) {
        Optional<BlockedIp> blockedIpOpt = rep.findByIp(ip);
        if (blockedIpOpt.isEmpty()) return false;

        BlockedIp blockedIp = blockedIpOpt.get();
        return blockedIp.getBlockedUntil() != null &&
                blockedIp.getBlockedUntil().isAfter(LocalDateTime.now());
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @Override
    public void registerFailedAttempt(String ip) {
        Optional<BlockedIp> blockedIpOpt = rep.findByIp(ip);
        LocalDateTime now = LocalDateTime.now();

        // заносим в БД первую неудачную попытку auth с нового IP
        if (blockedIpOpt.isEmpty()) {
            BlockedIp blockedIp = new BlockedIp();
            blockedIp.setIp(ip);
            blockedIp.setAttempts(1);
            blockedIp.setFirstAttemptAt(now);

            rep.save(blockedIp);
            return;
        }

        BlockedIp blockedIp = blockedIpOpt.get();
        LocalDateTime lastAttempt = blockedIp.getFirstAttemptAt();
        // начинаем считать окно заного
        if (lastAttempt.plusMinutes(ATTEMPTS_WINDOW_MINUTES).isBefore(now)) {
            blockedIp.setAttempts(1);
            blockedIp.setFirstAttemptAt(now);
            blockedIp.setBlockedUntil(null);
        } else {
            // а если уже в окне, продолжаем начислять попытки
            blockedIp.setAttempts(blockedIp.getAttempts() + 1);
        }

        // проверяем, а не вышли ли попытки за лимит
        if (blockedIp.getAttempts() >= MAX_ATTEMPTS) {
            blockedIp.setBlockedUntil(now.plusMinutes(BLOCK_MINUTES));
        }

        rep.save(blockedIp);
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @Override
    public void registerSuccessAttempt(String ip) {
        Optional<BlockedIp> blockedIpOpt = rep.findByIp(ip);
        if (blockedIpOpt.isEmpty()) return;

        BlockedIp blockedIp = blockedIpOpt.get();
        blockedIp.setAttempts(0);
        blockedIp.setBlockedUntil(null);
        rep.save(blockedIp);
    }
}
