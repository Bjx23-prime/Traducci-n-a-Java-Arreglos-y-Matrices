/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenprojectejercicio4tarea2;

/**
 *
 * @author Benjamin Sebastian Condemaita Chica
 */
import java.util.Scanner;
public class MavenprojectEjercicio4Tarea2 {

    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        int[] numeros = new int[20]; 
        int cantPares = 0, cantImpares = 0, sumaPares = 0, sumaImpares = 0; 
 
        for (int i = 0; i < numeros.length; i++) { 
            System.out.print("Ingrese el numero " + (i + 1) + ": "); 
            numeros[i] = sc.nextInt(); 
            if (numeros[i] % 2 == 0) { 
                cantPares++; 
                sumaPares += numeros[i]; 
            } else { 
                cantImpares++; 
                sumaImpares += numeros[i]; 
            } 
        } 
 
        System.out.println("Cantidad de pares: " + cantPares); 
        System.out.println("Cantidad de impares: " + cantImpares); 
        System.out.println("Suma de pares: " + sumaPares); 
        System.out.println("Suma de impares: " + sumaImpares); 
    } 
} 