package ru.gl.ms_cs.dto.config;

public class ConfigDto {

    private Long id;
    private String key;
    private String value;
    private String description;
    private boolean hidden;

    public ConfigDto(Long id, String key, String value, String description, boolean hidden) {
        this.id = id;
        this.key = key;
        this.value = value;
        this.description = description;
        this.hidden = hidden;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isHidden() {
        return hidden;
    }

    public void setHidden(boolean hidden) {
        this.hidden = hidden;
    }
}
