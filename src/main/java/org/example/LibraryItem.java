package org.example;

import java.util.Objects;

public abstract class LibraryItem {
    private static Integer nextId = 1;
    Integer itemId;
    String itemName;
    String itemCreatorName;
    public LibraryItem(Integer itemId, String itemName, String itemCreatorName){
        this.itemId = nextId++;
        this.itemName = itemName;
        this.itemCreatorName = itemCreatorName;
    }
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        LibraryItem that = (LibraryItem) o;
        return Objects.equals(itemId, that.itemId) && Objects.equals(itemName, that.itemName) && Objects.equals(itemCreatorName, that.itemCreatorName);
    }
    @Override
    public int hashCode() {
        return Objects.hash(itemId, itemName, itemCreatorName);
    }
}
