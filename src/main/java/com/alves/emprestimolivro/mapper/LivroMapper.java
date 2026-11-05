package com.alves.emprestimolivro.mapper;

import com.alves.emprestimolivro.domain.Livro;
import com.alves.emprestimolivro.dto.request.LivroRequest;
import com.alves.emprestimolivro.dto.response.LivroResponse;
import lombok.experimental.UtilityClass;

@UtilityClass
public class LivroMapper {

    public Livro toEntity(LivroRequest req) {
        Livro livro = new Livro();
        livro.setAutor(req.autor());
        livro.setEstoque(req.estoque());
        livro.setIsbn(req.isbn());
        livro.setTitulo(req.titulo());
        return livro;
    }

    public LivroResponse toDTO(Livro livro) {
        return new LivroResponse(
                livro.getId(), livro.getTitulo(), livro.getAutor(),
                livro.getIsbn(), livro.getEstoque()
        );
    }

}
