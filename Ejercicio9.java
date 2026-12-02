/**
 * @author Kerwin Gabriel Vera Gima
 */
package arreglosymatrices;

import java.util.Locale;
import java.util.Scanner;

public class Ejercicio9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        int[][] matriz = new int[5][5];
        int mayor = 0;
        int menor = 0;

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print("Ingrese el valor [" + i + "][" + j + "]: ");
                matriz[i][j] = scanner.nextInt();

                if (i == 0 && j == 0) {
                    mayor = matriz[i][j];
                    menor = matriz[i][j];
                } else {
                    if (matriz[i][j] > mayor) {
                        mayor = matriz[i][j];
                    }

                    if (matriz[i][j] < menor) {
                        menor = matriz[i][j];
                    }
                }
            }
        }

        System.out.println("\nNumero mayor: " + mayor);
        System.out.println("Numero menor: " + menor);
    }
}