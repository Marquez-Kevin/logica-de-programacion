/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica.de.programacion;
import java.util.Scanner;


public class ParOImpar {
    
    
    public static void main(String[] args) {
        
        int numero;
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingresa un numero: ");
        numero = scanner.nextInt();
        
        if(numero >= 0){
            if(numero  % 2 == 0){
                System.out.println("El numero " + numero +  " es par");  
            }

            else{
                System.out.println("El numero " + numero + " es impar");
            }
        }
        else{
            System.out.println("Por favor ingresa un numero positivo");
        }
        
        scanner.close();
    }    
}
