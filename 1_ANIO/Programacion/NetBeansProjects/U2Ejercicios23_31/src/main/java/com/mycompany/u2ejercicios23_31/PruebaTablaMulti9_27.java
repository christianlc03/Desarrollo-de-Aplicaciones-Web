/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.u2ejercicios23_31;

import java.util.Scanner;

/**
 *
 * @author Usuario25
 */
public class PruebaTablaMulti9_27 {
    public static void main(String[] args) {
        int contador = 0;
        System.out.println("Introduce la tabla de multiplicar");
        Scanner sc = new Scanner(System.in);
        int numeroT = sc.nextInt();
        while (contador <= 10){
            int resultado = contador * numeroT;
            System.out.println(numeroT + " x " + contador + " = " + resultado);
            contador++;
        }
    }
}
