package ru.gl.ms_cs.config;

import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.client5.http.impl.io.PoolingHttpClientConnectionManagerBuilder;
import org.apache.hc.client5.http.io.HttpClientConnectionManager;
import org.apache.hc.client5.http.ssl.*;
import org.apache.hc.core5.ssl.SSLContexts;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.BufferingClientHttpRequestFactory;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;
import ru.gl.ms_cs.log.RestLoggingInterceptor;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import java.util.List;

@Configuration
public class RestClientConfig {

    @Value("${client.ssl.trust-all:false}")
    private boolean insecureMode;

    @Value("${client.ssl.protocols:TLSv1.2,TLSv1.3}")
    private String[] protocols;

    @Bean
    public RestTemplate restTemplate() throws Exception {

        SSLContext sslContext;
        HostnameVerifier hostnameVerifier;

        if (insecureMode) {
            sslContext = SSLContexts.custom()
                    .loadTrustMaterial(null, new TrustAllStrategy())
                    .build();
            hostnameVerifier = NoopHostnameVerifier.INSTANCE;
        } else {
            sslContext = SSLContexts.createDefault();
            hostnameVerifier = new DefaultHostnameVerifier();
        }

        DefaultClientTlsStrategy tlsStrategy = new DefaultClientTlsStrategy(
                sslContext,
                hostnameVerifier
        );

        HttpClientConnectionManager cm = PoolingHttpClientConnectionManagerBuilder.create()
                .setTlsSocketStrategy(tlsStrategy)
                .build();

        CloseableHttpClient httpClient = HttpClients.custom()
                .setConnectionManager(cm)
                .build();

        HttpComponentsClientHttpRequestFactory requestFactory =
                new HttpComponentsClientHttpRequestFactory(httpClient);

        // добавляем buffering, чтобы интерцептор не захавал
        ClientHttpRequestFactory bufferingFactory =
                new BufferingClientHttpRequestFactory(requestFactory);


        RestTemplate restTemplate = new RestTemplate(bufferingFactory); // requestFactory

        // интерцептор для логов
        restTemplate.setInterceptors(List.of(new RestLoggingInterceptor()));

        return restTemplate;
    }
}
