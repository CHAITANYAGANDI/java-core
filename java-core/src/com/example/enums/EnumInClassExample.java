package com.example.enums;

class User{

    String name;
    Status status;

    User(String name, Status status){

        this.name = name;
        this.status = status;
    }

}
public class EnumInClassExample {

    public static void main(String[] args) {
        
        User user = new User("Chaitanya", Status.ACTIVE);

        System.out.println(user.name);
        System.out.println(user.status);
    }

}
