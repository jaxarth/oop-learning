package org.example;

import java.util.ArrayList;
import java.util.Dictionary;
import java.util.Hashtable;
import java.util.List;

public class LibraryCatalog
{
    List<LibraryItem> itemList = new ArrayList<>();
    Dictionary<Integer, String> rentedItems = new Hashtable<>();

    public void rentItem(Integer rentedItemId, String renterName) {
        rentedItems.put(rentedItemId, renterName);
        System.out.println(rentedItemId + " has rented by: "+ renterName);
    }
    public void showRentedItems() {
        System.out.println(rentedItems);
    }

    public void returnItem(Integer rentedItemId) {
        for(LibraryItem i : itemList){
            if (i.itemId.equals(rentedItemId)){
                rentedItems.remove(i.itemId);
                return;
            }
        }
        System.out.println("Cannot find a book with this book ID: "+ rentedItemId);
    }

    public void removeItem(LibraryItem item) {
        itemList.remove(item);
    }

    public void addItem(LibraryItem newItem) {itemList.add(newItem);
    }

    public void showInventory() {
        System.out.println(itemList);
    }
    public void searchByName(String name){
        List<LibraryItem> checkedItems = new ArrayList<>();
        for(LibraryItem i : itemList){
            if (i.itemName.equals(name)){
                checkedItems.add(i);
            }
        if(checkedItems.isEmpty()){
            System.out.println("Cannot find any item with this name: "+ name);
        }
        else{
            System.out.println(checkedItems);
            }
        }
    }
    public void searchByCreator(String authorName){
        List<LibraryItem> checkedItems = new ArrayList<>();
        for (LibraryItem i : itemList){
            if (authorName.equals(i.itemCreatorName)){
                checkedItems.add(i);
            }
        }
        if(checkedItems.isEmpty()){
            System.out.println("Cannot find any book for this author: "+ authorName);
        }
        else{
            System.out.println(checkedItems);
        }
    }
}