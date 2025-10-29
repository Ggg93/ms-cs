package ru.gl.ms_cs.dto.customer;

import java.time.LocalDateTime;

public class CustomerDto {

    private Long id;
    private String name;
    private boolean active;
    private LocalDateTime created;

    public CustomerDto(Long id, String name, boolean active, LocalDateTime created) {
        this.id = id;
        this.name = name;
        this.active = active;
        this.created = created;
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

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public LocalDateTime getCreated() {
        return created;
    }

    public void setCreated(LocalDateTime created) {
        this.created = created;
    }
}
