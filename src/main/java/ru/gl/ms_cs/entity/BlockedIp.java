package ru.gl.ms_cs.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "blocked_ips")
public class BlockedIp {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ip", nullable = false, length = 45)
    private String ip;

    @Column(name = "attempts", nullable = false)
    private Integer attempts;

    @Column(name = "first_attempt_at")
    private LocalDateTime firstAttemptAt;

    @Column(name = "blocked_until")
    private LocalDateTime blockedUntil;

    public BlockedIp() {
    }

    public BlockedIp(Long id, String ip, Integer attempts, LocalDateTime firstAttemptAt, LocalDateTime blockedUntil) {
        this.id = id;
        this.ip = ip;
        this.attempts = attempts;
        this.firstAttemptAt = firstAttemptAt;
        this.blockedUntil = blockedUntil;
    }

    public BlockedIp(BlockedIp e) {
        this.id = e.getId();
        this.ip = e.getIp();
        this.attempts = e.getAttempts();
        this.firstAttemptAt = e.getFirstAttemptAt();
        this.blockedUntil = e.getBlockedUntil();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public Integer getAttempts() {
        return attempts;
    }

    public void setAttempts(Integer attempts) {
        this.attempts = attempts;
    }

    public LocalDateTime getFirstAttemptAt() {
        return firstAttemptAt;
    }

    public void setFirstAttemptAt(LocalDateTime firstAttemptAt) {
        this.firstAttemptAt = firstAttemptAt;
    }

    public LocalDateTime getBlockedUntil() {
        return blockedUntil;
    }

    public void setBlockedUntil(LocalDateTime blockedUntil) {
        this.blockedUntil = blockedUntil;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof BlockedIp blockedIp)) return false;
        return Objects.equals(id, blockedIp.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "BlockedIp{" +
                "id=" + id +
                ", ip='" + ip + '\'' +
                ", attempts=" + attempts +
                ", firstAttemptAt=" + firstAttemptAt +
                ", blockedUntil=" + blockedUntil +
                '}';
    }
}
