package org.autor.autor.clean.architecture.application.ports.input;

import org.autor.autor.clean.architecture.domain.model.Author;

//El usecase sirve como orquestador , la logica de negocio va en el paquete service , cualquier cosa que sean paso a seguir en usecases
public interface IAuthorUseCase {
    Author create(Author author);
}
