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
public class BuscarEnArreglo {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int tamano;
        do{
            System.out.print("Cuantos numeros vas a ingresar: ");
            tamano = scanner.nextInt();
        }while(tamano <= 0);
        
        int[] numeros = new int[tamano];

        for (int i = 0; i < tamano; i++) {

            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();

        }
        
        char opcion;
        do{
            System.out.print("Que número deseas buscar?: ");
            int numeroBuscado = scanner.nextInt();

            int contador = 0;
            for (int i = 0; i < tamano; i++) {

                if(numeros[i] == numeroBuscado){
                    contador++;
                    System.out.println("Posicion: " + i);
                }

            }

            if(contador == 0){
                System.out.println("El número " + numeroBuscado + " no esta en el arreglo");
            }
            else{
                System.out.println("El número " + numeroBuscado + " aparece " + contador + " veces");
            }
            
            System.out.print("\nQuieres buscar otro numero? (s/n): ");
            opcion = scanner.next().charAt(0);
            
        }while(Character.toLowerCase(opcion) == 's');
        
        scanner.close();
    }

}
