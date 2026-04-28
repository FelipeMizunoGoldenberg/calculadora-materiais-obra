package br.uniceub.obra.service;

import br.uniceub.obra.dto.ArestaDTO;
import br.uniceub.obra.dto.VigaRequestDTO;
import org.springframework.stereotype.Service;
import java.util.List;

// @Service diz ao Spring que essa classe contém regras de negócio
@Service
public class VigaBaldrameService {

    /*
     * CÁLCULO DO VOLUME DE CONCRETO — VIGA BALDRAME
     * ------------------------------------------------
     * A viga baldrame segue o traçado de cada parede.
     * Sua seção é um retângulo: Largura x Altura
     * Então o volume de cada viga é:
     *
     *   Volume = Largura x Altura x Comprimento
     *
     * O comprimento vem da aresta (parede).
     * A largura e a altura são informadas pelo usuário.
     *
     * O volume total é a soma do volume de todas as vigas.
     */
    public double calcular(VigaRequestDTO request) {

        List<ArestaDTO> arestas = request.getArestas();
        double alturaViga   = request.getAlturaViga();
        double larguraViga  = request.getLarguraViga();

        double volumeTotal = 0.0;

        // Percorre cada parede e calcula o volume da viga correspondente
        for (ArestaDTO aresta : arestas) {
            double comprimentoParede = aresta.getComprimento();

            // Fórmula: V = L x A x C
            double volume = larguraViga * alturaViga * comprimentoParede;

            volumeTotal = volumeTotal + volume;
        }

        return volumeTotal;
    }
}
