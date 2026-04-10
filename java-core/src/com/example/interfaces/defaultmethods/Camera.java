package com.example.interfaces.defaultmethods;

public interface Camera {

    void takePhoto();

    default void recordVideo(){

        System.out.println("Recording video");
    }

}
