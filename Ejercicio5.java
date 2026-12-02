/**
 * @author Kerwin Gabriel Vera Gima
 */
package arreglosymatrices;

import java.util.Locale;
import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        int[] numeros = new int[12];

        for (int i = 0; i < 12; i++) {
            int numero;

            do {
                System.out.print("Ingrese un numero positivo: ");
                numero = scanner.nextInt();
            } while (numero <= 0);

            numeros[i] = numero + i;
        }

        System.out.println("\nArreglo modificado:");

        for (int i = 0; i < 12; i++) {
            System.out.println("Posicion " + i + ": " + numeros[i]);
        }
    }
}