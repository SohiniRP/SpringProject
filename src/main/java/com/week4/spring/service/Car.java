package com.week4.spring.service;

public class Car {

    private final Engine engine;


    public Car(Engine engine) {
        this.engine = engine;
    }

    public void drive(){
        engine.start();
        System.out.println("Car has started");
    }
}
