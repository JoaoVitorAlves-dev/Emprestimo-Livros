package com.alves.emprestimolivro.dto.response;

public record LivroResponse(
        Long id,
        String titulo,
        String autor,
        Long isbn,
        Long estoque
) {
}
