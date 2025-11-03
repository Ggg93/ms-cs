package ru.gl.ms_cs.dto.config;

import ru.gl.ms_cs.enums.ConfigValueType;

public class ConfigDto {

    private Long id;
    private String key;
    private String value;
    private String description;
    private boolean hidden;
    private ConfigValueType valueType;

    public ConfigDto(Long id, String key, String value, String description, boolean hidden, ConfigValueType valueType) {
        this.id = id;
        this.key = key;
        this.value = value;
        this.description = description;
        this.hidden = hidden;
        this.valueType = valueType;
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

    public ConfigValueType getValueType() {
        return valueType;
    }

    public void setValueType(ConfigValueType valueType) {
        this.valueType = valueType;
    }
}
