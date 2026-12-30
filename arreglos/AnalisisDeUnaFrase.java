package logica.de.programacion;

import java.util.Scanner;

/**
 *
 * @author devmarquez
 */
public class AnalisisDeUnaFrase {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Escriba una frase: ");
        String frase = scanner.nextLine();

        //Longitud de la frase
        int longitudFrase = frase.length();

        //array que contiene las vocales
        char[] vocales = {'a', 'e', 'i', 'o', 'u'};
        int numeroDeVocales = 0;
        String frasePegada = "", minuscula = frase.toLowerCase();

        for (int i = 0; i < longitudFrase; i++) {
            for (int j = 0; j < vocales.length; j++) {

                if (vocales[j] == minuscula.toLowerCase().charAt(i)) {
                    numeroDeVocales++;
                }
            }

            //Eliminar los espacios de la frase
            if (frase.charAt(i) != ' ') {
                frasePegada = frasePegada + minuscula.toLowerCase().charAt(i);
            }

        }

        //contar palabras
        int contarPalabras = 0;
        for (int i = 0; i < longitudFrase; i++) {

            if (frase.charAt(i) != ' ' && (i == 0 || frase.charAt(i - 1) == ' ')) {
                contarPalabras++;
            }
        }

        //Invertir frase
        char[] fraseInvertida = new char[longitudFrase];
        int indice = 0;

        for (int i = longitudFrase - 1; i >= 0; i--) {

            fraseInvertida[indice] = frase.charAt(i);
            indice++;

        }

        //palindromo
        int n = frasePegada.length();
        boolean palindromo = true;

        for (int i = 0; i < n / 2; i++) {

            if (frasePegada.charAt(i) != frasePegada.charAt(n - 1 - i)) {
                palindromo = false;
            }
        }

        System.out.println("Caracteres: " + longitudFrase);
        System.out.println("Número de vocales: " + numeroDeVocales);
        System.out.println("Palabras: " + contarPalabras);
        System.out.print("Frase invertida: ");
        System.out.println(fraseInvertida);
        System.out.println(palindromo ? "La frase es palíndromo" : "La frase no es palíndromo");

        scanner.close();

    }

}
