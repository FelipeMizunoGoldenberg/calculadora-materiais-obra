package br.uniceub.obra.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;

// Aresta do grafo = parede da casa
// Conecta dois vértices (pilares) e pode ter portas e janelas
@Entity
@Table(name = "arestas")
public class Aresta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String descricao;   // ex: "Parede da sala"
    private double comprimento; // em metros
    private double altura;      // pé-direito, em metros
    private double espessura;   // espessura da parede, em metros

    // Uma aresta pode ter várias portas
    // CascadeType.ALL = quando salvar a aresta, salva as portas também
    @OneToMany(mappedBy = "aresta", cascade = CascadeType.ALL)
    private List<Porta> portas = new ArrayList<>();

    // Uma aresta pode ter várias janelas
    @OneToMany(mappedBy = "aresta", cascade = CascadeType.ALL)
    private List<Janela> janelas = new ArrayList<>();

    // Cada aresta pertence a um grafo
    @ManyToOne
    private Grafo grafo;

    // Construtor vazio obrigatório para o JPA
    public Aresta() {}

    public Aresta(String descricao, double comprimento, double altura, double espessura) {
        this.descricao = descricao;
        this.comprimento = comprimento;
        this.altura = altura;
        this.espessura = espessura;
    }

    // Getters e Setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public double getComprimento() { return comprimento; }
    public void setComprimento(double comprimento) { this.comprimento = comprimento; }

    public double getAltura() { return altura; }
    public void setAltura(double altura) { this.altura = altura; }

    public double getEspessura() { return espessura; }
    public void setEspessura(double espessura) { this.espessura = espessura; }

    public List<Porta> getPortas() { return portas; }
    public void setPortas(List<Porta> portas) { this.portas = portas; }

    public List<Janela> getJanelas() { return janelas; }
    public void setJanelas(List<Janela> janelas) { this.janelas = janelas; }

    public Grafo getGrafo() { return grafo; }
    public void setGrafo(Grafo grafo) { this.grafo = grafo; }
}
