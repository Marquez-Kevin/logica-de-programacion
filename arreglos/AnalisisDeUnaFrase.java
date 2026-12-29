/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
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
        

        for (int i = 0; i < longitudFrase; i++) {
            for (int j = 0; j < vocales.length; j++) {

                if (vocales[j] == frase.toLowerCase().charAt(i)) {
                    numeroDeVocales++;
                }
            }
            
        }
        
        //contar las palabras
        int palabras = 0;
        for (int i = 0; i <= longitudFrase; i++) {
            
            while(frase.charAt(i) != ' '){
                
                i++;
                
            }
            
            palabras++;
        }
        
        
        
        //Invertir frase
        char [] fraseInvertida = new char[longitudFrase];
        int j = 0;
        
        for (int i = longitudFrase - 1; i >= 0; i--) {
            
            fraseInvertida[j] = frase.charAt(i);
            j++; 
        }
        
        System.out.println("Caracteres: " + longitudFrase);
        System.out.println("Número de vocales: " + numeroDeVocales);
        System.out.println("Palabras: " + palabras);
        System.out.print("Frase invertida: ");
        System.out.println(fraseInvertida);
        

    }

}
