/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.extraud2_ej1_3;

import java.util.Scanner;

/**
 *
 * @author chris
 */
public class Ejercicio2_Primitivos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int totalNotas = 10;
        int array[] = new int[totalNotas];
        int contador = 0;
        double sumaNotas = 0;
        while (contador < totalNotas){
            System.out.println("Dime la nota");
            array[contador] = sc.nextInt();
            sumaNotas += array[contador];
            contador++;
        }
        System.out.println("La media aritmetica de la clase con " + totalNotas + "notas es de " + sumaNotas/totalNotas);
        
        
    }
}
