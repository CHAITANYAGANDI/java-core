package com.example.exceptionhandling;

public class InvalidAgeException extends Exception{

    public InvalidAgeException(String message){

        super(message);
    }
    
}


class AgeValidator{

    static void checkAge(int age) throws InvalidAgeException{

        if(age<0){

            throw new InvalidAgeException("Age cannot be negative");
        }
    }


}

class ExceptionTest{

    public static void main(String[] args) {
        
        try{

            AgeValidator.checkAge(-1);
        }

        catch(InvalidAgeException e){

            System.out.println(e.getMessage());
        }
    }
}