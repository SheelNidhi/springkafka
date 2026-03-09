package com.example.sptingkafka.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EngineConfig {


    @Value("${engine.specialcar.speedLimit}")
    public int speedLimit;


    @Value("${engine.slowcar}")
    public int slowspeedLimit;
    @Bean
    public Engine slowEngine(){
        return  new Engine(slowspeedLimit);
    }
    @Bean
    public Engine fastEngine(){
        return  new Engine(speedLimit);
    }
}
