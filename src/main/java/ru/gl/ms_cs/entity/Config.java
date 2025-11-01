package ru.gl.ms_cs.entity;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Table(
        name = "configs",
        indexes = {
                @Index(name = "idx_config_key", columnList = "key")
        })
public class Config {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "key", nullable = false, unique = true, length = 80)
    private String key;

    @Column(name = "value", nullable = false, length = 255)
    private String value;

    @Column(name = "description", length = 255)
    private String description;

    @Column(name = "hidden")
    private boolean hidden;

    public Config() {
    }

    public Config(Config c) {
        this.id = c.id;
        this.key = c.key;
        this.value = c.value;
        this.description = c.description;
        this.hidden = c.hidden;
    }

    public Config(Long id, String key, String value, String description, boolean hidden) {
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

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Config config = (Config) o;
        return Objects.equals(id, config.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Config{" +
                "id=" + id +
                ", key='" + key + '\'' +
                ", value='" + value + '\'' +
                '}';
    }
}
