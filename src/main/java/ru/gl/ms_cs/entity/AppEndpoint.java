package ru.gl.ms_cs.entity;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Table(name = "app_endpoints")
public class AppEndpoint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "app_id", nullable = false)
    private App app;

    @Column(name = "endpoint", nullable = false, length = 255)
    private String endpoint;

    public AppEndpoint() {
    }

    public AppEndpoint(AppEndpoint ae) {
        this.id = ae.id;
        this.app = ae.app;
        this.endpoint = ae.endpoint;
    }

    public AppEndpoint(Long id, App app, String endpoint) {
        this.id = id;
        this.app = app;
        this.endpoint = endpoint;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public App getApp() {
        return app;
    }

    public void setApp(App app) {
        this.app = app;
    }

    public String getEndpoint() {
        return endpoint;
    }

    public void setEndpoint(String endpoint) {
        this.endpoint = endpoint;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        AppEndpoint that = (AppEndpoint) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "AppEndpoint{" +
                "id=" + id +
                ", endpoint='" + endpoint + '\'' +
                '}';
    }
}
