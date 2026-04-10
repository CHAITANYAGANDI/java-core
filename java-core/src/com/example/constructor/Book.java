package com.example.constructor;

public class Book {

    String title;
    String author;
    double price;

    Book(){


    }

    Book(String title, String author, double price){

        this.title = title;
        this.author = author;
        this.price = price;
    }

    void showBook(){

        System.out.println("Book title: "+title);
        System.out.println("Book author: "+author);
        System.out.println("Book price: "+price);

    }

}


class BookTest{

    public static void main(String[] args) {
        
        Book b = new Book();

        b.author = "William Shakespeare";
        b.title = "Hamlet";
        b.price = 49.99;

        Book b2 = new Book("Hamlet","William Shakespeare",49.99);

        b.showBook();
        b2.showBook();
    }
}