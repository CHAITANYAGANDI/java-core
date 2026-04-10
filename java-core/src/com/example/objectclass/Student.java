package com.example.objectclass;

import java.util.Objects;

public class Student {

    String name;
    int age;

    Student(String name, int age){

        this.name = name;
        this.age = age;
    }

    @Override
    public String toString(){

        return "Student{name = '"+ name +"', age=" + age + "}";
    }

    @Override
    public boolean equals(Object obj){

        if(this == obj){
            return true;
        }

        if(getClass()!=obj.getClass() || obj ==null){

            return false;
        }

        Student other = (Student) obj;

        return age == other.age && Objects.equals(name, other.name);
    }

    @Override
    public int hashCode(){

        return Objects.hash(name,age);
    }

    
}

class StudentTest{
    

    public static void main(String[] args) {
        
        // Student s = new Student("Chaitanya",25);

        // System.out.println(s);

        Student s1 = new Student("Chaitanya",25);

        Student s2 = new Student("Chaitanya",25);

        Student s3 = new Student("Ravi",22);

        System.out.println(s1);
        System.out.println(s1.equals(s2));
        System.out.println(s1.equals(s3));
        System.out.println(s1.hashCode());
        System.out.println(s2.hashCode());
        System.out.println(s3.hashCode());


        System.out.println(s1.getClass());
        System.out.println(s2.getClass().getName());

    }
}