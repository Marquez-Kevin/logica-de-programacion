/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica_de_programacion;

import java.util.Scanner;

/**
 *
 * @author marqu
 */
public class TablaMultiplicar {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa número: ");
        int numero = scanner.nextInt();

        System.out.print("Ingresa el rango final de la tabla: ");
        int rango = scanner.nextInt();

        if (rango > 0) {
            for (int i = 1; i <= rango; i++) {

                System.out.println(numero + " * " + i + " = " + (numero * i));

            }
        } else {
            System.out.println("El rango debe ser mayor a 0");
        }
        scanner.close();

    }

}
