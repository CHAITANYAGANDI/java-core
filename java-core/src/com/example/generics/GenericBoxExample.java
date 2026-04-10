package com.example.generics;


class Box<T>{

    private T value;

    public void setValue(T value){

        this.value = value;
    }

    public T getValue(){

        return value;
    }

    public static <T> void printValue(T value){

        System.out.println(value);
    }
}

    
public class GenericBoxExample {


    public static void main(String[] args) {
        
        Box<String> nameBox = new Box<>();
        Box<Integer> ageBox = new Box<>();

        nameBox.setValue("Chaitanya");
        ageBox.setValue(25);
        System.out.println(nameBox.getValue());

        System.out.println(ageBox.getValue());
    }


}
