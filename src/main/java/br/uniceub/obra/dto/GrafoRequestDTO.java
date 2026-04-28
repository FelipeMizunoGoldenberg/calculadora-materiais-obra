package br.uniceub.obra.dto;

import java.util.ArrayList;
import java.util.List;

// DTO usado para salvar uma planta baixa completa no banco
public class GrafoRequestDTO {

    private String nome;

    private List<VerticeDTO> vertices = new ArrayList<>();
    private List<ArestaDTO> arestas = new ArrayList<>();
    private List<ComodoDTO> comodos = new ArrayList<>();

    public GrafoRequestDTO() {}

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public List<VerticeDTO> getVertices() { return vertices; }
    public void setVertices(List<VerticeDTO> vertices) { this.vertices = vertices; }

    public List<ArestaDTO> getArestas() { return arestas; }
    public void setArestas(List<ArestaDTO> arestas) { this.arestas = arestas; }

    public List<ComodoDTO> getComodos() { return comodos; }
    public void setComodos(List<ComodoDTO> comodos) { this.comodos = comodos; }
}
