package logica_de_programacion;

/**
 *
 * @author marqu
 */

import java.util.Scanner;

public class EstadisticasDeUnArreglo {


    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        //Numero de notas que el usuario quiere registrar con validacion
        int cantidad;
        do {
            System.out.print("Numero de notas: ");
            cantidad = scanner.nextInt();
        } while (cantidad <= 0);

        double[] notas = new double[cantidad];
        double suma = 0, notaAlta = 0, notaBaja = 0;

        //Rellenar la lista
        for (int i = 0; i < cantidad; i++) {
            
            do{
                System.out.print("Nota " + (i + 1) + ": ");
                notas[i] = scanner.nextDouble();
            }while(notas[i] < 0.0 || notas[i] > 5.0);
            
            suma = suma + notas[i];
            
            //valor inicial de las variables notaBaja y notaAlta
            if (i ==0) {
                notaBaja = notas[i];
                notaAlta = notas[i];
            }
            
            //Sacar la nota mas alta
            if (notaAlta < notas[i]) {

                notaAlta = notas[i];
            }

            //Sacar la nota mas baja
            if(notas[i] < notaBaja){
                notaBaja = notas[i];
            }
            
        }

        double promedio = suma / cantidad;
        System.out.printf("Promedio de notas: %.2f%n", promedio);
        System.out.printf("Nota más alta: %.2f%n", notaAlta);
        System.out.printf("Nota más baja: %.2f%n", notaBaja);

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
