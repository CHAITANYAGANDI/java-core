package com.example.interfaces.staticmethods;

public class SmartPhone implements Camera{


    @Override
    public void takePhoto(){

        System.out.println("Taking Photo");
    }
}

class SmartTest{

    public static void main(String[] args) {
        
        Camera c = new SmartPhone();

        c.takePhoto();
        Camera.info();
    }

 
}
