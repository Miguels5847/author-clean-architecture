package org.autor.autor.clean.architecture.infrastructure.adapters.input.mapper;

import org.autor.autor.clean.architecture.domain.model.Author;
import org.autor.autor.clean.architecture.infrastructure.adapters.input.dto.AuthorResponse;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AuthorResponseMapper {
    AuthorResponseMapper INSTANCE = Mappers.getMapper(AuthorResponseMapper.class);
    AuthorResponse toAuthorResponse(Author author);
}
