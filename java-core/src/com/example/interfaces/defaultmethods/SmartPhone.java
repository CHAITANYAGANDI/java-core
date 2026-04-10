package com.example.interfaces.defaultmethods;

public class SmartPhone implements Camera{

    @Override
    public void takePhoto(){

        System.out.println("Taking Photo");
    }

    @Override
    public void recordVideo(){

        System.out.println("SmartPhone recording HD video");
    }
}


class SmartTest{

    public static void main(String[] args) {
        
        Camera c = new SmartPhone();

        c.takePhoto();
        c.recordVideo();
    }
}