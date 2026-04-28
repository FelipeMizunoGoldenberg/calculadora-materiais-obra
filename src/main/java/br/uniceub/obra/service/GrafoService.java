package br.uniceub.obra.service;

import br.uniceub.obra.dto.ArestaDTO;
import br.uniceub.obra.dto.ComodoDTO;
import br.uniceub.obra.dto.GrafoRequestDTO;
import br.uniceub.obra.dto.JanelaDTO;
import br.uniceub.obra.dto.PortaDTO;
import br.uniceub.obra.dto.VerticeDTO;
import br.uniceub.obra.model.Aresta;
import br.uniceub.obra.model.Comodo;
import br.uniceub.obra.model.Grafo;
import br.uniceub.obra.model.Janela;
import br.uniceub.obra.model.Porta;
import br.uniceub.obra.model.Vertice;
import br.uniceub.obra.repository.GrafoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GrafoService {

    // O Spring injeta o repositório automaticamente
    private GrafoRepository grafoRepository;

    // Injeção via construtor (forma mais simples e clara)
    public GrafoService(GrafoRepository grafoRepository) {
        this.grafoRepository = grafoRepository;
    }

    // Salva uma planta baixa completa no banco
    public Grafo salvar(GrafoRequestDTO dto) {

        // 1. Cria o grafo
        Grafo grafo = new Grafo();
        grafo.setNome(dto.getNome());

        // 2. Converte e adiciona os vértices
        for (VerticeDTO vDTO : dto.getVertices()) {
            Vertice v = new Vertice();
            v.setNome(vDTO.getNome());
            v.setX(vDTO.getX());
            v.setY(vDTO.getY());
            v.setGrafo(grafo);
            grafo.getVertices().add(v);
        }

        // 3. Converte e adiciona as arestas (paredes) com suas portas e janelas
        for (ArestaDTO aDTO : dto.getArestas()) {
            Aresta a = new Aresta();
            a.setDescricao(aDTO.getDescricao());
            a.setComprimento(aDTO.getComprimento());
            a.setAltura(aDTO.getAltura());
            a.setEspessura(aDTO.getEspessura());
            a.setGrafo(grafo);

            // Adiciona as portas da parede
            for (PortaDTO pDTO : aDTO.getPortas()) {
                Porta p = new Porta();
                p.setDescricao(pDTO.getDescricao());
                p.setLargura(pDTO.getLargura());
                p.setAltura(pDTO.getAltura());
                p.setAresta(a);
                a.getPortas().add(p);
            }

            // Adiciona as janelas da parede
            for (JanelaDTO jDTO : aDTO.getJanelas()) {
                Janela j = new Janela();
                j.setDescricao(jDTO.getDescricao());
                j.setLargura(jDTO.getLargura());
                j.setAltura(jDTO.getAltura());
                j.setAresta(a);
                a.getJanelas().add(j);
            }

            grafo.getArestas().add(a);
        }

        // 4. Converte e adiciona os cômodos
        for (ComodoDTO cDTO : dto.getComodos()) {
            Comodo c = new Comodo();
            c.setNome(cDTO.getNome());
            c.setLargura(cDTO.getLargura());
            c.setComprimento(cDTO.getComprimento());
            c.setAltura(cDTO.getAltura());
            c.setGrafo(grafo);
            grafo.getComodos().add(c);
        }

        // 5. Salva tudo no banco (o cascade cuida dos filhos automaticamente)
        return grafoRepository.save(grafo);
    }

    // Retorna todos os grafos salvos
    public List<Grafo> listarTodos() {
        return grafoRepository.findAll();
    }
}
