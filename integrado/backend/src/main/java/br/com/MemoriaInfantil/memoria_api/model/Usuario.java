package br.com.MemoriaInfantil.memoria_api.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "usuarios")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "usuario_id")
    private Integer id;

    @Column(name = "usuario_nome", nullable = false, length = 50)
    private String nome;

    @Column(name = "usuario_email", nullable = false, unique = true, length = 100)
    private String email;

    @Column(name = "usuario_senha", nullable = false, length = 255)
    private String senha;

    @Column(name = "usuario_criado_em", insertable = false, updatable = false)
    private LocalDateTime criadoEm;

    public Usuario() {}
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }
    public LocalDateTime getCriadoEm() { return criadoEm; }
}
