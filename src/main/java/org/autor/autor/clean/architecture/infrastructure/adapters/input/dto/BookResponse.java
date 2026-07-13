package org.autor.autor.clean.architecture.infrastructure.adapters.input.dto;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BookResponse {
    private UUID id;
    private String bookName;
    private String year;
    private String authorFirstName;
    private String authorLastName;
}
