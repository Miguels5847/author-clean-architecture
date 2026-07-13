package org.autor.autor.clean.architecture.application.ports.output;

import org.autor.autor.clean.architecture.domain.model.Book;

public interface BookPort {

    Book create(Book book);
}
