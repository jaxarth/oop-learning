package org.example;

import java.util.Objects;

public class Book {
    Integer bookId;
    String title;
    String author;
    int pageCount;
    public Book(Integer bookId, String title, String author, int pageCount){
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.pageCount = pageCount;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return pageCount == book.pageCount && Objects.equals(bookId, book.bookId) && Objects.equals(title, book.title) && Objects.equals(author, book.author);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bookId, title, author, pageCount);
    }
        public String toString() {
        return "Book[bookId %d, title: %s, author: %s, pages: %d]".formatted(bookId,title, author, pageCount);
    }
}
