/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica_de_programacion;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author marqu
 */
public class AdivinarNumero {

    public static void main(String[] args) {

        Random random = new Random();
        int numeroRandom = random.nextInt(100) + 1;

        Scanner scanner = new Scanner(System.in);

        int intentos = 0;
        int numeroUsuario;

        do {
            do {
                System.out.print("Adivina el número (1 al 100): ");
                numeroUsuario = scanner.nextInt();

            } while (numeroUsuario < 1 || numeroUsuario > 100);

            if (numeroUsuario > numeroRandom) {
                System.out.println("El número secreto es menor");
            } else if (numeroUsuario < numeroRandom) {
                System.out.println("El número secreto es mayor");
            }

            intentos++;
        } while (numeroUsuario != numeroRandom);

        System.out.println("¡Correcto! Lo lograste en " + intentos + " intentos");

        scanner.close();

    }

}
