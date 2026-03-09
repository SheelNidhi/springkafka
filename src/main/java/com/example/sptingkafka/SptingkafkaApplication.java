package com.example.sptingkafka;

import com.example.sptingkafka.accessories.Car;
import com.example.sptingkafka.config.Engine;
import org.apache.catalina.core.ApplicationContext;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class SptingkafkaApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context= SpringApplication.run(SptingkafkaApplication.class, args);
		Dev dev = context.getBean(Dev.class);
		dev.build();
		Car car = context.getBean(Car.class);
		Engine engine = context.getBean(Engine.class);
		car.doPrint();
	}

}
