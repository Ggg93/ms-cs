package ru.gl.ms_cs.config;

import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.client5.http.impl.io.PoolingHttpClientConnectionManagerBuilder;
import org.apache.hc.client5.http.io.HttpClientConnectionManager;
import org.apache.hc.client5.http.ssl.NoopHostnameVerifier;
import org.apache.hc.client5.http.ssl.SSLConnectionSocketFactory;
import org.apache.hc.client5.http.ssl.SSLConnectionSocketFactoryBuilder;
import org.apache.hc.client5.http.ssl.TrustAllStrategy;
import org.apache.hc.core5.ssl.SSLContexts;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.BufferingClientHttpRequestFactory;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;
import ru.gl.ms_cs.log.RestLoggingInterceptor;

import javax.net.ssl.SSLContext;
import java.io.FileInputStream;
import java.io.InputStream;
import java.security.KeyStore;
import java.util.List;

@Configuration
public class RestClientConfig {

//    @Value("${server.ssl.keystore.type}")
//    private String keyStoreType;
//
//    @Value("${server.ssl.keystore.path}")
//    private String keyStorePath;
//
//    @Value("${server.ssl.keystore.password}")
//    private String keyStorePassword;


    @Bean
    public RestTemplate restTemplate() throws Exception {

//        KeyStore trustStore = KeyStore.getInstance(keyStoreType);
//        try (InputStream is = new FileInputStream(keyStorePath)) {
//            trustStore.load(is, keyStorePassword.toCharArray());
//        }

        // доверяем любому сертификату
        SSLContext sslContext = SSLContexts.custom()
//                .loadTrustMaterial((chain, authType) -> true)
                .loadTrustMaterial(null, new TrustAllStrategy())
                .build();

        SSLConnectionSocketFactory sslSocketFactory = SSLConnectionSocketFactoryBuilder.create()
                .setSslContext(sslContext)
                .setHostnameVerifier(NoopHostnameVerifier.INSTANCE) // добавил
                .build();

        HttpClientConnectionManager cm = PoolingHttpClientConnectionManagerBuilder.create()
                .setSSLSocketFactory(sslSocketFactory)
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
