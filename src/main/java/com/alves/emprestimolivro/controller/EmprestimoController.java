package com.alves.emprestimolivro.controller;

import com.alves.emprestimolivro.dto.request.EmprestimoRequest;
import com.alves.emprestimolivro.dto.response.EmprestimoResponse;
import com.alves.emprestimolivro.service.EmprestimoService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/emprestimo")
public class EmprestimoController {

    private final EmprestimoService emprestimoService;

    public EmprestimoController(EmprestimoService emprestimoService) {
        this.emprestimoService = emprestimoService;
    }

    @GetMapping("/find")
    public ResponseEntity<Page<EmprestimoResponse>> findAll(Pageable pageable) {
        return ResponseEntity.ok(emprestimoService.findAll(pageable));
    }

    @PostMapping("/create")
    public ResponseEntity<EmprestimoResponse> create(@RequestBody @Valid EmprestimoRequest req, Authentication auth) {
        return ResponseEntity.status(HttpStatus.CREATED).body(emprestimoService.create(req, auth));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<EmprestimoResponse> update(@PathVariable Long id, @RequestBody @Valid EmprestimoRequest req, Authentication auth) {
        return ResponseEntity.ok(emprestimoService.update(id, req, auth));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id, Authentication auth) {
        emprestimoService.delete(id, auth);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
