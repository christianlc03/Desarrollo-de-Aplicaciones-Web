/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ud3_ejercicio6;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author Usuario25
 */
public class Ciudades {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numCiudades = 10;
        String array[] = new String[numCiudades];
        int num = 0;
        String nombreCiudad;
        do{
            System.out.println("Dime el nombre de la ciudad " + num);
            nombreCiudad = sc.nextLine();
            array[num] = nombreCiudad;
            num++;
        }while (num != numCiudades);
        
        Arrays.sort(array);
        
        for(String item:array){
            System.out.println(item);
        }
    }
}
