package logica.de.programacion;

import java.util.Scanner;

/**
 *
 * @author devmarquez
 */
public class BuscarEnArreglo {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int tamano;
        do {
            System.out.print("Cuántos números vas a ingresar: ");
            tamano = scanner.nextInt();
        } while (tamano <= 0);

        int[] numeros = new int[tamano];

        for (int i = 0; i < tamano; i++) {

            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();

        }

        char opcion;
        do {
            System.out.print("Qué número deseas buscar?: ");
            int numeroBuscado = scanner.nextInt();

            int contador = 0;

            for (int i = 0; i < tamano; i++) {

                if (numeros[i] == numeroBuscado) {
                    contador++;
                }
            }

            int[] posiciones = new int[contador];
            int j = 0;
            for (int i = 0; i < tamano; i++) {

                if (numeros[i] == numeroBuscado) {
                    posiciones[j] = i;
                    j++;
                }
            }

            if (contador == 0) {
                System.out.println("\nEl número " + numeroBuscado + " no esta en el arreglo");
            } else if (contador != 1) {
                System.out.println("");
                System.out.println("El número " + numeroBuscado + " aparece " + contador + " veces");
                System.out.print("Posiciones: ");
                for (int i = 0; i < contador; i++) {

                    System.out.print(posiciones[i] + " ");
                }

            } else {
                System.out.println("El número " + numeroBuscado + " aparece " + contador + " vez");
                System.out.print("Posición: ");
                for (int i = 0; i < contador; i++) {

                    System.out.print(posiciones[i] + " ");
                }
            }
            System.out.println("\n");
            System.out.print("Quieres buscar otro número? (s/n): ");
            opcion = scanner.next().charAt(0);

        } while (Character.toLowerCase(opcion) == 's');

        scanner.close();
    }

}
