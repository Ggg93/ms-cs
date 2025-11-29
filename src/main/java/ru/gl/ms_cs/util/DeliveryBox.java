package ru.gl.ms_cs.util;

import ru.gl.ms_cs.entity.Event;
import ru.gl.ms_cs.entity.User;

import java.util.List;

public class DeliveryBox {

    private final Event event;
    private final List<User> users;

    public DeliveryBox(Event event, List<User> users) {
        this.event = event;
        this.users = users;
    }

    public Event getEvent() {
        return event;
    }

    public List<User> getUsers() {
        return users;
    }
}
