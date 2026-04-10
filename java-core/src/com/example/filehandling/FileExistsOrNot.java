package com.example.filehandling;

import java.io.File;

public class FileExistsOrNot {

    public static void main(String[] args) {

        File file = new File("data.txt");

        if(file.exists()){

            System.out.println("File exists");
        }

        else{

            System.out.println("File doesn't exist");
        }
        

    }

}
