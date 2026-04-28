package br.uniceub.obra.dto;

import java.util.ArrayList;
import java.util.List;

// DTO para receber os dados de uma aresta (parede) via REST
// É o DTO principal, pois os dois cálculos recebem uma lista de arestas
public class ArestaDTO {
    private String descricao;
    private double comprimento; // comprimento da parede
    private double altura;      // altura da parede (pé-direito)
    private double espessura;   // espessura da parede

    // Lista de portas nessa parede (pode ser vazia)
    private List<PortaDTO> portas = new ArrayList<>();

    // Lista de janelas nessa parede (pode ser vazia)
    private List<JanelaDTO> janelas = new ArrayList<>();

    public ArestaDTO() {}

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public double getComprimento() { return comprimento; }
    public void setComprimento(double comprimento) { this.comprimento = comprimento; }

    public double getAltura() { return altura; }
    public void setAltura(double altura) { this.altura = altura; }

    public double getEspessura() { return espessura; }
    public void setEspessura(double espessura) { this.espessura = espessura; }

    public List<PortaDTO> getPortas() { return portas; }
    public void setPortas(List<PortaDTO> portas) { this.portas = portas; }

    public List<JanelaDTO> getJanelas() { return janelas; }
    public void setJanelas(List<JanelaDTO> janelas) { this.janelas = janelas; }
}
