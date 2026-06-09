package org.example;

import java.util.ArrayList;
import java.util.Dictionary;
import java.util.Hashtable;
import java.util.List;

public class LibraryCatalog
{
    List<Book> bookList = new ArrayList<>();
    Dictionary<Integer, String> rentedBooks = new Hashtable<>();

    public void rentItem(Integer rentedBookId, String renterName) {
        rentedBooks.put(rentedBookId, renterName);
        System.out.println(rentedBookId + " has rented by: "+ renterName);
    }
    public void showRentedBooks() {
        System.out.println(rentedBooks);
    }

    public void returnItem(Integer rentedBookId) {
        for(Book i : bookList){
            if (i.bookId.equals(rentedBookId)){
                rentedBooks.remove(i.bookId);
                return;
            }
        }
        System.out.println("Cannot find a book with this book ID: "+ rentedBookId);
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