package ru.gl.ms_cs.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.gl.ms_cs.dto.admin.AgentState;
import ru.gl.ms_cs.dto.agent.HeartbeatResponse;
import ru.gl.ms_cs.entity.Server;
import ru.gl.ms_cs.repository.ServerRep;
import ru.gl.ms_cs.service.AdminService;
import ru.gl.ms_cs.service.remote.AgentApiService;
import ru.gl.ms_cs.util.StringUtils;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class AdminServiceImpl implements AdminService {

    private static final Logger log = LoggerFactory.getLogger(AdminServiceImpl.class);
    private final ServerRep serverRep;
    private final AgentApiService agentApiService;

    public AdminServiceImpl(ServerRep serverRep, AgentApiService agentApiService) {
        this.serverRep = serverRep;
        this.agentApiService = agentApiService;
    }

    @Transactional(readOnly = true)
    @Override
    public List<AgentState> getStateOfAgents() {

        List<AgentState> states = new ArrayList<>();

        List<Server> agents = serverRep.findAll().stream()
                .sorted(Comparator.comparing(Server::getId))
                .toList();

        for (Server agent : agents) {

            AgentState agentState = new AgentState();

            // заполняем основную информацию об агенте
            agentState.setServerId(agent.getId());
            agentState.setServerName(agent.getName());
            agentState.setCustomerName(agent.getCustomer().getName());
            agentState.setServerActive(agent.isActive());

            boolean hasSocket = true;
            if (StringUtils.isNullOrEmpty(agent.getIp()) || StringUtils.isNullOrEmpty(agent.getPort())) {
                hasSocket = false;
            }

            agentState.setHasSocket(hasSocket);

            // если у агента нет полного адреса (домен + порт) или он неактивен, дальше не идем
            if (!hasSocket || !agent.isActive()) {
                states.add(agentState);
                continue;
            }

            try {
                String response = agentApiService.checkConnectionOnce(agent);
                if (!StringUtils.isNullOrEmpty(response)) {
                    agentState.setConnected(true);
                } else {
                    throw new RuntimeException("Агент ответил нештатно на connection-check");
                }
            } catch (Exception e) {
                agentState.setConnected(false);
            }

            try {
                HeartbeatResponse response = agentApiService.checkHeartbeatOnce(agent);
                agentState.setHeartbeatResponse(response);
            } catch (Exception e) {
                log.info("Агент ответил нештатно на heartbeat-check");
                agentState.setHeartbeatResponse(null);
            }

            try {
                String response = agentApiService.checkVersionOnce(agent);
                agentState.setVersion(response);
            } catch (Exception e) {
                log.info("Агент ответил нештатно на version-check");
                agentState.setVersion("N/A");
            }

            states.add(agentState);
        }

        log.info("Собрана информация по агентам. Кол-во агентов: {}", states.size());
        return states;
    }
}
