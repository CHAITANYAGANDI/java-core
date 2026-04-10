package com.example.filehandling;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class UserInteractiveWriting {

    public static void main(String[] args) {
        
        try{

            Scanner sc = new Scanner(System.in);

            FileWriter fw = new FileWriter("usernotes.txt",true);
             
            System.out.println("Enter some text to write data into file");
            
            String line = sc.nextLine();

            fw.write("\n"+line);
            fw.close();
            sc.close();

            System.out.println("User note appended successfully");

        }

        catch(IOException e){

            System.out.println("Error writing file");
        }
    }

}
