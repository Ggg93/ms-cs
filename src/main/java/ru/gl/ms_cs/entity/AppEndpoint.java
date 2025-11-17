package ru.gl.ms_cs.entity;

import jakarta.persistence.*;
import ru.gl.ms_cs.enums.HttpMethod;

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

    @Enumerated(EnumType.STRING)
    @Column(name = "http_method", nullable = false)
    private HttpMethod httpMethod;

    @Column(name = "is_health_endpoint", nullable = false)
    private boolean isHealthEndpoint;

    public AppEndpoint() {
    }

    public AppEndpoint(AppEndpoint ae) {
        this.id = ae.id;
        this.app = ae.app;
        this.endpoint = ae.endpoint;
        this.httpMethod = ae.httpMethod;
        this.isHealthEndpoint = ae.isHealthEndpoint;
    }

    public AppEndpoint(Long id, App app, String endpoint, HttpMethod httpMethod, boolean isHealthEndpoint) {
        this.id = id;
        this.app = app;
        this.endpoint = endpoint;
        this.httpMethod = httpMethod;
        this.isHealthEndpoint = isHealthEndpoint;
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

    public HttpMethod getHttpMethod() {
        return httpMethod;
    }

    public void setHttpMethod(HttpMethod httpMethod) {
        this.httpMethod = httpMethod;
    }

    public boolean isHealthEndpoint() {
        return isHealthEndpoint;
    }

    public void setHealthEndpoint(boolean healthEndpoint) {
        isHealthEndpoint = healthEndpoint;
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
