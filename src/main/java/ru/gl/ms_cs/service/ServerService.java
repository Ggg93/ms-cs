package ru.gl.ms_cs.service;

import jakarta.servlet.http.HttpServletRequest;
import ru.gl.ms_cs.dto.server.ServerDto;
import ru.gl.ms_cs.entity.Server;

import java.util.List;

public interface ServerService {

    List<ServerDto> getServers();

    ServerDto getServer(Long id);

    Long createServer(ServerDto server);

    void updateServer(ServerDto server);

    void deleteServer(Long serverId);

    Server getServerByRequest(HttpServletRequest request);

}
