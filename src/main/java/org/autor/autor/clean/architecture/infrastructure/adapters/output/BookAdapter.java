package org.autor.autor.clean.architecture.infrastructure.adapters.output;

import org.autor.autor.clean.architecture.application.ports.output.BookPort;
import org.autor.autor.clean.architecture.domain.model.Author;
import org.autor.autor.clean.architecture.domain.model.Book;
import org.autor.autor.clean.architecture.infrastructure.adapters.output.mapper.BookEntityMapper;
import org.springframework.stereotype.Component;

@Component
public class BookAdapter implements BookPort {

    private final BookEntityRepository repository;
    private final AuthorEntityRepository authorRepository;

    public BookAdapter(BookEntityRepository repository, AuthorEntityRepository authorRepository) {
        this.repository = repository;
        this.authorRepository = authorRepository;
    }

    @Override
    public Book create(Book book) {
        AuthorEntity authorEntity = authorRepository.findById(book.getAuthor().getId())
                .orElseThrow(() -> new IllegalArgumentException("Author not found: " + book.getAuthor().getId()));

        BookEntity bookEntity = BookEntityMapper.INSTANCE.toBookEntity(book);
        bookEntity.setAuthor(authorEntity);

        BookEntity saved = repository.save(bookEntity);

        Book result = BookEntityMapper.INSTANCE.toBook(saved);
        Author ref = new Author();
        ref.setId(authorEntity.getId());
        ref.setFirstName(authorEntity.getFirstName());
        ref.setLastName(authorEntity.getLastName());
        result.setAuthor(ref);
        return result;
    }
}
