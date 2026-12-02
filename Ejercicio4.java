/**
 * @author Kerwin Gabriel Vera Gima
 */
package arreglosymatrices;

import java.util.Locale;
import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        int[] numeros = new int[20];
        int cantidadPares = 0;
        int cantidadImpares = 0;
        int sumaPares = 0;
        int sumaImpares = 0;

        for (int i = 0; i < 20; i++) {
            System.out.print("Ingrese el numero " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }

        for (int i = 0; i < 20; i++) {
            if (numeros[i] % 2 == 0) {
                cantidadPares++;
                sumaPares += numeros[i];
            } else {
                cantidadImpares++;
                sumaImpares += numeros[i];
            }
        }

        System.out.println("\nCantidad de pares: " + cantidadPares);
        System.out.println("Cantidad de impares: " + cantidadImpares);
        System.out.println("Suma de pares: " + sumaPares);
        System.out.println("Suma de impares: " + sumaImpares);
    }
}
