package br.uniceub.obra.dto;

import java.util.ArrayList;
import java.util.List;

// ============================================================
// DTOs são classes simples usadas para receber os dados
// que chegam no corpo (body) das requisições REST.
// Elas não são salvas no banco, só carregam informação.
// ============================================================


// --- DTO de Porta (usado dentro do DTO de Aresta) ---
public class PortaDTO {
    private String descricao;
    private double largura;
    private double altura;

    public PortaDTO() {}

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public double getLargura() { return largura; }
    public void setLargura(double largura) { this.largura = largura; }

    public double getAltura() { return altura; }
    public void setAltura(double altura) { this.altura = altura; }
}
