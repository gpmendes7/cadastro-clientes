package io.github.cursodsouza.clientes.utilitario;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class GerenciadorArquivos {

    public static final String pastaFotos = "C:\\ws-java\\cadastro-clientes\\arquivos\\";

    public static void persitirArquivo(String nome, byte[] bytes) {
        try {
            Path path = Paths.get(pastaFotos + nome);
            Files.write(path, bytes);
        } catch (IOException e) {
            System.out.println("Ocorreu um erro: " + e.getMessage());
        }
    }

}
