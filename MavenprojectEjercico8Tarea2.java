/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenprojectejercico8tarea2;

/**
 *
 * @author Benjamin Sebastian Condemaita Chica
 */
import java.util.Scanner;
public class MavenprojectEjercico8Tarea2 {

    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        int[][] matriz = new int[4][4]; 
        int sumaDiagonal = 0; 
 
        for (int i = 0; i < 4; i++) { 
            for (int j = 0; j < 4; j++) { 
                System.out.print("Ingrese valor [" + i + "][" + j + "]: "); 
                matriz[i][j] = sc.nextInt(); 
            } 
        } 
 
        System.out.println("Elementos de la diagonal principal:"); 
        for (int i = 0; i < 4; i++) { 
            System.out.println(matriz[i][i]); 
            sumaDiagonal += matriz[i][i]; 
        } 
 
        System.out.println("Suma de la diagonal principal: " + sumaDiagonal); 
    } 
} 
