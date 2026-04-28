package br.uniceub.obra.controller;

import br.uniceub.obra.dto.GrafoRequestDTO;
import br.uniceub.obra.dto.TijoloRequestDTO;
import br.uniceub.obra.dto.VigaRequestDTO;
import br.uniceub.obra.model.Grafo;
import br.uniceub.obra.service.GrafoService;
import br.uniceub.obra.service.TijoloService;
import br.uniceub.obra.service.VigaBaldrameService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

// @RestController = essa classe recebe e responde requisições HTTP
// @RequestMapping = todas as rotas aqui começam com /api
@RestController
@RequestMapping("/api")
public class ObraController {

    // Os serviços são injetados pelo Spring via construtor
    private GrafoService grafoService;
    private VigaBaldrameService vigaService;
    private TijoloService tijoloService;

    public ObraController(GrafoService grafoService,
                          VigaBaldrameService vigaService,
                          TijoloService tijoloService) {
        this.grafoService  = grafoService;
        this.vigaService   = vigaService;
        this.tijoloService = tijoloService;
    }

    // -------------------------------------------------------
    // ETAPA 1 — Salvar a Planta Baixa (Grafo)
    // -------------------------------------------------------

    // POST /api/grafo
    // O usuário envia a planta completa e ela é salva no banco
    @PostMapping("/grafo")
    public ResponseEntity<Grafo> salvarGrafo(@RequestBody GrafoRequestDTO dto) {
        Grafo salvo = grafoService.salvar(dto);
        return ResponseEntity.ok(salvo);
    }

    // GET /api/grafo
    // Retorna todas as plantas salvas no banco
    @GetMapping("/grafo")
    public ResponseEntity<List<Grafo>> listarGrafos() {
        List<Grafo> grafos = grafoService.listarTodos();
        return ResponseEntity.ok(grafos);
    }

    // -------------------------------------------------------
    // ETAPA 2 — Calcular Volume de Concreto (Viga Baldrame)
    // -------------------------------------------------------

    /*
     * POST /api/calculos/viga-baldrame
     *
     * Exemplo de body que o usuário deve enviar:
     * {
     *   "arestas": [
     *     { "descricao": "Parede Norte", "comprimento": 8.0, "altura": 2.8, "espessura": 0.14, "portas": [], "janelas": [] },
     *     { "descricao": "Parede Sul",   "comprimento": 8.0, "altura": 2.8, "espessura": 0.14, "portas": [], "janelas": [] }
     *   ],
     *   "alturaViga": 0.30,
     *   "larguraViga": 0.15
     * }
     *
     * Resposta: { "volumeTotalM3": 0.72 }
     */
    @PostMapping("/calculos/viga-baldrame")
    public ResponseEntity<Map<String, Double>> calcularViga(@RequestBody VigaRequestDTO request) {
        double volume = vigaService.calcular(request);

        // Monta a resposta num Map simples: { "volumeTotalM3": 0.72 }
        Map<String, Double> resposta = new HashMap<>();
        resposta.put("volumeTotalM3", volume);

        return ResponseEntity.ok(resposta);
    }

    // -------------------------------------------------------
    // ETAPA 3 — Calcular Quantidade de Tijolos
    // -------------------------------------------------------

    /*
     * POST /api/calculos/tijolos
     *
     * Exemplo de body que o usuário deve enviar:
     * {
     *   "arestas": [
     *     {
     *       "descricao": "Parede Sala",
     *       "comprimento": 6.0,
     *       "altura": 2.8,
     *       "espessura": 0.14,
     *       "portas": [
     *         { "descricao": "Porta Principal", "largura": 0.90, "altura": 2.10 }
     *       ],
     *       "janelas": [
     *         { "descricao": "Janela Sala", "largura": 1.50, "altura": 1.20 }
     *       ]
     *     }
     *   ],
     *   "comprimentoTijolo": 0.19,
     *   "alturaTijolo": 0.09,
     *   "larguraTijolo": 0.09,
     *   "espessuraJunta": 0.01,
     *   "percentualPerda": 0.10
     * }
     *
     * Resposta: { "quantidadeTijolos": 580 }
     */
    @PostMapping("/calculos/tijolos")
    public ResponseEntity<Map<String, Integer>> calcularTijolos(@RequestBody TijoloRequestDTO request) {
        int quantidade = tijoloService.calcular(request);

        // Monta a resposta: { "quantidadeTijolos": 580 }
        Map<String, Integer> resposta = new HashMap<>();
        resposta.put("quantidadeTijolos", quantidade);

        return ResponseEntity.ok(resposta);
    }
}
