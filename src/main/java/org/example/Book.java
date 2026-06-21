package org.example;

import java.util.Objects;

public class Book extends LibraryItem{
    int pageCount;

    public Book(Integer itemId, String itemName, String itemCreatorName, int pageCount) {
        super(itemId, itemName, itemCreatorName);
        this.pageCount = pageCount;
    }
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Book book = (Book) o;
        return pageCount == book.pageCount;
    }
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), pageCount);
    }
    @Override
    public String toString() {
        return "Book{" +
                "pageCount=" + pageCount +
                ", itemCreatorName='" + itemCreatorName + '\'' +
                ", itemName='" + itemName + '\'' +
                ", itemId=" + itemId +
                '}';
    }
}
