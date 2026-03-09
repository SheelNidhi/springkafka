package com.example.sptingkafka;

import com.example.sptingkafka.common.Computer;
import com.example.sptingkafka.common.Laptop;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Dev {


    @Autowired
    @Qualifier("laptop")
    Computer comp;

    public void build(){
        comp.compile();
        System.out.println("building something");
    }
}
