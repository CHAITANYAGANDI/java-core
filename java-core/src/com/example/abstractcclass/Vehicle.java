package com.example.abstractcclass;

public abstract class Vehicle {
    
    abstract void start();

    void stop(){

        System.out.println("Vehicle stops");
    }
}


class Car extends Vehicle{

    @Override
    void start(){
        System.out.println("Car Starts");
    }

}

class CarTest{

    public static void main(String[] args) {
        
        Car c = new Car();

        c.start();
        c.stop();
    }
}