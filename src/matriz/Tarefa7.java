package matriz;

import java.util.Scanner;

public class Tarefa7 {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    int[][] matriz = new int[3][3];

        for (int i = 0; i < matriz.length; i++) {
          for (int j = 0; j < matriz.length; j++) {
            System.out.println("Digite o valor para a posição: [" + i + "] [" + j + "]");
            matriz[i][j] = scanner.nextInt();
          }
        }

    ExibirMatriz(matriz);
  }

  public static void ExibirMatriz(int[][] matriz) {
    for (int[] ints : matriz) {
      for (int j = 0; j < matriz.length; j++) {
        System.out.print(ints[j] + " ");
      }
      System.out.println();
    }
  }
}
