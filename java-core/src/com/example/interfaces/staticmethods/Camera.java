package com.example.interfaces.staticmethods;

public interface Camera {

    void takePhoto();
    static void info(){

        System.out.println("This is Camera interface");
    }

}
