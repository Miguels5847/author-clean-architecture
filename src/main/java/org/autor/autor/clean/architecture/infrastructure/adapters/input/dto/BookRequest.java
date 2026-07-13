package org.autor.autor.clean.architecture.infrastructure.adapters.input.dto;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BookRequest {
    private String bookName;
    private String year;
    private UUID authorId;
}
