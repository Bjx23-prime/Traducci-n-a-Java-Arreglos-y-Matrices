/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenprojectejercicio3tarea2;

/**
 *
 * @author Benjamin Sebastian Condemaita Chica
 */
import java.util.Scanner;
public class MavenprojectEjercicio3Tarea2 {

   public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        int[] numeros = new int[15]; 
 
        for (int i = 0; i < numeros.length; i++) { 
            System.out.print("Ingrese el numero en la posicion " + i + ": "); 
            numeros[i] = sc.nextInt(); 
        } 
 
        int mayor = numeros[0], menor = numeros[0]; 
        int posMayor = 0, posMenor = 0; 
 
        for (int i = 1; i < numeros.length; i++) { 
            if (numeros[i] > mayor) { 
                mayor = numeros[i]; 
                posMayor = i; 
            } 
            if (numeros[i] < menor) { 
                menor = numeros[i]; 
                posMenor = i; 
            } 
        } 
 
        System.out.println("Numero mayor: " + mayor); 
        System.out.println("Posicion del mayor: " + posMayor); 
        System.out.println("Numero menor: " + menor); 
        System.out.println("Posicion del menor: " + posMenor); 
    } 
}