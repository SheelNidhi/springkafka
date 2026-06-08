package com.example.sptingkafka.config;

import org.springframework.context.annotation.Configuration;

@Configuration
public class Engine {
    String favurite_name;
    int speedLimit;
    public Engine(int speedLimit){
        this.speedLimit = speedLimit;

    }
}
