package com.alves.emprestimolivro.controller;

import com.alves.emprestimolivro.dto.request.LivroRequest;
import com.alves.emprestimolivro.dto.response.LivroResponse;
import com.alves.emprestimolivro.service.LivroService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/livro")
public class LivroController {

    private final LivroService livroService;

    public LivroController(LivroService livroService) {
        this.livroService = livroService;
    }

    @GetMapping("/find")
    public ResponseEntity<Page<LivroResponse>> findAll(Pageable pageable) {
        return ResponseEntity.ok(livroService.findAll(pageable));
    }

    @PostMapping("/create")
    public ResponseEntity<LivroResponse> create(@RequestBody @Valid LivroRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(livroService.create(req));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<LivroResponse> update(@PathVariable Long id, @RequestBody @Valid LivroRequest req) {
        return ResponseEntity.ok(livroService.update(id, req));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        livroService.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
