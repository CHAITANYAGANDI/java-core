package com.example.inheritance.hierarchical;

public class Shape {
    
    String color;
}

class Circle extends Shape{

    void drawCircle(){

        System.out.println("Drawing Circle");
    }
}

class Rectangle extends Shape{

    void drawRectangle(){

        System.out.println("Drawing Rectangle");
    }
}


class ShapeTest{

    public static void main(String[] args) {
        
        Circle c = new Circle();
        Rectangle r =  new Rectangle();

        c.color = "red";
        r.color = "green";
        System.out.println(c.color);
        System.out.println(r.color);
        c.drawCircle();
        r.drawRectangle();
    }
}