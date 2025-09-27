/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio2;
import java.util.Scanner;

/**
 *
 * @author oeara
 */
public class Nota {
    private final double[] notas;
    private int contador;

    public Nota (int cantidad) {
        notas = new double[cantidad];
        contador = 0;
    }
    
     public void ingresarNotas() {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < notas.length; i++) {
            System.out.print("Ingrese la nota " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
        }
    }

    public int contarAprobadas() {
        contador = 0;
        for (double nota : notas) {
            if (nota >= 3.0) {
                contador++;
            }
        }
        return contador;
    }

    public void mostrarResultado() {
        System.out.println("Cantidad de notas mayores o iguales a 3.0: " + contarAprobadas());
    }
}
