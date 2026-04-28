package br.uniceub.obra.dto;

// DTO para receber os dados de uma janela via REST
public class JanelaDTO {
    private String descricao;
    private double largura;
    private double altura;

    public JanelaDTO() {}

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public double getLargura() { return largura; }
    public void setLargura(double largura) { this.largura = largura; }

    public double getAltura() { return altura; }
    public void setAltura(double altura) { this.altura = altura; }
}
