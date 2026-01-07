/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.inventariolibros;

import java.util.Scanner;

/**
 *
 * @author Usuario25
 */
public class InventarioLibros {

    public static void main(String[] args) {
        int array[] = {12, 5, 8, 20, 15, 3, 7, 18, 6, 11, 10, 9, 4, 14, 25, 30, 2, 1, 16, 8, 19, 13, 21, 5, 3};
        Scanner sc = new Scanner(System.in);
        int opcion;
        do{
            System.out.println("----------------");
            System.out.println("Escoge una opcion:");
            System.out.println("0 - Salir");
            System.out.println("1 - Listar el inventario de la tienda");
            System.out.println("2 - Mostrar el promedio de unidades disponibles");
            System.out.println("3 - Mostar el total de libros disponibles");
            System.out.println("4 - Buscar el primer libro con menos de X unidades en el inventario");
            System.out.println("5 - Buscar todos los libros con menos de X unidades en el inventario");
            
            opcion = sc.nextInt();
            
            switch(opcion){
                case 0:
                    break;
                case 1:
                    //Listar el inventario de la tienda
                    for (int i= 0; i<array.length; i++){
                        System.out.println("Libro " + i + ": " + array[i] + " unidades disponibles");
                    }
                    break;
                case 2:
                    //Mostrar el promedio de unidades disponibles
                    double sumaNacionales = 0;
                    double sumaInternacionales = 0;
                    int totalNacionales = 0;
                    int totalInternacionales = 0;
                    for(int i=0; i<array.length; i++){
                        if (i % 2 == 0){
                           sumaNacionales += array[i];
                           totalNacionales++;
                        }
                        else{
                            sumaInternacionales += array[i];
                            totalInternacionales++;
                        }
                    }
                    System.out.println("Promedio de unidades disponibles de libros nacionales: " + (sumaNacionales/totalNacionales));
                    System.out.println("Promedio de unidades disponibles de libros internacionales: " + (sumaInternacionales/totalInternacionales));
                    break;
                case 3:
                    //Mostrar el total de libros disponibles
                    sumaNacionales = 0;
                    sumaInternacionales = 0;
                    int totalLibros = 0;
                    for(int i=0; i<array.length; i++){
                        if (i % 2 == 0){
                           sumaNacionales += array[i];
                        }
                        else{
                            sumaInternacionales += array[i];
                        }
                        totalLibros += array[i];
                    }
                    System.out.println("Total libros nacionales: " + sumaNacionales + " representan el "+ (sumaNacionales/totalLibros)*100 + "% del total de libros disponibles");
                    System.out.println("Total libros internacionales: " + sumaInternacionales + " representan el "+ (sumaInternacionales/totalLibros)*100 + "% del total de libros disponibles");
                    break;
                case 4:
                    //Buscar el primer libro con menos de X unidades
                    System.out.println("Introduce el numero");
                    int numeroFiltro = sc.nextInt();
                    int pos = -1;
                    for (int i = 0; i<array.length; i++){
                        if (array[i] < numeroFiltro){
                            pos = i;
                            break;
                        }
                        else{
                            pos = -1;
                        }
                    }
                    if (pos == -1){
                        System.out.println("No hay libros con menos de " + numeroFiltro + " unidades disponibles.");
                    }
                    else{
                        System.out.println("El primer libro con menos de " + numeroFiltro + " unidades esta en el indice " + pos + ", con " + array[pos] + " unidades.");
                    }
                    break;
                case 5:
                    //Buscar todos los libros con menos de X unidades
                    do{
                    System.out.println("Introduce el numero");
                    numeroFiltro = sc.nextInt();
                    }while(!(numeroFiltro>=0));
                    
                    System.out.println("LIBRO - UNIDADES DISPONIBLES");
                    for(int i = 0; i < array.length; i++){
                        if (array[i] < numeroFiltro){
                            System.out.println(i + " - " + array[i]);
                        }
                    }
                    break;
                default:
                    System.out.println("Numero no valido");
                    break;
            }
        }while(opcion != 0);
    }
}
