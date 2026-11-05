package com.alves.emprestimolivro.controller;

import com.alves.emprestimolivro.dto.request.LoginRequest;
import com.alves.emprestimolivro.dto.request.RefreshTokenRequest;
import com.alves.emprestimolivro.dto.request.RegisterRequest;
import com.alves.emprestimolivro.dto.response.RefreshTokenResponse;
import com.alves.emprestimolivro.dto.response.UsuarioResponse;
import com.alves.emprestimolivro.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuario/auth")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping("/refresh")
    public ResponseEntity<RefreshTokenResponse> refresh(@RequestBody @Valid RefreshTokenRequest req) {
        return ResponseEntity.ok(usuarioService.refresh(req.refreshToken()));
    }

    @PostMapping("/register")
    public ResponseEntity<UsuarioResponse> registrar(@RequestBody @Valid RegisterRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioService.register(req));
    }

    @PostMapping("/login")
    public ResponseEntity<RefreshTokenResponse> login(@RequestBody @Valid LoginRequest req) {
        return ResponseEntity.ok(usuarioService.login(req));
    }

    @DeleteMapping("/delete")
    public ResponseEntity<Void> deleteByToken(RefreshTokenResponse refreshTokenResponse) {
        usuarioService.apagarPorToken(refreshTokenResponse.refreshToken());
        return ResponseEntity.noContent().build();
    }

}
