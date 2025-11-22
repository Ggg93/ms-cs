package ru.gl.ms_cs.dto.admin;

import ru.gl.ms_cs.dto.agent.HeartbeatResponse;

public class AgentState {

    private Long serverId;
    private String serverName;
    private boolean isServerActive;
    private String customerName;
    private boolean hasSocket;
    private boolean isConnected;
    private HeartbeatResponse heartbeatResponse;
    private String version;


    public AgentState() {
    }

    public Long getServerId() {
        return serverId;
    }

    public void setServerId(Long serverId) {
        this.serverId = serverId;
    }

    public String getServerName() {
        return serverName;
    }

    public void setServerName(String serverName) {
        this.serverName = serverName;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public boolean isConnected() {
        return isConnected;
    }

    public void setConnected(boolean connected) {
        isConnected = connected;
    }

    public HeartbeatResponse getHeartbeatResponse() {
        return heartbeatResponse;
    }

    public void setHeartbeatResponse(HeartbeatResponse heartbeatResponse) {
        this.heartbeatResponse = heartbeatResponse;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public boolean isHasSocket() {
        return hasSocket;
    }

    public void setHasSocket(boolean hasSocket) {
        this.hasSocket = hasSocket;
    }

    public boolean isServerActive() {
        return isServerActive;
    }

    public void setServerActive(boolean serverActive) {
        isServerActive = serverActive;
    }
}
