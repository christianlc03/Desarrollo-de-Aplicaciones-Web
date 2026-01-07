/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ud3_ejercicio5;

import java.util.Random;
import java.util.Scanner;
import java.util.Arrays;

/**
 *
 * @author Usuario25
 */
public class UD3_Ejercicio5 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();
        System.out.println("Dime cuantos alumnos tienes matriculados en tu clase:");
        int numAlumnos = sc.nextInt();
        int array[] = new int [numAlumnos];
        for (int i = 0; i<array.length; i++){
            array[i]=r.nextInt(0, 101);
        }
       Arrays.sort(array);
        
        System.out.println("La nota mas baja de la clase es " + array[0]);
        System.out.println("La nota mas alta de la clase es " + array[numAlumnos -1]);
        
//        for(int item:array){
//            System.out.println(item);
//        }

        System.out.println(Arrays.toString(array));
    }
}
