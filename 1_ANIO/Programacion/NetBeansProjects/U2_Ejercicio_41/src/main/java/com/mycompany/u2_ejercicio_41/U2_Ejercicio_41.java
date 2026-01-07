/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.u2_ejercicio_41;

import java.util.Scanner;

/**
 *
 * @author Usuario25
 */
public class U2_Ejercicio_41 {

    public static void main(String[] args) {
        
        int numRandomsArrays[] = new int[2000];
        
        Scanner sc = new Scanner(System.in);
        int i;
        for (i=0; i<numRandomsArrays.length; i++){
            numRandomsArrays[i] = (int) (Math.random() *1000 + 1);
        }
        
        System.out.println("Dime el numero que quieras buscar");
        int numero = sc.nextInt();
        int pos = -1;
//        for(int elem: numRandomsArrays){
//            if (elem == numero){
//                pos = elem;
//            }
//        }
        for (i=0; i<numRandomsArrays.length; i++){
            if (numRandomsArrays[i]==numero){
                pos = i;
            }
        }
        
        if(pos == -1){
            System.out.println("Numero no encontrado");
        }
        else{
            System.out.println("El numero que buscabas esta en la posicion " + pos);
        }
    }
    
    
}
