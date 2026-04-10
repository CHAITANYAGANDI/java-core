package com.example.filehandling;

import java.io.File;

public class GetFileInfo {

    public static void main(String[] args) {

        File file = new File("notes.txt");
        
    if (file.exists()) {
        String filename = file.getName();
        String filePath = file.getPath();
        String fileAbsPath = file.getAbsolutePath();
        boolean fileReadable = file.canRead();
        boolean fileWriteable = file.canWrite();

        System.out.println("File Name: " + filename);
        System.out.println("File Path: " + filePath);
        System.out.println("Absolute Path: " + fileAbsPath);
        System.out.println("Is Readable: " + fileReadable);
        System.out.println("Is Writeable: " + fileWriteable);
            } else {
                System.out.println("The file does not exist.");
            }
    }

}
