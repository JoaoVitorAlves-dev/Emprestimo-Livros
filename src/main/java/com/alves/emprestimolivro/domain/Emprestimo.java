package com.alves.emprestimolivro.domain;

import com.alves.emprestimolivro.domain.roles.StatusEmprestimo;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "tb_emprestimo")
public class Emprestimo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "livro_id")
    private Livro livro;

    @CreationTimestamp
    @Column(name = "emprestado_em", nullable = false)
    private LocalDateTime emprestadoEm;

    @Column(name = "prevista_para", nullable = false)
    private LocalDateTime previstaPara;

    @Column(name = "devolvido_em", nullable = false)
    private LocalDateTime devolvidoEm;

    @Enumerated(EnumType.STRING)
    @Column(name = "status_emprestimo", nullable = false)
    private StatusEmprestimo statusEmprestimo;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Livro getLivro() {
        return livro;
    }

    public void setLivro(Livro livro) {
        this.livro = livro;
    }

    public LocalDateTime getEmprestadoEm() {
        return emprestadoEm;
    }

    public void setEmprestadoEm(LocalDateTime emprestadoEm) {
        this.emprestadoEm = emprestadoEm;
    }

    public LocalDateTime getPrevistaPara() {
        return previstaPara;
    }

    public void setPrevistaPara(LocalDateTime previstaPara) {
        this.previstaPara = previstaPara;
    }

    public LocalDateTime getDevolvidoEm() {
        return devolvidoEm;
    }

    public void setDevolvidoEm(LocalDateTime devolvidoEm) {
        this.devolvidoEm = devolvidoEm;
    }

    public StatusEmprestimo getStatusEmprestimo() {
        return statusEmprestimo;
    }

    public void setStatusEmprestimo(StatusEmprestimo statusEmprestimo) {
        this.statusEmprestimo = statusEmprestimo;
    }
}
