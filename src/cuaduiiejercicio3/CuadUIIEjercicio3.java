/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cuaduiiejercicio3;

import java.util.Scanner;

/**
 *
 * @author Samuel A
 */
public class CuadUIIEjercicio3 
{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args)
    {
        Scanner entrada = new Scanner(System.in);
        Ecuacion ecuacion = new Ecuacion();

        System.out.print("Ingrese el valor de x: ");
        double x = entrada.nextDouble();

        double resultado = ecuacion.valorParaX(x);

        System.out.println("El resultado de la ecuacion para x = " + x + " es: " + resultado);
    }
    
}
