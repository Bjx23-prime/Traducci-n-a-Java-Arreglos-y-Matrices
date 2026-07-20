/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenprojectejercico6tarea2;

/**
 *
 * @author Benjamin Sebastian Condemaita Chica
 */
import java.util.Scanner;
public class MavenprojectEjercico6Tarea2 {

    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        int[][] matriz = new int[3][4]; 
 
        for (int i = 0; i < 3; i++) { 
            for (int j = 0; j < 4; j++) { 
                System.out.print("Ingrese valor [" + i + "][" + j + "]: "); 
                matriz[i][j] = sc.nextInt(); 
            } 
        } 
 
        for (int i = 0; i < 3; i++) { 
            for (int j = 0; j < 4; j++) { 
                System.out.print(matriz[i][j] + "\t"); 
            } 
            System.out.println(); 
        } 
    } 
} 