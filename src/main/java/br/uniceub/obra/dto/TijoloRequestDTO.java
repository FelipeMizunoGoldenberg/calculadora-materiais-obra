package br.uniceub.obra.dto;

import java.util.ArrayList;
import java.util.List;

// DTO que o usuário envia para calcular a quantidade de tijolos
// Conforme Etapa 3: recebe Lista de Arestas + dimensões do tijolo
public class TijoloRequestDTO {

    // Lista das paredes da planta
    private List<ArestaDTO> arestas = new ArrayList<>();

    // Dimensões do tijolo (informadas pelo usuário)
    private double comprimentoTijolo; // comprimento do tijolo, ex: 0.19m
    private double alturaTijolo;      // altura do tijolo, ex: 0.09m
    private double larguraTijolo;     // largura do tijolo, ex: 0.09m

    // Espessura da junta de argamassa entre os tijolos, ex: 0.01m
    private double espessuraJunta = 0.01;

    // Percentual de perda por quebra: 0.10 = 10%
    private double percentualPerda = 0.10;

    public TijoloRequestDTO() {}

    public List<ArestaDTO> getArestas() { return arestas; }
    public void setArestas(List<ArestaDTO> arestas) { this.arestas = arestas; }

    public double getComprimentoTijolo() { return comprimentoTijolo; }
    public void setComprimentoTijolo(double comprimentoTijolo) { this.comprimentoTijolo = comprimentoTijolo; }

    public double getAlturaTijolo() { return alturaTijolo; }
    public void setAlturaTijolo(double alturaTijolo) { this.alturaTijolo = alturaTijolo; }

    public double getLarguraTijolo() { return larguraTijolo; }
    public void setLarguraTijolo(double larguraTijolo) { this.larguraTijolo = larguraTijolo; }

    public double getEspessuraJunta() { return espessuraJunta; }
    public void setEspessuraJunta(double espessuraJunta) { this.espessuraJunta = espessuraJunta; }

    public double getPercentualPerda() { return percentualPerda; }
    public void setPercentualPerda(double percentualPerda) { this.percentualPerda = percentualPerda; }
}
