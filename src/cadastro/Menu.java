package src.cadastro;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Menu {

  public static void exibirMenu() {
    Scanner scanner = new Scanner(System.in);

    while (true) {

      System.out.println("=== MENU PRINCIPAL ===");
      System.out.println("1 - Cadastrar um novo pet");
      System.out.println("2 - Alterar os dados do pet cadastrado");
      System.out.println("3 - Deletar um pet cadastrado");
      System.out.println("4 - Listar todos os pets cadastrados");
      System.out.println("5 - Listar pets por critério (idade, nome, raça)");
      System.out.println("6 - Sair");
      System.out.print("Escolha uma opção: ");

      try {
        int opcao = scanner.nextInt();
        scanner.nextLine(); // Limpar o buffer

        switch (opcao) {
          case 1:
            cadastrarNovoPet();
            break;
          case 2:
            alterarPet();
            break;
          case 3:
            deletarPet();
            break;
          case 4:
            listarTodosPets();
            break;
          case 5:
            listarPorCriterio();
            break;
          case 6:
            System.out.println("Saindo do sistema...");
            return;
          default:
            if (opcao <= 0) {
              System.out.println("O usuário não poderá usar 0 ou números negativos!");
            } else {
              System.out.println("Opção inválida! Tente novamente.");
            }
        }
      } catch (InputMismatchException e) {
        System.out.println("Erro: Você deve digitar apenas números!");
        scanner.nextLine();
      }
    }
  }

  private static void listarTodosPets() {
  }

  private static void listarPorCriterio() {
  }

  private static void deletarPet() {
  }

  private static void alterarPet() {
  }

  private static void cadastrarNovoPet() {
  }
}
