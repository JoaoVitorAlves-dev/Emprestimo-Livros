package com.alves.emprestimolivro.service;

import com.alves.emprestimolivro.domain.RefreshToken;
import com.alves.emprestimolivro.domain.Usuario;
import com.alves.emprestimolivro.domain.roles.Role;
import com.alves.emprestimolivro.dto.request.LoginRequest;
import com.alves.emprestimolivro.dto.request.RefreshTokenRequest;
import com.alves.emprestimolivro.dto.request.RegisterRequest;
import com.alves.emprestimolivro.dto.response.RefreshTokenResponse;
import com.alves.emprestimolivro.dto.response.UsuarioResponse;
import com.alves.emprestimolivro.repository.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final TokenService tokenService;
    private final RefreshTokenService refreshTokenService;
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, TokenService tokenService, RefreshTokenService refreshTokenService, AuthenticationManager authenticationManager, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.tokenService = tokenService;
        this.refreshTokenService = refreshTokenService;
        this.authenticationManager = authenticationManager;
        this.passwordEncoder = passwordEncoder;
    }

    public RefreshTokenResponse refresh(RefreshTokenRequest req) {
        RefreshToken refreshToken = refreshTokenService.validarERotacionar(req.refreshToken());

        String s = tokenService.gerarToken(refreshToken.getUsuario().getEmail());

        return new RefreshTokenResponse(s, refreshToken.getToken());
    }

    public UsuarioResponse register(RegisterRequest req) {
        if (usuarioRepository.existsByEmail(req.email())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "email já cadastrado.");
        }

        Usuario usuario = new Usuario();
        usuario.setRole(Role.USER);
        usuario.setEmail(req.email());
        usuario.setNome(req.nome());
        usuario.setPassword(passwordEncoder.encode(req.password()));
        usuarioRepository.save(usuario);

        return new UsuarioResponse(usuario.getId(), usuario.getNome(), usuario.getEmail());
    }

    public RefreshTokenResponse login(LoginRequest req) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(req.email(), req.password()));

        Usuario usuario = usuarioRepository.findByEmail(req.email()).orElseThrow();

        String access = tokenService.gerarToken(usuario.getEmail());
        String token = refreshTokenService.criar(usuario).getToken();

        return new RefreshTokenResponse(access, token);
    }

    public void apagarPorToken(RefreshTokenRequest req) {
        refreshTokenService.apagarPorToken(req.refreshToken());
    }

}
