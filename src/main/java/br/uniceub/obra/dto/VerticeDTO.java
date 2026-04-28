package br.uniceub.obra.dto;

// DTO para receber dados de um vértice (pilar)
public class VerticeDTO {
    private String nome;
    private double x;
    private double y;

    public VerticeDTO() {}

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public double getX() { return x; }
    public void setX(double x) { this.x = x; }

    public double getY() { return y; }
    public void setY(double y) { this.y = y; }
}
