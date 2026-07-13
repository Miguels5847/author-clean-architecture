package org.autor.autor.clean.architecture.infrastructure.adapters.output;

import org.autor.autor.clean.architecture.application.ports.output.AuthorPort;
import org.autor.autor.clean.architecture.domain.model.Author;
import org.autor.autor.clean.architecture.domain.model.Book;
import org.autor.autor.clean.architecture.infrastructure.adapters.output.mapper.AuthorEntityMapper;
import org.autor.autor.clean.architecture.infrastructure.adapters.output.mapper.BookEntityMapper;
import org.springframework.stereotype.Component;

import java.util.List;

//Por que no se pone @service , ni @repository , por que en springboot no hay anotaciones para arquitectura limpia
@Component
public class AuthorAdapter implements AuthorPort {

    private final AuthorEntityRepository repository;

    public AuthorAdapter(AuthorEntityRepository repository) {
        this.repository = repository;
    }

    @Override
    public Author create(Author author) {
        AuthorEntity authorEntity = repository.save(
                AuthorEntityMapper.INSTANCE.toAuthorEntity(author)
        );
        return AuthorEntityMapper.INSTANCE.toAuthor(authorEntity);
    }

    @Override
    public List<Author> findAll() {
        return repository.findAll().stream()
                .map(this::toAuthorWithBooks)
                .toList();
    }

    private Author toAuthorWithBooks(AuthorEntity entity) {
        Author author = AuthorEntityMapper.INSTANCE.toAuthor(entity);
        List<Book> books = entity.getBooks().stream()
                .map(bookEntity -> {
                    Book book = BookEntityMapper.INSTANCE.toBook(bookEntity);
                    Author ref = new Author();
                    ref.setId(entity.getId());
                    ref.setFirstName(entity.getFirstName());
                    ref.setLastName(entity.getLastName());
                    book.setAuthor(ref);
                    return book;
                })
                .toList();
        author.setBooks(books);
        return author;
    }
}
