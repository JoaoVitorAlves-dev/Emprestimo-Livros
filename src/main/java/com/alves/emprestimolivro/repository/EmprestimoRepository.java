package com.alves.emprestimolivro.repository;

import com.alves.emprestimolivro.domain.Emprestimo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long> {
    Optional<Emprestimo> findByIdAndUsuarioEmail(Long id, String name);
}
