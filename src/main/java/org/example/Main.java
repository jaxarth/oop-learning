package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args)
        {
            LibraryCatalog catalog = new LibraryCatalog();
            Book book1 = new Book("Crazy Book","John Crazy", 350);
            Book book2 = new Book("Not Boring Book","John Crazy", 250);
            Book book3 = new Book("An Entirely Different Book","Edward Book", 156);
            catalog.addItem(book1);
            catalog.addItem(book2);
            catalog.addItem(book3);
            catalog.searchByTitle("Crazy");
            catalog.searchByTitle("An Entirely Different Book");
            catalog.searchByAuthor("John Crazy");
        }
    }