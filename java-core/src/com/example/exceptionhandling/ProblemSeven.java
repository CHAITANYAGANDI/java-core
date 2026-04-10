package com.example.exceptionhandling;


public class ProblemSeven {
        
        static void checkAge(int age) throws Exception{

            if(age<0){

                throw new Exception("Age cannot be negative");
            
            }
  
        }


        public static void main(String[] args) {
            try{

                checkAge(-2);

            }

            catch(Exception e){

                System.out.println(e.getMessage());
            }
            
        }
}
