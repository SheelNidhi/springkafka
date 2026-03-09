package com.example.sptingkafka.common;

import org.springframework.stereotype.Component;

@Component
public class Mackbook implements Computer{
    @Override
    public void compile() {
        System.out.println("Compile MackBook");
    }
}
