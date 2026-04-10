package com.example.collections.arraylistofobjects;

import java.util.ArrayList;

public class Student {

    String name;
    int age;

    Student(String name, int age){
        this.name = name;
        this.age = age;
    }

    void showStudent(){

        System.out.println("Name: "+name);
        System.out.println("Age: "+ age);

    }

}


class StudentTest{

    public static void main(String[] args) {
        
        ArrayList<Student> students = new ArrayList<>();

        Student s1 = new Student("Chaitanya",25);
        Student s2 = new Student("Sai",26);
        Student s3 = new Student("Gandi",25);

        students.add(s1);
        students.add(s2);
        students.add(s3);

        // for(Student s:students){
        //     s.showStudent();
        // }


        // Student first = students.get(0);

        // first.showStudent();


        // students.remove(1);

        boolean isFound = false;

        for(Student s:students){

            if(s.name.equalsIgnoreCase("Alex")){
                
                isFound = true;
                s.showStudent();
            }

        }

        if(!isFound){

            System.out.println("Student not found");

        }

        // System.out.println("ArrayList size: "+students.size());
    }
}
