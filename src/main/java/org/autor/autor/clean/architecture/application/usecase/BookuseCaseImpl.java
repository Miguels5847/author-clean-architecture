package org.autor.autor.clean.architecture.application.usecase;

import org.autor.autor.clean.architecture.application.ports.input.IBookUseCase;
import org.autor.autor.clean.architecture.application.ports.output.AuthorPort;
import org.autor.autor.clean.architecture.application.ports.output.BookPort;
import org.autor.autor.clean.architecture.domain.model.Author;
import org.autor.autor.clean.architecture.domain.model.Book;
import org.autor.autor.clean.architecture.domain.service.BookService;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BookuseCaseImpl implements IBookUseCase {
    private final BookPort bookPort;
    private final AuthorPort authorPort;

    public BookuseCaseImpl(BookPort bookPort, AuthorPort authorPort) {
        this.bookPort = bookPort;
        this.authorPort = authorPort;
    }

    @Override
    public Book create(Book book) {
        return bookPort.create(book);
    }

    @Override
    public List<Book> filterByAuthorNameAndYear(String authorName, String year) {
        List<Author> authors = authorPort.findAll();
        return BookService.filterByAuthorNameAndYear(authors, authorName, year);
    }
}
