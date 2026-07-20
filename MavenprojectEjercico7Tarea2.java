/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenprojectejercico7tarea2;

/**
 *
 * @author Benjamin Sebastian Condemaita Chica
 */
import java.util.Scanner;
public class MavenprojectEjercico7Tarea2 {

    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        int[][] matriz = new int[4][4]; 
        int suma = 0; 
 
        for (int i = 0; i < 4; i++) { 
            for (int j = 0; j < 4; j++) { 
                System.out.print("Ingrese valor [" + i + "][" + j + "]: "); 
                matriz[i][j] = sc.nextInt(); 
                suma += matriz[i][j]; 
            } 
        } 
 
        System.out.println("Suma total: " + suma); 
    } 
} 