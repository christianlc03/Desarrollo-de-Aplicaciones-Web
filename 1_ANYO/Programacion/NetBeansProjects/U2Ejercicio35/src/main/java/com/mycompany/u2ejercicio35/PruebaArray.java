/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.u2ejercicio35;

/**
 *
 * @author Usuario25
 */
public class PruebaArray {

    public static void main(String[] args) {
        double notas[] = new double[25];
        
        notas[2]=4.3;
        notas[3]=5.3;
        notas[5]=5.6;
        notas[7]=7.8;
        
        System.out.println(notas[2]);
        System.out.println(notas[3]);
        System.out.println(notas[5]);
        System.out.println(notas[7]);
        
        int metrosRecorridos[]={200, 400, 800, 1500, 42000};
        
        System.out.println(metrosRecorridos[0]);
        System.out.println(metrosRecorridos[1]);
        System.out.println(metrosRecorridos[2]);
        
        //Index 20 out ob bounds
        //System.out.println(metrosRecorridos[20]);
    }
}
