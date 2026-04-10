package com.example.finalkeyword.finalclass;

final class Bike {

    void run(){

        System.out.println("Bike runs");
    }

}


class AnimalTest{

    public static void main(String[] args) {
        
        Bike b = new Bike();

        b.run();
    }
}