package com.example.sptingkafka.accessories;

import com.example.sptingkafka.config.Engine;
import com.example.sptingkafka.config.EngineConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class Car {

    @Autowired
    EngineConfig engineConfig;
    @Bean
    public Engine buildSlowEngine(Engine engine){
        return engineConfig.slowEngine();
    }
    public  void doPrint(){
       Engine engine= engineConfig.fastEngine();
        System.out.println(engine);
    }
}
