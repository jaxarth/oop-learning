package org.example;

public class Book {
    String title;
    String author;
    int pageCount;
    public Book(String title, String author, int pageCount){
        this.title = title;
        this.author = author;
        this.pageCount = pageCount;
    }
    @Override
    public String toString() {
        return "Book Title: " + this.title + ", Author: " + this.author + ", Pages: " + this.pageCount;
    }
}
