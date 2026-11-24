package br.com.MemoriaInfantil.memoria_api.model;

import jakarta.persistence.*;

@Entity
@Table(name = "animais")
public class Animal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "animal_id")
    private Integer id;

    @Column(name = "animal_nome", nullable = false, length = 100)
    private String nome;

    @Column(name = "animal_img", nullable = false, length = 255)
    private String imagem;

    public Animal() {}
    public Animal(String nome, String imagem) {
        this.nome = nome;
        this.imagem = imagem;
    }
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getImagem() { return imagem; }
    public void setImagem(String imagem) { this.imagem = imagem; }
}
