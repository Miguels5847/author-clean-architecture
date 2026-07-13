package org.autor.autor.clean.architecture.infrastructure.adapters.input.mapper;

import org.autor.autor.clean.architecture.domain.model.Author;
import org.autor.autor.clean.architecture.domain.model.Book;
import org.autor.autor.clean.architecture.infrastructure.adapters.input.dto.BookRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.util.UUID;

@Mapper
public interface BookRequestMapper {
    BookRequestMapper INSTANCE = Mappers.getMapper(BookRequestMapper.class);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "author", source = "authorId", qualifiedByName = "authorFromId")
    Book toBook(BookRequest bookRequest);

    @Named("authorFromId")
    default Author authorFromId(UUID authorId) {
        if (authorId == null) return null;
        Author author = new Author();
        author.setId(authorId);
        return author;
    }
}
