package com.example.polymorphism.isinstanceof;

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


        Employee e2 =  new Tester();

        if (e1 instanceof Developer){
            
            Developer d = (Developer) e1;
            d.debug();
        }

        if(!(e2 instanceof Developer)){
            System.out.println("e2 is not a developer");
        }

       


        
    }
}