package com.example.generics;


class Pair<K,V>{

    private K key;
    private V value;

    public void setKey(K key){
        this.key = key;
    }

    public void setValue(V value){

        this.value = value;
    }


    public K getKey(){

        return key;
    }

    public V getValue(){

        return value;
    }

}

public class GenericPairExample {


    public static void main(String[] args) {

        
    Pair<String,Integer> student = new Pair<>();

    student.setKey("Chaitanya");
    student.setValue(25);

    System.out.println(student.getKey());

    System.out.println(student.getValue());
        
    }
}
