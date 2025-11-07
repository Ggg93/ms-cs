package ru.gl.ms_cs.dto.app;

public class AppDirDto {

    private Long id;
    private Long appId;
    private String directory;

    public AppDirDto(Long id, Long appId, String directory) {
        this.id = id;
        this.appId = appId;
        this.directory = directory;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getAppId() {
        return appId;
    }

    public void setAppId(Long appId) {
        this.appId = appId;
    }

    public String getDirectory() {
        return directory;
    }

    public void setDirectory(String directory) {
        this.directory = directory;
    }
}
