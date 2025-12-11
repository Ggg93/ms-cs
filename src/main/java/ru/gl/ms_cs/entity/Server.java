package ru.gl.ms_cs.entity;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Table(
        name = "servers",
        indexes = {
                @Index(name = "idx_server_ip", columnList = "ip"),
                @Index(name = "idx_server_customer_id", columnList = "customer_id")
        })
public class Server {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @Column(name = "ip", nullable = false)
    private String ip;

    @Column(name = "hostname")
    private String hostname;

    @Column(name = "port", nullable = false)
    private String port;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "is_active")
    private boolean active;

    public Server() {
    }

    public Server(Server s) {
        this.id = s.id;
        this.customer = s.customer;
        this.ip = s.ip;
        this.hostname = s.hostname;
        this.port = s.port;
        this.name = s.name;
        this.active = s.active;
    }

    public Server(Long id, Customer customer, String ip, String hostname, String port, String name, boolean active) {
        this.id = id;
        this.customer = customer;
        this.ip = ip;
        this.hostname = hostname;
        this.port = port;
        this.name = name;
        this.active = active;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public String getPort() {
        return port;
    }

    public void setPort(String port) {
        this.port = port;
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

    public String getHostname() {
        return hostname;
    }

    public void setHostname(String hostname) {
        this.hostname = hostname;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Server server = (Server) o;
        return Objects.equals(id, server.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Server{" +
                "id=" + id +
                ", ip='" + ip + '\'' +
                ", hostname='" + hostname + '\'' +
                ", port='" + port + '\'' +
                ", name='" + name + '\'' +
                ", active=" + active +
                '}';
    }
}
