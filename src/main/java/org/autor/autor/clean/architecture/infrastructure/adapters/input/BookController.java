package org.autor.autor.clean.architecture.infrastructure.adapters.input;

import org.autor.autor.clean.architecture.application.ports.input.IBookUseCase;
import org.autor.autor.clean.architecture.domain.model.Book;
import org.autor.autor.clean.architecture.infrastructure.adapters.input.dto.BookRequest;
import org.autor.autor.clean.architecture.infrastructure.adapters.input.dto.BookResponse;
import org.autor.autor.clean.architecture.infrastructure.adapters.input.mapper.BookRequestMapper;
import org.autor.autor.clean.architecture.infrastructure.adapters.input.mapper.BookResponseMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/books")
public class BookController {
    private final IBookUseCase bookUseCase;

    public BookController(IBookUseCase bookUseCase) {
        this.bookUseCase = bookUseCase;
    }

    @PostMapping
    public ResponseEntity<BookResponse> create(@RequestBody BookRequest request) {
        Book book = bookUseCase.create(
                BookRequestMapper.INSTANCE.toBook(request)
        );
        return new ResponseEntity<>(
                BookResponseMapper.INSTANCE.toBookResponse(book),
                HttpStatus.CREATED
        );
    }

    @GetMapping
    public ResponseEntity<List<BookResponse>> filterByAuthorNameAndYear(
            @RequestParam String authorName,
            @RequestParam String year) {
        List<Book> books = bookUseCase.filterByAuthorNameAndYear(authorName, year);
        List<BookResponse> response = books.stream()
                .map(BookResponseMapper.INSTANCE::toBookResponse)
                .toList();
        return ResponseEntity.ok(response);
    }
}
