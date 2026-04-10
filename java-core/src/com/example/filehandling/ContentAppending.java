package com.example.filehandling;

import java.io.FileWriter;
import java.io.IOException;

public class ContentAppending {

    public static void main(String[] args) {

        try{

            
            FileWriter fw = new FileWriter("notes.txt",true);

            fw.write("\nLearning File Handling");

            fw.close();

            System.out.println("Content appended successfully");
        }

        catch(IOException e){

            System.out.println("error in appending data to existing file");
        }
    }

}
