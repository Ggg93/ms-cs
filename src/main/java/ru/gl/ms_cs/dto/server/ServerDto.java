package ru.gl.ms_cs.dto.server;

import ru.gl.ms_cs.dto.customer.CustomerDto;

public class ServerDto {

    private Long id;
    private CustomerDto customer;
    private String ip;
    private String hostname;
    private String port;
    private String name;
    private boolean active;

    public ServerDto(
            Long id,
            CustomerDto customer,
            String ip,
            String hostname,
            String port,
            String name,
            boolean active) {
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

    public CustomerDto getCustomer() {
        return customer;
    }

    public void setCustomer(CustomerDto customer) {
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
}
