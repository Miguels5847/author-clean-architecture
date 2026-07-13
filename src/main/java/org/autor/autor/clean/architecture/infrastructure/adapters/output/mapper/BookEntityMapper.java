package org.autor.autor.clean.architecture.infrastructure.adapters.output.mapper;

import org.autor.autor.clean.architecture.domain.model.Book;
import org.autor.autor.clean.architecture.infrastructure.adapters.output.BookEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface BookEntityMapper {

    BookEntityMapper INSTANCE = Mappers.getMapper(BookEntityMapper.class);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "author", ignore = true)
    BookEntity toBookEntity(Book book);

    @Mapping(target = "author", ignore = true)
    Book toBook(BookEntity bookEntity);
}
