package com.alves.emprestimolivro.repository;

import com.alves.emprestimolivro.domain.Livro;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LivroRepository extends JpaRepository<Livro, Long> {
    Boolean findByIsbn(@NotBlank Short isbn);
}
