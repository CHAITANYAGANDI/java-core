package com.example.enums;

public class EnumSwitchExample {

    public static void main(String[] args) {

        Day today = Day.WEDNESDAY;

        switch(today){

            case MONDAY:
                {
                    System.out.println("Start of the week");
                    break;
                }

            case TUESDAY:
                {
                    System.out.println("Second day");
                    break;
                } 
                    System.out.println("Midweek");
                    break;
                }
        }
        
    }

}
