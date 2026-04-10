package com.example.menudrivenconsolestructure;

import java.util.Scanner;

public class MenuDrivenExample {

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        

        while(true){

            System.out.println("1. Say Hello");

            System.out.println("2. Exit");

            int userInput = input.nextInt();

            if(userInput==(1)){

            System.out.println("Hello");

            }

            else if(userInput == 2){

                System.out.println("Exiting....");
                break;
            }

            else{

                System.out.println("Invalid choice");
            }

        }

        input.close();

        
    }

}
