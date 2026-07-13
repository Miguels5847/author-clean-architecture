package org.autor.autor.clean.architecture.infrastructure.adapters.input.mapper;

import org.autor.autor.clean.architecture.domain.model.Author;
import org.autor.autor.clean.architecture.infrastructure.adapters.input.dto.AuthorRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AuthorRequestMapper {
    AuthorRequestMapper INSTANCE = Mappers.getMapper(AuthorRequestMapper.class);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "books", ignore = true)
    Author toAuthor(AuthorRequest authorRequest);
}
