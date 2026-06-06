package org.example;

import java.util.ArrayList;
import java.util.List;

public class LibraryCatalog
{
    List<Book> bookList = new ArrayList<>();

    public void rentItem() {

    }

    public void removeItem(Book book) {
        bookList.remove(book);
    }

    public void addItem(Book newBook) {
        bookList.add(newBook);
    }

    public void showInventory() {
        System.out.println(bookList);
    }
    public void searchByTitle(String name){
        List<Book> checkedBooks = new ArrayList<>();
        for (Book i : bookList){
            if (name.equals(i.title)){
                checkedBooks.add(i);
            }
        }
        if(checkedBooks.isEmpty()){
            System.out.println("Cannot find any books by this book name: "+ name);
        }
        else{
            System.out.println(checkedBooks);
        }
    }
    public void searchByAuthor(String authorName){
        List<Book> checkedBooks = new ArrayList<>();
        for (Book i : bookList){
            if (authorName.equals(i.author)){
                checkedBooks.add(i);
            }
        }
        if(checkedBooks.isEmpty()){
            System.out.println("Cannot find any books for this author: "+ authorName);
        }
        else{
            System.out.println(checkedBooks);
        }
    }
}