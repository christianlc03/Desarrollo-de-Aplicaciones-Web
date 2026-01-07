/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.u2ejercicio_39;

/**
 *
 * @author Usuario25
 */
public class PruebaArraysAletorios {

    public static void main(String[] args) {
        int num[] = new int [500];
        int i;
        int max = 0;
        int min = 1000000;
        for(i = 0; i < num.length; i++){
            num[i] = (int)(Math.random()*1000000+1);
            if (num[i] > max){
                max = num[i];
            }
            if (num[i] < min){
                min = num[i];
            }
        }
        System.out.println("El valor maximo del array es " + max);
        System.out.println("El valor minimo del array es " + min);
    }
}
