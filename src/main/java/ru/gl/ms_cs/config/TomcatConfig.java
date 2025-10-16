package ru.gl.ms_cs.config;

import org.apache.catalina.connector.Connector;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.embedded.tomcat.TomcatServletWebServerFactory;
import org.springframework.boot.web.servlet.server.ServletWebServerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// видимо это не понадобится, так как надо настраивать прокси ПЕРЕД сервером
// один и тот же порт не может принимать запросы и по http, и по https
//@Configuration
public class TomcatConfig {

    private ServerProperties serverProperties;

    @Autowired
    public TomcatConfig(ServerProperties serverProperties) {
        this.serverProperties = serverProperties;
    }

    @Bean
    public ServletWebServerFactory addHttpConnector() {
        TomcatServletWebServerFactory tomcat = new TomcatServletWebServerFactory();
        tomcat.addAdditionalTomcatConnectors(createHttpConnector());
        return tomcat;
    }

    private Connector createHttpConnector() {
        Connector connector = new Connector(TomcatServletWebServerFactory.DEFAULT_PROTOCOL);
        connector.setScheme("http");
        connector.setPort(8080);
        connector.setSecure(false);
        connector.setRedirectPort(Integer.parseInt(serverProperties.getPort()));

        return connector;
    }
}
