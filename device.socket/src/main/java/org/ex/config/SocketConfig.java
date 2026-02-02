package org.ex.config;


import org.ex.executor.SocketServerExecutor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SocketConfig {


    @Value("${device.server.port}")
    private int port;

    @Value("${device.server.accessToken}")
    private String accessToken;

    @Bean
    public SocketServerExecutor thunderSocketExecutor(){
        SocketServerExecutor socketServerExecutor = new SocketServerExecutor();
        socketServerExecutor.setPort(port);
        socketServerExecutor.setAccessToken(accessToken);
        return socketServerExecutor;
    }
}
