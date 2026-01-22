package com.week4.spring;

import com.week4.spring.config.AppConfig;
import com.week4.spring.service.Car;
import com.week4.spring.service.Engine;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {

        ApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        Engine engine = context.getBean(Engine.class);

//        engine.start();

        Car car = context.getBean(Car.class);

        car.drive();
    }
}
