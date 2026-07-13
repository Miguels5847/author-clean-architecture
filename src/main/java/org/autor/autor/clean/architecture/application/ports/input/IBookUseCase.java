package org.autor.autor.clean.architecture.application.ports.input;

import org.autor.autor.clean.architecture.domain.model.Book;

import java.util.List;

public interface IBookUseCase {
    Book create(Book book);

    List<Book> filterByAuthorNameAndYear(String authorName, String year);
}
