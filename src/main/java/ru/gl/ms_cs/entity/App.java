package ru.gl.ms_cs.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "apps")
public class App {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "server_id", nullable = false)
    private Server server;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "code", nullable = false)
    private String code;

    @Column(name = "host")
    private String host;

    @Column(name = "port")
    private String port;

    @Column(name = "api_token")
    private String apiToken;

    @OneToMany(mappedBy = "app", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<AppDir> dirs = new ArrayList<>();

    @OneToMany(mappedBy = "app", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<AppEndpoint> endpoints = new ArrayList<>();

    public App() {
    }

    public App(App a) {
        this.id = a.id;
        this.server = a.server;
        this.name = a.name;
        this.code = a.code;
        this.host = a.host;
        this.port = a.port;
        this.apiToken = a.apiToken;
    }

    public App(Long id, Server server, String name, String code, String host, String port, String apiToken) {
        this.id = id;
        this.server = server;
        this.name = name;
        this.code = code;
        this.host = host;
        this.port = port;
        this.apiToken = apiToken;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Server getServer() {
        return server;
    }

    public void setServer(Server server) {
        this.server = server;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getHost() {
        return host;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public String getPort() {
        return port;
    }

    public void setPort(String port) {
        this.port = port;
    }

    public String getApiToken() {
        return apiToken;
    }

    public void setApiToken(String apiToken) {
        this.apiToken = apiToken;
    }

    public List<AppDir> getDirs() {
        return dirs;
    }

    public void setDirs(List<AppDir> dirs) {
        this.dirs = dirs;
    }

    public List<AppEndpoint> getEndpoints() {
        return endpoints;
    }

    public void setEndpoints(List<AppEndpoint> endpoints) {
        this.endpoints = endpoints;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        App app = (App) o;
        return Objects.equals(id, app.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "App{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", code='" + code + '\'' +
                ", host='" + host + '\'' +
                ", port='" + port + '\'' +
                ", apiToken='" + apiToken + '\'' +
                '}';
    }
}
