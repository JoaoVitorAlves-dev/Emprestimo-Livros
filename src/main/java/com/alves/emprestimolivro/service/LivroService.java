package com.alves.emprestimolivro.service;

import com.alves.emprestimolivro.domain.Livro;
import com.alves.emprestimolivro.dto.request.LivroRequest;
import com.alves.emprestimolivro.dto.response.LivroResponse;
import com.alves.emprestimolivro.mapper.LivroMapper;
import com.alves.emprestimolivro.repository.LivroRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class LivroService {

    private final LivroRepository livroRepository;

    public LivroService(LivroRepository livroRepository) {
        this.livroRepository = livroRepository;
    }

    public Page<LivroResponse> findAll(Pageable pageable) {
        return livroRepository.findAll(pageable).map(LivroMapper::toDTO);
    }

    public LivroResponse create(LivroRequest req) {
        if (livroRepository.findByIsbn(req.isbn())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "isbn já existe.");
        }

        Livro entity = LivroMapper.toEntity(req);

        return LivroMapper.toDTO(livroRepository.save(entity));
    }

    public LivroResponse update(Long id, LivroRequest req) {
        Livro livro = livroRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        if (!livro.getIsbn().equals(req.isbn())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "isbn diferentes.");
        }

        livro.setTitulo(req.titulo());
        livro.setIsbn(req.isbn());
        livro.setEstoque(req.estoque());
        livro.setAutor(req.autor());

        return LivroMapper.toDTO(livroRepository.save(livro));
    }

    public void delete(Long id) {
        livroRepository.findById(id).ifPresent(livroRepository::delete);
    }

}
