/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ud3_ejercicio7;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author Usuario25
 */
public class ComparandoBusquedas {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();
        int array[] = new int[10000];
        for (int i = 0; i < array.length; i++) {
            array[i] = r.nextInt(0, 1000000);
        }
        int arrayCopia[]=Arrays.copyOf(array, array.length);
        Arrays.sort(arrayCopia);
        System.out.println("Dime un numero entero");
        int numeroBuscar = sc.nextInt();
        long antes = System.nanoTime();
        
        int pos = -1;
        for(int i=0; i<array.length; i++){
            if(array[i]==numeroBuscar){
                pos = i;
            }
            else{
                pos = -1;
            }
        }
        long despues = System.nanoTime();
        System.out.println("Ha tardado en realizar una busqueda secuencial de un array desordenado " + (despues-antes) + " nanosegundos");
        
        
        System.out.println("Dime un numero entero");
        numeroBuscar = sc.nextInt();
        antes = System.nanoTime();
        pos = -1;
        for(int i=0; i<arrayCopia.length; i++){
            if(arrayCopia[i]==numeroBuscar){
                pos = i;
            }
            else{
                pos = -1;
            }
        }
        despues = System.nanoTime();
        System.out.println("Ha tardado en realizar una busqueda secuencial de un array desordenado " + (despues-antes) + " nanosegundos");
    }

}
