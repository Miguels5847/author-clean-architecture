package org.autor.autor.clean.architecture.application.usecase;

import org.autor.autor.clean.architecture.application.ports.input.IAuthorUseCase;
import org.autor.autor.clean.architecture.application.ports.output.AuthorPort;
import org.autor.autor.clean.architecture.domain.model.Author;
import org.springframework.stereotype.Component;

//Se pone component por que no hay implementacion usecase
@Component
public class AuthorUseCaseImpl implements IAuthorUseCase {
    private final AuthorPort authorPort;

    public AuthorUseCaseImpl(AuthorPort authorPort) {
        this.authorPort = authorPort;
    }

    @Override
    public Author create(Author author) {
        return authorPort.create(author);
    }
}
