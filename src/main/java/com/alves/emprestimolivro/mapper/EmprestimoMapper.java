package com.alves.emprestimolivro.mapper;

import com.alves.emprestimolivro.domain.Emprestimo;
import com.alves.emprestimolivro.domain.Livro;
import com.alves.emprestimolivro.domain.Usuario;
import com.alves.emprestimolivro.dto.request.EmprestimoRequest;
import com.alves.emprestimolivro.dto.response.EmprestimoResponse;
import lombok.experimental.UtilityClass;

@UtilityClass
public class EmprestimoMapper {

    public Emprestimo toEntity(EmprestimoRequest req, Livro livro, Usuario usuario) {
        Emprestimo emprestimo = new Emprestimo();
        emprestimo.setDevolvidoEm(req.devolvidoEm());
        emprestimo.setEmprestadoEm(req.emprestadoEm());
        emprestimo.setPrevistaPara(req.previstoPara());
        emprestimo.setStatusEmprestimo(req.statusEmprestimo());
        emprestimo.setLivro(livro);
        emprestimo.setUsuario(usuario);
        return emprestimo;
    }

    public EmprestimoResponse toDTO(Emprestimo emprestimo) {
        return new EmprestimoResponse(
                emprestimo.getId(), emprestimo.getUsuario().getNome(), emprestimo.getLivro().getTitulo(),
                emprestimo.getEmprestadoEm(), emprestimo.getPrevistaPara(), emprestimo.getDevolvidoEm(), emprestimo.getStatusEmprestimo()
        );
    }

}
