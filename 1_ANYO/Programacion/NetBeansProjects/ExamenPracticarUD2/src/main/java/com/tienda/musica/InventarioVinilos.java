/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tienda.musica;

import java.util.Scanner;

/**
 *
 * @author Usuario25
 */
public class InventarioVinilos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int array[] = {5, 12, 8, 3, 15, 1, 9, 20, 11, 4, 18, 2, 10, 6, 17, 7, 14, 13, 19, 21};
        int opcion;
        do{
            System.out.println("ELIGE UNA OPCION");
            System.out.println("0 - Salir");
            System.out.println("1 - Listar el array de datos de ventas");
            System.out.println("2 - Mostrar el promedio de ventas");
            System.out.println("3 - Mostrar el total de ventas");
            System.out.println("4 - Buscar el primer album con mas de x copias vendidas");
            System.out.println("5 - Listar todos los albumes con x copias vendidas o menos");
            
            opcion = sc.nextInt();
            
            switch(opcion){
                case 0:
                    System.out.println("Adios");
                    break;
                case 1:
                    for(int i = 0; i<array.length; i++){
                        System.out.println("Album en indice " + i + ":" + array[i] + " copias");
                    }
                case 2:
                    int sumaPares;
                    int sumaImpares;
                    for(int i = 0; i<array.length; i++){
                        if(i % 2 == 0){
                            
                        }
                    }
                default:
                    System.out.println("Opcion incorrecta");
                    break;
            }
        }while (opcion!=0);
    }
}
