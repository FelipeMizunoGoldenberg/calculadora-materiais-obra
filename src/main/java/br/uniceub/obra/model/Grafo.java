package br.uniceub.obra.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;

// Grafo G = (V, A)
// V = lista de Vertices (pilares)
// A = lista de Arestas (paredes)
// Representa a planta baixa da casa
@Entity
@Table(name = "grafos")
public class Grafo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome; // ex: "Planta da Casa"

    // Lista de vértices (pilares) do grafo
    @OneToMany(mappedBy = "grafo", cascade = CascadeType.ALL)
    private List<Vertice> vertices = new ArrayList<>();

    // Lista de arestas (paredes) do grafo
    @OneToMany(mappedBy = "grafo", cascade = CascadeType.ALL)
    private List<Aresta> arestas = new ArrayList<>();

    // Lista de cômodos da casa
    @OneToMany(mappedBy = "grafo", cascade = CascadeType.ALL)
    private List<Comodo> comodos = new ArrayList<>();

    // Construtor vazio obrigatório
    public Grafo() {}

    public Grafo(String nome) {
        this.nome = nome;
    }

    // Getters e Setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public List<Vertice> getVertices() { return vertices; }
    public void setVertices(List<Vertice> vertices) { this.vertices = vertices; }

    public List<Aresta> getArestas() { return arestas; }
    public void setArestas(List<Aresta> arestas) { this.arestas = arestas; }

    public List<Comodo> getComodos() { return comodos; }
    public void setComodos(List<Comodo> comodos) { this.comodos = comodos; }
}
