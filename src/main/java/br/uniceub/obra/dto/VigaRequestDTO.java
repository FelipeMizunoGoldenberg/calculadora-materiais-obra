package br.uniceub.obra.dto;

import java.util.ArrayList;
import java.util.List;

// DTO que o usuário envia para calcular o volume de concreto
// Conforme Etapa 2: recebe Lista de Arestas + Altura e Largura da viga
public class VigaRequestDTO {

    // Lista das paredes da planta
    private List<ArestaDTO> arestas = new ArrayList<>();

    // Altura da seção da viga baldrame (informada pelo usuário)
    private double alturaViga;

    // Largura da seção da viga baldrame (informada pelo usuário)
    private double larguraViga;

    public VigaRequestDTO() {}

    public List<ArestaDTO> getArestas() { return arestas; }
    public void setArestas(List<ArestaDTO> arestas) { this.arestas = arestas; }

    public double getAlturaViga() { return alturaViga; }
    public void setAlturaViga(double alturaViga) { this.alturaViga = alturaViga; }

    public double getLarguraViga() { return larguraViga; }
    public void setLarguraViga(double larguraViga) { this.larguraViga = larguraViga; }
}
