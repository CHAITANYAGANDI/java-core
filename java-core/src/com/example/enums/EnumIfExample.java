package com.example.enums;

public class EnumIfExample {

    public static void main(String[] args) {
        
        Day today = Day.MONDAY;

        if(today == Day.MONDAY){

            System.out.println("Start of the week");
        }
        else if(today == Day.TUESDAY){

            System.out.println("Second day");
        }

        else{

            System.out.println("Another Day");
        }
    }
    
}


enum Day {

    MONDAY,TUESDAY,WEDNESDAY;

}
