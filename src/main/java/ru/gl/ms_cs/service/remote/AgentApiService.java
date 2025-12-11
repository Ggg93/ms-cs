package ru.gl.ms_cs.service.remote;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;
import ru.gl.ms_cs.dto.agent.HeartbeatResponse;
import ru.gl.ms_cs.dto.task.TaskDto;
import ru.gl.ms_cs.entity.Server;
import ru.gl.ms_cs.enums.ActionType;
import ru.gl.ms_cs.enums.TaskType;
import ru.gl.ms_cs.enums.common.UrlProvider;


@Service
public class AgentApiService {

    private final RestTemplate httpAgent;
    private final String authToken;

    public AgentApiService(RestTemplate httpAgent, @Value("${central.server.token}") String authToken) {
        this.httpAgent = httpAgent;
        this.authToken = authToken;
    }

    @Retryable(value = {ResourceAccessException.class, HttpServerErrorException.class}, maxAttempts = 3,
            backoff = @Backoff(delay = 3000, multiplier = 2))
    public String checkConnection(Server agent) {
        String agentUrl = createUrl(agent, ActionType.AGENT_CONNECTION_CHECK);
        return getResponse(agentUrl, String.class);
    }

    @Retryable(value = {ResourceAccessException.class, HttpServerErrorException.class}, maxAttempts = 3,
            backoff = @Backoff(delay = 3000, multiplier = 2))
    public HeartbeatResponse checkHeartbeat(Server agent) {
        String agentUrl = createUrl(agent, ActionType.AGENT_HEARTBEAT_CHECK);
        return getResponse(agentUrl, HeartbeatResponse.class);
    }

    @Retryable(value = {ResourceAccessException.class, HttpServerErrorException.class}, maxAttempts = 3,
            backoff = @Backoff(delay = 3000, multiplier = 2))
    public String checkVersion(Server agent) {
        String agentUrl = createUrl(agent, ActionType.AGENT_VERSION_CHECK);
        return getResponse(agentUrl, String.class);
    }

    @Retryable(value = {ResourceAccessException.class, HttpServerErrorException.class}, maxAttempts = 3,
            backoff = @Backoff(delay = 3000, multiplier = 2))
    public String sendTask(Server agent, TaskDto task) {
        String agentUrl = createUrl(agent, TaskType.GET_APP_LOGS);
        return postRequest(agentUrl, task, String.class);
    }

    public String checkConnectionOnce(Server agent) {
        String agentUrl = createUrl(agent, ActionType.AGENT_CONNECTION_CHECK);
        return getResponse(agentUrl, String.class);
    }

    public HeartbeatResponse checkHeartbeatOnce(Server agent) {
        String agentUrl = createUrl(agent, ActionType.AGENT_HEARTBEAT_CHECK);
        return getResponse(agentUrl, HeartbeatResponse.class);
    }

    public String checkVersionOnce(Server agent) {
        String agentUrl = createUrl(agent, ActionType.AGENT_VERSION_CHECK);
        return getResponse(agentUrl, String.class);
    }

    private <T> T getResponse(String url, Class<T> responseClass) {
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.setBearerAuth(authToken);
        HttpEntity<Void> request = new HttpEntity<>(httpHeaders);

        ResponseEntity<T> response = httpAgent.exchange(
                url,
                HttpMethod.GET,
                request,
                responseClass
        );

        if (!response.getStatusCode().is2xxSuccessful()) {
            throw new HttpServerErrorException(response.getStatusCode());
        }

        return response.getBody();
    }

    private <T, R> R postRequest(String url, T requestBody, Class<R> responseClass) {
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.setBearerAuth(authToken);
        httpHeaders.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<T> request = new HttpEntity<>(requestBody, httpHeaders);

        ResponseEntity<R> response = httpAgent.exchange(
                url,
                HttpMethod.POST,
                request,
                responseClass
        );

        if (!response.getStatusCode().is2xxSuccessful()) {
            throw new HttpServerErrorException(response.getStatusCode());
        }

        return response.getBody();
    }

    private String createUrl(Server agent, UrlProvider provider) {
        return "https://" + agent.getHostname() + ":" + agent.getPort() + provider.getPath();
    }

}
