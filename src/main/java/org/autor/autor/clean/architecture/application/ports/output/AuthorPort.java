package org.autor.autor.clean.architecture.application.ports.output;

import org.autor.autor.clean.architecture.domain.model.Author;

import java.util.List;

public interface AuthorPort {

    Author create(Author author);

    List<Author> findAll();
}
