package src.cadastro;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LerTxt {
  public static void exibirFormulario() {
    try (BufferedReader br = new BufferedReader(new FileReader("formulario.txt"))) {
      System.out.println("\n=== FORMULÁRIO DE CADASTRO ===\n");
      br.lines().forEachOrdered(System.out::println);
      System.out.println("\n=============================\n");
    } catch (IOException e) {
      System.err.println("Erro ao ler o arquivo: " + e.getMessage());
    }
  }

}
