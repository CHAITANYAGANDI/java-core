package com.example.statickeyword.staticmethod;

public class Student {

    static String college = "Northeaster University";
    String name;

    static void showCollege(){

        System.out.println(college);
    }

}


class StudentTest{

    public static void main(String[] args) {
        
        Student.showCollege();
    }
}