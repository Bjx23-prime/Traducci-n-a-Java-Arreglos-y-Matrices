/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenprojectejercicio5tarea2;

/**
 *
 * @author Benjamin Sebastian Condemaita Chica
 */
import java.util.Scanner;
public class MavenprojectEjercicio5Tarea2 {

  public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        int[] numeros = new int[12]; 
 
        for (int i = 0; i < numeros.length; i++) { 
            System.out.print("Ingrese un numero positivo para la posicion " + i + ": "); 
            int valor = sc.nextInt(); 
            numeros[i] = valor + i; 
        } 
 
        for (int i = 0; i < numeros.length; i++) { 
            System.out.println("Posicion " + i + ": " + numeros[i]); 
        } 
    } 
} 
