package com.example.interfaces.multipleinterfaces;

public class SmartPhone implements Camera,MusicPlayer {


    @Override
    public void takePhoto(){

        System.out.println("Taking photo");
    }

    @Override
    public void playMusic(){
        System.out.println("Playing music");
    }

}


class SmartTest{

    public static void main(String[] args) {
        
        SmartPhone sp = new SmartPhone();

        sp.takePhoto();
        sp.playMusic();

        Camera c = new SmartPhone();

        c.takePhoto();

        MusicPlayer m = new SmartPhone();
    
        m.playMusic();


    }
}