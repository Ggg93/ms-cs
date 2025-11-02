package ru.gl.ms_cs.dto.event;

import ru.gl.ms_cs.enums.EventType;

public class EventConfigDto {

    private Long id;
    private EventTypeDto type;
    private boolean email;
    private boolean app;
    private boolean bot;

    public EventConfigDto(Long id, EventTypeDto type, boolean email, boolean app, boolean bot) {
        this.id = id;
        this.type = type;
        this.email = email;
        this.app = app;
        this.bot = bot;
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
}
