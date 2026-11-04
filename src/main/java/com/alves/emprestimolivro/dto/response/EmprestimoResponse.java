package com.alves.emprestimolivro.dto.response;

import com.alves.emprestimolivro.domain.roles.StatusEmprestimo;

import java.time.LocalDateTime;

public record EmprestimoResponse(
        Long id,
        String nomeUsuario,
        String tituloLivro,
        LocalDateTime emprestadoEm,
        LocalDateTime previstaPara,
        LocalDateTime devolvidoEm,
        StatusEmprestimo statusEmprestimo
) {
}
