package com.example.polymorphism.upcastinganddowncasting;

public class Employee {
    
    void work(){

        System.out.println("Employee works");
    }
}



class Developer extends Employee{

    @Override
    void work(){

        System.out.println("Developer writes code");
    }

    void debug(){

        System.out.println("Developer debugs code");
    }
}

class Tester extends Employee{

    @Override
    void work(){

        System.out.println("Tester tests application");
    }
}

class EmployeeTest{

    public static void main(String[] args) {
        //upcasting
        Employee e1 = new Developer();

        // Employee e2 =  new Tester();

        // e1.work();
        // e2.work();

        // Developer d = new Developer();
        
        // d.work();
        // d.debug();

        // dowcasting
        Developer d = (Developer) e1;

        d.debug();

       


        
    }
}