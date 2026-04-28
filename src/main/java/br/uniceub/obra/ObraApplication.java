package br.uniceub.obra;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Essa anotação diz ao Spring que aqui começa a aplicação
@SpringBootApplication
public class ObraApplication {

    public static void main(String[] args) {
        SpringApplication.run(ObraApplication.class, args);
    }
}
