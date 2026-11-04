package com.alves.emprestimolivro.dto.response;

public record LivroResponse(
        Long id,
        String titulo,
        String autor,
        Short isbn,
        Long estoque
) {
}
