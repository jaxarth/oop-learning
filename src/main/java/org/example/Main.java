package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void addBooks(LibraryCatalog catalog){
        Book book1 = new Book(1,"BookName1","authorName1",350);
        Book book2 = new Book(2,"Not Boring Book","John Crazy", 250);
        Book book3 = new Book(3,"An Entirely Different Book","Edward Book", 156);
        catalog.addItem(book1);
        catalog.addItem(book2);
        catalog.addItem(book3);
        CD cd1 = new CD(1,"CDName1","artistName1",15);
        CD cd2 = new CD(2,"CDName2","artistName2",5);
        catalog.addItem(cd1);
        catalog.addItem(cd2);
    }
    public static void main(String[] args)
        {
            LibraryCatalog catalog = new LibraryCatalog();
            addBooks(catalog);
            catalog.rentItem(1,"Kemal");
            catalog.showRentedItems();
            catalog.returnItem(1);
            catalog.returnItem(2);
            catalog.showRentedItems();
            catalog.showInventory();
        }
    }