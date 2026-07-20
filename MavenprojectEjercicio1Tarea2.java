/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenprojectejercicio1tarea2;

/**
 *
 * @author Benjamin Sebastian Condemaita Chica
 */
import java.util.Scanner;
public class MavenprojectEjercicio1Tarea2 {

    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        int[] numeros = new int[10]; 
 
        for (int i = 0; i < numeros.length; i++) { 
            System.out.print("Ingrese el numero en la posicion " + i + ": "); 
            numeros[i] = sc.nextInt(); 
        } 
 
        for (int i = 0; i < numeros.length; i++) { 
            System.out.println("Posicion " + i + ": " + numeros[i]); 
        } 
    } 
} 