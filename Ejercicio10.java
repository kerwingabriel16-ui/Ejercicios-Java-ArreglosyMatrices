/**
 * @author Kerwin Gabriel Vera Gima
 */
package arreglosymatrices;

import java.util.Locale;
import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        int[][] matriz = new int[3][5];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print("Ingrese el valor [" + i + "][" + j + "]: ");
                int numero = scanner.nextInt();

                matriz[i][j] = numero + (i * j);
            }
        }

        System.out.println("\nMatriz modificada:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }
    }
}