package com.example.inheritance.single;

public class Vehicle {
    
    String brand;
    int speed;

}

class Car extends Vehicle{

    String fuelType;
}

class VehicleTest{

    public static void main(String[] args) {
        
        Car c = new Car();

        c.brand = "Audi";
        c.speed = 78;
        c.fuelType = "Diesel";

        System.out.println("Car Brand: "+c.brand);
        System.out.println("Car Speed: "+c.speed);
        System.out.println("Car Fuel Type: "+c.fuelType);
    }
}
