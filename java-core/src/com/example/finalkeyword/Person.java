package com.example.finalkeyword;

public class Person {

    final String country = "India";

    void showCountry(){

        System.out.println(country);
    }

}


class PersonTest{

    public static void main(String[] args) {
        
        Person p =new Person();

        p.showCountry();
    }
}