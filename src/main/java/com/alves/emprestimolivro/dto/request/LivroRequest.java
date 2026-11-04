package com.alves.emprestimolivro.dto.request;

import jakarta.validation.constraints.NotBlank;

public record LivroRequest(
        @NotBlank String titulo,
        @NotBlank String autor,
        @NotBlank Short isbn,
        @NotBlank Long estoque
) {
}
