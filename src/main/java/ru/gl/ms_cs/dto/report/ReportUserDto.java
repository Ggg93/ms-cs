package ru.gl.ms_cs.dto.report;

public class ReportUserDto {

    private Long id;
    private Long reportId;
    private String reportName;
    private Long userId;
    private String userLogin;

    public ReportUserDto(Long id, Long reportId, String reportName, Long userId, String userLogin) {
        this.id = id;
        this.reportId = reportId;
        this.reportName = reportName;
        this.userId = userId;
        this.userLogin = userLogin;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getReportId() {
        return reportId;
    }

    public void setReportId(Long reportId) {
        this.reportId = reportId;
    }

    public String getReportName() {
        return reportName;
    }

    public void setReportName(String reportName) {
        this.reportName = reportName;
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
}
