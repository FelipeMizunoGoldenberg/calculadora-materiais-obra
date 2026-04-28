package br.uniceub.obra.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

// Representa uma janela dentro de uma parede (aresta)
@Entity
@Table(name = "janelas")
public class Janela {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String descricao; // ex: "Janela da sala"
    private double largura;   // em metros
    private double altura;    // em metros

    // Cada janela pertence a uma aresta (parede)
    @ManyToOne
    private Aresta aresta;

    // Construtor vazio obrigatório
    public Janela() {}

    public Janela(String descricao, double largura, double altura) {
        this.descricao = descricao;
        this.largura = largura;
        this.altura = altura;
    }

    // Calcula a área da abertura da janela
    public double calcularArea() {
        return largura * altura;
    }

    // Getters e Setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public double getLargura() { return largura; }
    public void setLargura(double largura) { this.largura = largura; }

    public double getAltura() { return altura; }
    public void setAltura(double altura) { this.altura = altura; }

    public Aresta getAresta() { return aresta; }
    public void setAresta(Aresta aresta) { this.aresta = aresta; }
}
