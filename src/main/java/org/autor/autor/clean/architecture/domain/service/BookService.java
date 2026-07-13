package org.autor.autor.clean.architecture.domain.service;

import org.autor.autor.clean.architecture.domain.model.Author;
import org.autor.autor.clean.architecture.domain.model.Book;

import java.util.List;

public class BookService {
    //Las logicas de negocio no tienen una implementacion , por que los servicios no salen a el exterior
    //El servicio siempre va a ser unico, solo necesito una clase , no una implementacion
    public static List<Book> filterByAuthorNameAndYear(List<Author> authors, String authorName, String year){
        return authors.stream()
                .filter(author -> author.getFirstName().equalsIgnoreCase(authorName))
                .flatMap(author -> author.getBooks().stream())
                .filter(book -> year.equalsIgnoreCase(book.getYear()))
                .toList();
    }
}
