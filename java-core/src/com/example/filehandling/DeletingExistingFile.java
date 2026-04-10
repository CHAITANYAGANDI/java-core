package com.example.filehandling;



import java.io.File;
import java.io.IOException;



public class DeletingExistingFile {

    public static void main(String[] args) {

     

            File file = new File("data.txt");

            if(file.delete()){

                System.out.println("File deleted successfully");
            }

            else{

                System.out.println("File not foud");
            }


    }


}