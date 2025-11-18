package ru.gl.ms_cs.entity;

import jakarta.persistence.*;
import ru.gl.ms_cs.entity.common.ServerRelated;
import ru.gl.ms_cs.enums.ReportFrequency;
import ru.gl.ms_cs.enums.ReportPeriod;
import ru.gl.ms_cs.enums.ReportType;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "reports")
public class Report implements ServerRelated {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, length = 255)
    private String name;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "server_id", nullable = false)
    private Server server;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private ReportType type;

    @Enumerated(EnumType.STRING)
    @Column(name = "period", nullable = false)
    private ReportPeriod period;

    @Enumerated(EnumType.STRING)
    @Column(name = "frequency", nullable = false)
    private ReportFrequency frequency;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "is_active", nullable = false)
    private boolean active;

    @Column(name = "last_time_created")
    private LocalDateTime lastTimeCreated;

    @Column(name = "next_time")
    private LocalDateTime nextTime;

    @Column(name = "save_on_disk")
    private boolean saveOnDisk;

    @Column(name = "send_via_email")
    private boolean sendViaEmail;

    public Report() {
    }

    public Report(Report r) {
        this.id = r.id;
        this.name = r.name;
        this.server = r.server;
        this.type = r.type;
        this.period = r.period;
        this.frequency = r.frequency;
        this.user = r.user;
        this.active = r.active;
        this.lastTimeCreated = r.lastTimeCreated;
        this.nextTime = r.nextTime;
        this.saveOnDisk = r.saveOnDisk;
        this.sendViaEmail = r.sendViaEmail;
    }

    public Report(
            Long id,
            String name,
            Server server,
            ReportType type,
            ReportPeriod period,
            ReportFrequency frequency,
            User user,
            boolean active,
            LocalDateTime lastTimeCreated,
            LocalDateTime nextTime,
            boolean saveOnDisk,
            boolean sendViaEmail) {
        this.id = id;
        this.name = name;
        this.server = server;
        this.type = type;
        this.period = period;
        this.frequency = frequency;
        this.user = user;
        this.active = active;
        this.lastTimeCreated = lastTimeCreated;
        this.nextTime = nextTime;
        this.saveOnDisk = saveOnDisk;
        this.sendViaEmail = sendViaEmail;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Server getServer() {
        return server;
    }

    public void setServer(Server server) {
        this.server = server;
    }

    public ReportType getType() {
        return type;
    }

    public void setType(ReportType type) {
        this.type = type;
    }

    public ReportPeriod getPeriod() {
        return period;
    }

    public void setPeriod(ReportPeriod period) {
        this.period = period;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public LocalDateTime getLastTimeCreated() {
        return lastTimeCreated;
    }

    public void setLastTimeCreated(LocalDateTime lastTimeCreated) {
        this.lastTimeCreated = lastTimeCreated;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public ReportFrequency getFrequency() {
        return frequency;
    }

    public void setFrequency(ReportFrequency frequency) {
        this.frequency = frequency;
    }

    public LocalDateTime getNextTime() {
        return nextTime;
    }

    public void setNextTime(LocalDateTime nextTime) {
        this.nextTime = nextTime;
    }

    public boolean isSaveOnDisk() {
        return saveOnDisk;
    }

    public void setSaveOnDisk(boolean saveOnDisk) {
        this.saveOnDisk = saveOnDisk;
    }

    public boolean isSendViaEmail() {
        return sendViaEmail;
    }

    public void setSendViaEmail(boolean sendViaEmail) {
        this.sendViaEmail = sendViaEmail;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Report report = (Report) o;
        return Objects.equals(id, report.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Report{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", server=" + server +
                ", type=" + type +
                ", period=" + period +
                '}';
    }
}
