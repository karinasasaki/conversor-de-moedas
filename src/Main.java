import util.ConversorDeMoedas;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

  public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);
    ConversorDeMoedas conversor = new ConversorDeMoedas();

    while (true) {

      System.out.println("\n******************************************\n");
      System.out.println("Bem-vindo(a) ao Conversor de Moedas!\n");
      System.out.println("1) (USD) Dólar -> Real Brasileiro (BRL)");
      System.out.println("2) (BRL) Real Brasileiro -> Dólar (USD)");
      System.out.println("3) (USD) Dólar -> Peso Argentino (ARS)");
      System.out.println("4) (ARS) Peso Argentino -> Dólar (USD)");
      System.out.println("5) (USD) Dólar -> Peso Colombiano (COP)");
      System.out.println("6) (COP) Peso Colombiano -> Dólar (USD)");
      System.out.println("\n7) Sair");
      System.out.println("\n******************************************\n");
      System.out.print("Selecione uma opção: ");

      try {
        int opcao = scanner.nextInt();
        if (opcao == 7) {
          System.out.println("\nAplicação encerrada!");
          break;
        }

        String moedaBase, moedaConvertida;
        switch (opcao) {
          case 1: moedaBase = "USD"; moedaConvertida = "BRL"; break;
          case 2: moedaBase = "BRL"; moedaConvertida = "USD"; break;
          case 3: moedaBase = "USD"; moedaConvertida = "ARS"; break;
          case 4: moedaBase = "ARS"; moedaConvertida = "USD"; break;
          case 5: moedaBase = "USD"; moedaConvertida = "COP"; break;
          case 6: moedaBase = "COP"; moedaConvertida = "USD"; break;
          default:
            System.out.println("\nOpção inválida! Tente novamente.");
            continue;
        }

        System.out.print("\nDigite o valor a ser convertido: ");
        double valorBase = scanner.nextDouble();

        double valorConvertido = conversor.convert(moedaBase, moedaConvertida, valorBase);
        System.out.printf("\nO valor de %.2f %s corresponde ao valor de %.2f %s\n", valorBase, moedaBase, valorConvertido, moedaConvertida);
      } catch (InputMismatchException e) {
        System.out.println("\nEntrada inválida! Digite apenas números.");
        scanner.next();
      } catch (Exception e) {
        if (e.getMessage().contains("403")) {
          System.err.println("\nVariável de ambiente API_KEY não encontrada!");
          break;
        }

        System.err.println("\nOcorreu um erro inesperado: " + e);
      }

    }

    scanner.close();
  }

}
