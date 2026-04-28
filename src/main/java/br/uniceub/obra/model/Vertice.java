package br.uniceub.obra.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

// @Entity diz ao JPA que essa classe vira uma tabela no banco
@Entity
@Table(name = "vertices")
public class Vertice {

    // @Id marca a chave primária; @GeneratedValue gera o número sozinho
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Nome do vértice, ex: "V1", "V2"
    private String nome;

    // Posição na planta (em metros)
    private double x;
    private double y;

    // Cada vértice pertence a um grafo
    @ManyToOne
    private Grafo grafo;

    // Construtor vazio: obrigatório para o JPA funcionar
    public Vertice() {}

    public Vertice(String nome, double x, double y) {
        this.nome = nome;
        this.x = x;
        this.y = y;
    }

    // Getters e Setters (escritos na mão, sem Lombok)

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public double getX() { return x; }
    public void setX(double x) { this.x = x; }

    public double getY() { return y; }
    public void setY(double y) { this.y = y; }

    public Grafo getGrafo() { return grafo; }
    public void setGrafo(Grafo grafo) { this.grafo = grafo; }
}
