package br.com.MemoriaInfantil.memoria_api.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "ranking",
       uniqueConstraints = @UniqueConstraint(name = "uk_usuario_dificuldade",
               columnNames = {"usuario_id", "dificuldade"}))
public class Ranking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ranking_id")
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "usuario_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_ranking_usuario"))
    private Usuario usuario;

    @Column(name = "dificuldade", nullable = false, length = 10)
    private String dificuldade;

    @Column(name = "melhor_tempo", nullable = false)
    private Integer melhorTempo;

    @Column(name = "menor_tentativas", nullable = false)
    private Integer menorTentativas;

    @Column(name = "atualizado_em", nullable = false)
    private LocalDateTime atualizadoEm;

    public Ranking() {}
    @PrePersist
    @PreUpdate
    public void atualizarData() { this.atualizadoEm = LocalDateTime.now(); }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
    public String getDificuldade() { return dificuldade; }
    public void setDificuldade(String dificuldade) { this.dificuldade = dificuldade; }
    public Integer getMelhorTempo() { return melhorTempo; }
    public void setMelhorTempo(Integer melhorTempo) { this.melhorTempo = melhorTempo; }
    public Integer getMenorTentativas() { return menorTentativas; }
    public void setMenorTentativas(Integer menorTentativas) { this.menorTentativas = menorTentativas; }
    public LocalDateTime getAtualizadoEm() { return atualizadoEm; }
}
