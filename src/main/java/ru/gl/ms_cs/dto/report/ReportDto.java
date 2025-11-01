package ru.gl.ms_cs.dto.report;

import java.time.LocalDate;

public class ReportDto {

    private Long id;
    private String name;
    private ReportTypeDto reportType;
    private ReportPeriodDto reportPeriod;
    private ReportFrequencyDto reportFrequency;
    private Long serverId;
    private String serverName;
    private Long userId;
    private String userLogin;
    private boolean active;
    private LocalDate lastTimeCreated;
    private LocalDate nextTime;
    private boolean saveOnDisk;
    private boolean sendViaEmail;

    public ReportDto(Long id,
                     String name,
                     ReportTypeDto reportType,
                     ReportPeriodDto reportPeriod,
                     ReportFrequencyDto reportFrequency,
                     Long serverId,
                     String serverName,
                     Long userId,
                     String userLogin,
                     boolean active,
                     LocalDate lastTimeCreated,
                     LocalDate nextTime,
                     boolean saveOnDisk,
                     boolean sendViaEmail) {
        this.id = id;
        this.name = name;
        this.reportType = reportType;
        this.reportPeriod = reportPeriod;
        this.reportFrequency = reportFrequency;
        this.serverId = serverId;
        this.serverName = serverName;
        this.userId = userId;
        this.userLogin = userLogin;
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

    public ReportTypeDto getReportType() {
        return reportType;
    }

    public void setReportType(ReportTypeDto reportType) {
        this.reportType = reportType;
    }

    public ReportPeriodDto getReportPeriod() {
        return reportPeriod;
    }

    public void setReportPeriod(ReportPeriodDto reportPeriod) {
        this.reportPeriod = reportPeriod;
    }

    public ReportFrequencyDto getReportFrequency() {
        return reportFrequency;
    }

    public void setReportFrequency(ReportFrequencyDto reportFrequency) {
        this.reportFrequency = reportFrequency;
    }

    public Long getServerId() {
        return serverId;
    }

    public void setServerId(Long serverId) {
        this.serverId = serverId;
    }

    public String getServerName() {
        return serverName;
    }

    public void setServerName(String serverName) {
        this.serverName = serverName;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUserLogin() {
        return userLogin;
    }

    public void setUserLogin(String userLogin) {
        this.userLogin = userLogin;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public LocalDate getLastTimeCreated() {
        return lastTimeCreated;
    }

    public void setLastTimeCreated(LocalDate lastTimeCreated) {
        this.lastTimeCreated = lastTimeCreated;
    }

    public LocalDate getNextTime() {
        return nextTime;
    }

    public void setNextTime(LocalDate nextTime) {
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
}
