package br.uniceub.obra.dto;

// DTO para receber dados de um cômodo
public class ComodoDTO {
    private String nome;
    private double largura;
    private double comprimento;
    private double altura;

    public ComodoDTO() {}

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public double getLargura() { return largura; }
    public void setLargura(double largura) { this.largura = largura; }

    public double getComprimento() { return comprimento; }
    public void setComprimento(double comprimento) { this.comprimento = comprimento; }

    public double getAltura() { return altura; }
    public void setAltura(double altura) { this.altura = altura; }
}
