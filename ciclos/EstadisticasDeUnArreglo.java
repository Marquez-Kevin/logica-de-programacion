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
public class EstadisticasDeUnArreglo {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        //Numero de notas que el usuario quiere registrar con validacion
        int cantidad = 0;
        do {
            System.out.print("Numero de notas: ");
            cantidad = scanner.nextInt();
        } while (cantidad <= 0);

        double[] notas = new double[cantidad];
        double suma = 0, notaAlta = 0, notaBaja = 5.0;

        //Rellenar la lista
        for (int i = 0; i < cantidad; i++) {
            
            do{
                System.out.print("Nota " + (i + 1) + ": ");
                notas[i] = scanner.nextDouble();
            }while(notas[i] < 0.0 || notas[i] > 5.0);
            
            suma = suma + notas[i];

            //Sacar la nota mas alta
            if (notaAlta < notas[i]) {

                notaAlta = notas[i];
            }

            //Sacar la notas mas baja
            if (notaBaja > notas[i]) {
                notaBaja = notas[i];
            }
        }

        double promedio = suma / cantidad;
        System.out.println("Promedio de notas: " + promedio);
        System.out.println("Nota mas alta: " + notaAlta);
        System.out.println("Nota mas baja: " + notaBaja);

        //Notas mas arriba del promedio
        int notasArribaPromedio = 0;
        for (int i = 0; i < cantidad; i++) {
            if (notas[i] > promedio) {
                notasArribaPromedio++;
            }
        }

        System.out.println("Cantidad de notas mas arriba del promedio: " + notasArribaPromedio);

    }

}
