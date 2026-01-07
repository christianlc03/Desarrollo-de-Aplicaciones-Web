/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.extraud2_ej1_3;

/**
 *
 * @author Usuario25
 */
public class Ejercicio1_Primitivos {
    public static void main(String[] args) {
        int array[] = new int[100];
        
        for(int i=0; i<array.length; i++){
            array[i] = (int) -(Math.random() * 999 + 1);
        }
        
        int total = 0;
        for(int item:array){
            total += item;
        }
        System.out.println("La suma de todos los elementos del array es " + total);
    }
}
