package br.uniceub.obra.service;

import br.uniceub.obra.dto.ArestaDTO;
import br.uniceub.obra.dto.JanelaDTO;
import br.uniceub.obra.dto.PortaDTO;
import br.uniceub.obra.dto.TijoloRequestDTO;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TijoloService {

    /*
     * CÁLCULO DA QUANTIDADE DE TIJOLOS
     * -----------------------------------
     * Passo 1: calcular a ÁREA BRUTA de cada parede
     *   Área Bruta = comprimento x altura
     *
     * Passo 2: calcular a ÁREA DAS ABERTURAS (portas e janelas)
     *   Área Abertura = largura x altura  (de cada porta/janela)
     *
     * Passo 3: calcular a ÁREA LÍQUIDA (onde de fato vai tijolo)
     *   Área Líquida = Área Bruta - soma de todas as aberturas
     *
     * Passo 4: calcular a ÁREA DE CADA TIJOLO (com a junta de argamassa)
     *   Área do Tijolo = (comprimento + junta) x (altura + junta)
     *
     * Passo 5: calcular a QUANTIDADE SEM PERDA
     *   Quantidade = teto( Área Líquida / Área do Tijolo )
     *   (teto = arredondar sempre para cima, ex: 10.1 vira 11)
     *
     * Passo 6: aplicar o PERCENTUAL DE PERDA por quebra
     *   Quantidade Final = teto( Quantidade x (1 + percentualPerda) )
     */
    public int calcular(TijoloRequestDTO request) {

        List<ArestaDTO> arestas       = request.getArestas();
        double comprimentoTijolo      = request.getComprimentoTijolo();
        double alturaTijolo           = request.getAlturaTijolo();
        double espessuraJunta         = request.getEspessuraJunta();
        double percentualPerda        = request.getPercentualPerda();

        // Área de face de cada tijolo (incluindo a junta)
        double areaTijolo = (comprimentoTijolo + espessuraJunta) * (alturaTijolo + espessuraJunta);

        int totalTijolos = 0;

        // Percorre cada parede
        for (ArestaDTO aresta : arestas) {

            // Passo 1: área bruta da parede
            double areaBruta = aresta.getComprimento() * aresta.getAltura();

            // Passo 2: soma a área de todas as portas
            double areaAberturas = 0.0;
            for (PortaDTO porta : aresta.getPortas()) {
                areaAberturas = areaAberturas + (porta.getLargura() * porta.getAltura());
            }

            // Passo 2: soma a área de todas as janelas
            for (JanelaDTO janela : aresta.getJanelas()) {
                areaAberturas = areaAberturas + (janela.getLargura() * janela.getAltura());
            }

            // Passo 3: área líquida (nunca pode ser negativa)
            double areaLiquida = areaBruta - areaAberturas;
            if (areaLiquida < 0) {
                areaLiquida = 0;
            }

            // Passos 4 e 5: quantidade de tijolos sem perda (arredondando para cima)
            int qtdSemPerda = (int) Math.ceil(areaLiquida / areaTijolo);

            // Passo 6: aplica a perda
            int qtdComPerda = (int) Math.ceil(qtdSemPerda * (1.0 + percentualPerda));

            totalTijolos = totalTijolos + qtdComPerda;
        }

        return totalTijolos;
    }
}
