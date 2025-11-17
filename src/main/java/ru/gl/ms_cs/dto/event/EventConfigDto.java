package ru.gl.ms_cs.dto.event;

public class EventConfigDto {

    private Long id;
    private EventTypeDto type;
    private boolean email;
    private boolean app;
    private boolean bot;
    private Integer frequency;
    private Integer thresholdValue;

    public EventConfigDto(
            Long id,
            EventTypeDto type,
            boolean email,
            boolean app,
            boolean bot,
            Integer frequency,
            Integer thresholdValue) {
        this.id = id;
        this.type = type;
        this.email = email;
        this.app = app;
        this.bot = bot;
        this.frequency = frequency;
        this.thresholdValue = thresholdValue;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public EventTypeDto getType() {
        return type;
    }

    public void setType(EventTypeDto type) {
        this.type = type;
    }

    public boolean isEmail() {
        return email;
    }

    public void setEmail(boolean email) {
        this.email = email;
    }

    public boolean isApp() {
        return app;
    }

    public void setApp(boolean app) {
        this.app = app;
    }

    public boolean isBot() {
        return bot;
    }

    public void setBot(boolean bot) {
        this.bot = bot;
    }

    public Integer getFrequency() {
        return frequency;
    }

    public void setFrequency(Integer frequency) {
        this.frequency = frequency;
    }

    public Integer getThresholdValue() {
        return thresholdValue;
    }

    public void setThresholdValue(Integer thresholdValue) {
        this.thresholdValue = thresholdValue;
    }
}
