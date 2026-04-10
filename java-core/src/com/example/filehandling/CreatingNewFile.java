package com.example.filehandling;

import java.io.File;
import java.io.IOException;

public class CreatingNewFile {

    public static void main(String[] args) {

        try{

                    
            File file =  new File("data.txt");

            if(file.createNewFile()){

                System.out.println("File created successfully");
            }

            else{

                System.out.println("File already exists");

            }

        }

        catch(IOException e){

            System.out.println("File not created properly");
        }


    }

}
