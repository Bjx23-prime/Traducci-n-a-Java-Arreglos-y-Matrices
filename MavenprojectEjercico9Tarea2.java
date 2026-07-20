/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenprojectejercico9tarea2;

import java.util.Scanner;

/**
 *
 * @author Benjamin Sebastian Condemaita Chica
 */
public class MavenprojectEjercico9Tarea2 {

    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        int[][] matriz = new int[5][5]; 
 
        for (int i = 0; i < 5; i++) { 
            for (int j = 0; j < 5; j++) { 
                System.out.print("Ingrese valor [" + i + "][" + j + "]: "); 
                matriz[i][j] = sc.nextInt(); 
            } 
        } 
 
        int mayor = matriz[0][0]; 
        int menor = matriz[0][0]; 
 
        for (int i = 0; i < 5; i++) { 
            for (int j = 0; j < 5; j++) { 
                if (matriz[i][j] > mayor) { 
                    mayor = matriz[i][j]; 
                } 
                if (matriz[i][j] < menor) { 
                    menor = matriz[i][j]; 
                } 
            } 
        } 
 
        System.out.println("Mayor valor: " + mayor); 
        System.out.println("Menor valor: " + menor); 
    } 
} 

