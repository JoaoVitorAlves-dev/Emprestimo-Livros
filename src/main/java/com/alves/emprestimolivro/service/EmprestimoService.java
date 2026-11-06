package com.alves.emprestimolivro.service;

import com.alves.emprestimolivro.domain.Emprestimo;
import com.alves.emprestimolivro.domain.Livro;
import com.alves.emprestimolivro.domain.Usuario;
import com.alves.emprestimolivro.domain.roles.StatusEmprestimo;
import com.alves.emprestimolivro.dto.request.EmprestimoRequest;
import com.alves.emprestimolivro.dto.response.EmprestimoResponse;
import com.alves.emprestimolivro.mapper.EmprestimoMapper;
import com.alves.emprestimolivro.mapper.LivroMapper;
import com.alves.emprestimolivro.repository.EmprestimoRepository;
import com.alves.emprestimolivro.repository.LivroRepository;
import com.alves.emprestimolivro.repository.UsuarioRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class EmprestimoService {

    private final EmprestimoRepository emprestimoRepository;
    private final UsuarioRepository usuarioRepository;
    private final LivroRepository livroRepository;

    public EmprestimoService(EmprestimoRepository emprestimoRepository, UsuarioRepository usuarioRepository, LivroRepository livroRepository) {
        this.emprestimoRepository = emprestimoRepository;
        this.usuarioRepository = usuarioRepository;
        this.livroRepository = livroRepository;
    }

    public Page<EmprestimoResponse> findAll(Pageable pageable) {
        return emprestimoRepository.findAll(pageable).map(EmprestimoMapper::toDTO);
    }

    public EmprestimoResponse create(EmprestimoRequest req, Authentication auth) {
        Usuario usuario = usuarioRepository.findById(req.usuarioId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Não encontrado."));

        if (!usuario.getEmail().equals(auth.getName())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Sem autorização.");
        }

        Livro livro = livroRepository.findById(req.livroId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Não encontrado."));

        Emprestimo entity = EmprestimoMapper.toEntity(req, livro, usuario);
        entity.setStatusEmprestimo(StatusEmprestimo.ATIVO);

        return EmprestimoMapper.toDTO(emprestimoRepository.save(entity));
    }

    public EmprestimoResponse update(Long id, EmprestimoRequest req, Authentication auth) {
        Emprestimo emprestimo = emprestimoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Não encontrado."));

        if (!emprestimo.getUsuario().getEmail().equals(auth.getName())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,  "Sem autorização.");
        }

        Usuario usuario = usuarioRepository.findById(req.usuarioId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Não encontrado."));

        if (!usuario.getEmail().equals(auth.getName())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,  "Sem autorização.");
        }

        Livro livro = livroRepository.findById(req.livroId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Não encontrado."));

        emprestimo.setPrevistaPara(req.previstoPara());
        emprestimo.setStatusEmprestimo(req.statusEmprestimo());
        emprestimo.setEmprestadoEm(req.emprestadoEm());
        emprestimo.setDevolvidoEm(req.devolvidoEm());
        emprestimo.setUsuario(usuario);
        emprestimo.setLivro(livro);

        return EmprestimoMapper.toDTO(emprestimoRepository.save(emprestimo));
    }

    public void delete(Long id, Authentication auth) {
        Emprestimo emprestimo = emprestimoRepository.findByIdAndUsuarioEmail(id, auth.getName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Não encontrado."));
        emprestimoRepository.delete(emprestimo);
    }

}
