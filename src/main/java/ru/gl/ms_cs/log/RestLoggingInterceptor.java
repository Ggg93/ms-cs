package ru.gl.ms_cs.log;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpRequest;
import org.springframework.http.client.ClientHttpRequestExecution;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.ClientHttpResponse;

import java.io.IOException;

public class RestLoggingInterceptor implements ClientHttpRequestInterceptor {

    private static final Logger log = LoggerFactory.getLogger(RestLoggingInterceptor.class);

    @Override
    public ClientHttpResponse intercept(
            HttpRequest request,
            byte[] body,
            ClientHttpRequestExecution execution) throws IOException {
        log.info("ИСХОДЯЩИЙ {}-ЗАПРОС на {}: заголовки={}, тело={}",
                request.getMethod(),
                request.getURI(),
                request.getHeaders(),
                new String(body));

        ClientHttpResponse response = execution.execute(request, body);

        String responseBody = new String(response.getBody().readAllBytes());
        log.info("ВХОДЯЩИЙ ОТВЕТ: код={}, заголовки={}, тело={}",
                response.getStatusCode(),
                response.getHeaders(),
                responseBody);

        return response;
    }
}
