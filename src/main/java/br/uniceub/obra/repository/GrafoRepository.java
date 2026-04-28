package br.uniceub.obra.repository;

import br.uniceub.obra.model.Grafo;
import br.uniceub.obra.model.Aresta;
import org.springframework.data.jpa.repository.JpaRepository;

// Repositório do Grafo
// JpaRepository já traz os métodos: save(), findById(), findAll(), delete()...
// Não precisa escrever nada aqui, o Spring cria tudo sozinho!
public interface GrafoRepository extends JpaRepository<Grafo, Long> {
}
