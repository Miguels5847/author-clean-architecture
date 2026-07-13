package org.autor.autor.clean.architecture.infrastructure.adapters.output.mapper;

import org.autor.autor.clean.architecture.domain.model.Author;
import org.autor.autor.clean.architecture.infrastructure.adapters.output.AuthorEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AuthorEntityMapper {

    AuthorEntityMapper INSTANCE = Mappers.getMapper(AuthorEntityMapper.class);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "books", ignore = true)
    AuthorEntity toAuthorEntity(Author author);

    @Mapping(target = "books", ignore = true)
    Author toAuthor(AuthorEntity authorEntity);
}
