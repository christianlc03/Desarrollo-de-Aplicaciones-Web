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
public class Ejercicio3_Primitivos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime cuantos alumnos hay en clase");
        int numAlumnos = sc.nextInt();
        int array[] = new int[numAlumnos];
        double sumaNotas = 0;
        int notaMax = 0;
        int notaMin = 100;
        int posMin = 0;
        int posMax = 0;
        for(int i=0; i<numAlumnos; i++){
            array[i] = (int) (Math.random() * 100 + 1);
            sumaNotas += array[i];
        }
        for(int i = 0; i<numAlumnos; i++){
            if(array[i] > notaMax){
                notaMax = array[i];
                posMax = i;
            }
            
            if(array[i] < notaMin){
                notaMin = array[i];
                posMin = i;
            }
        }
        System.out.println("La nota mas baja de la clase es " + notaMin + " y esta en la posicion " + posMin + " del array");
        System.out.println("La nota mas alta de la clase es " + notaMax + " y esta en la posicion " + posMax + " del array");
        System.out.println("La nota media de la clase es " + sumaNotas/numAlumnos);
    }
}
