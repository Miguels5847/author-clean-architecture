package org.autor.autor.clean.architecture.domain.model;
//Prohibido utilizar lombok , por que la capa de dominio es ajena de librerias ajenas

import java.util.UUID;

public class Book {
    private UUID id;
    private String bookName;
    private Author author;
    private String year;

    public Book() {}

    public Book(UUID id, String bookName, Author author, String year) {
        this.id = id;
        this.bookName = bookName;
        this.author = author;
        this.year = year;
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", bookName='" + bookName + '\'' +
                ", author=" + (author != null ? author.getFirstName() + " " + author.getLastName() : null) +
                ", year='" + year + '\'' +
                '}';
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public String getBookName() { return bookName; }
    public void setBookName(String bookName) { this.bookName = bookName; }
    public Author getAuthor() { return author; }
    public void setAuthor(Author author) { this.author = author; }
    public String getYear() { return year; }
    public void setYear(String year) { this.year = year; }
}
