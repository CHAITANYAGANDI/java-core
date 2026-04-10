package com.example.encapsulation;

public class Employee {

    private double salary;

    public void setSalary(double salary){

        if(salary<0){
            System.out.println("Invalid salary");
        }
        else{

            this.salary = salary;

        }
        
    }

    public double getSalary(){

        return salary;
    }

}

class EmployeeTest{

    public static void main(String[] args) {
        
        Employee e = new Employee();
        e.setSalary(50000);
        System.out.println(e.getSalary());

        e.setSalary(-1000);

        System.out.println(e.getSalary());
    }
}
