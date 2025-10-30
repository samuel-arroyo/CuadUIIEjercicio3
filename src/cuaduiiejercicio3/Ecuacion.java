/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cuaduiiejercicio3;

/**
 *
 * @author Samuel A
 */
public class Ecuacion 
{
 
     // Atributos (constantes en este caso)
    private double a = 1;
    private double b = 5;
    private double c = 2;

    // Método que evalúa la ecuación: ax^3 + bx^2 - cx + 3
    public double valorParaX(double x) 
    {
        return (a * Math.pow(x, 3)) + (b * Math.pow(x, 2)) - (c * x) + 3;
    }
}
