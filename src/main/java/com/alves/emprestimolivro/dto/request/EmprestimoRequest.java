package com.alves.emprestimolivro.dto.request;

import com.alves.emprestimolivro.domain.roles.StatusEmprestimo;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record EmprestimoRequest(
        @NotNull Long usuarioId,
        @NotNull Long livroId,
        @NotNull LocalDateTime emprestadoEm,
        @NotNull LocalDateTime previstoPara,
        @NotNull LocalDateTime devolvidoEm,
        @NotNull StatusEmprestimo statusEmprestimo
) {
}
