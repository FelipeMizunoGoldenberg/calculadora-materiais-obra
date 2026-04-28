package br.uniceub.obra.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

// Representa um cômodo da casa (Sala, Quarto, Cozinha, etc.)
@Entity
@Table(name = "comodos")
public class Comodo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;        // ex: "Sala de Estar"
    private double largura;     // em metros
    private double comprimento; // em metros
    private double altura;      // pé-direito, em metros

    // Cada cômodo pertence a um grafo
    @ManyToOne
    private Grafo grafo;

    // Construtor vazio obrigatório
    public Comodo() {}

    public Comodo(String nome, double largura, double comprimento, double altura) {
        this.nome = nome;
        this.largura = largura;
        this.comprimento = comprimento;
        this.altura = altura;
    }

    // Getters e Setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public double getLargura() { return largura; }
    public void setLargura(double largura) { this.largura = largura; }

    public double getComprimento() { return comprimento; }
    public void setComprimento(double comprimento) { this.comprimento = comprimento; }

    public double getAltura() { return altura; }
    public void setAltura(double altura) { this.altura = altura; }

    public Grafo getGrafo() { return grafo; }
    public void setGrafo(Grafo grafo) { this.grafo = grafo; }
}
