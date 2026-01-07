/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.examenud2_christian;

import java.util.Scanner;

/**
 *
 * @author Usuario25
 */
public class Tienda {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cantidadArticulos = 10;
        
        double precios[] = {12.99, 20.99, 6.49, 30.75, 5.99, 59.99, 7.89, 4.75, 80.75, 15.80};
        int unidadesVendidas[] = {40, 33, 55, 90, 12, 80, 12, 2, 118, 20};
        
        int opcion;
        
        do{
            System.out.println("----------------------");
            System.out.println("MENU DE OPCIONES");
            System.out.println("0 - Salir");
            System.out.println("1 - Listar todos los articulos");
            System.out.println("2 - Mostrar la recaudación total de la tienda");
            System.out.println("3 - Mostrar todos los articulos con unidades vendidas inferiores que una cantidad dada");
            System.out.println("4 - Buscar el primer articulo con precio mayor o igual que una cantidad dada");
            System.out.println("5 - Mostrar el artículo con mayor recaudación de ventas");
            System.out.println("----------------------");
            System.out.println("Escoge una opción");
            opcion = sc.nextInt();
            
            switch(opcion){
                case 0:
                    System.out.println("----------------------");
                    System.out.println("Adios");
                    break;
                case 1:
                    System.out.println("----------------------");
                    for(int i = 0; i<cantidadArticulos; i++){
                        System.out.println(i+1 + " - " + precios[i] + " - " + unidadesVendidas[i] + " - " + precios[i]*unidadesVendidas[i]);
                }
                    break;
                case 2:
                    System.out.println("----------------------");
                    double sumaRecaudacion = 0;
                    for(int i = 0; i<cantidadArticulos; i++){
                        sumaRecaudacion += precios[i]*unidadesVendidas[i];
                    }
                    System.out.println("La recaudación de la tienda asciende a " + sumaRecaudacion + " euros");
                    break;
                case 3:
                    int numeroDado;
                    do{
                        System.out.println("Introduce el numero");
                        numeroDado = sc.nextInt();
                        if(!(numeroDado>0)){
                            System.out.println("Numero no valido");
                        }
                    }while(!(numeroDado>0));
                    System.out.println("----------------------");
                    for(int i = 0; i<cantidadArticulos; i++){
                        if(unidadesVendidas[i] < numeroDado){
                           System.out.println(i+1 + " - " + precios[i] + " - " + unidadesVendidas[i] + " - " + precios[i]*unidadesVendidas[i]);
                        }
                    }
                    break;
                case 4:
                    System.out.println("Introduce el numero");
                    int pos = -1;
                    numeroDado = sc.nextInt();
                    System.out.println("----------------------");
                    for(int i = 0; i<cantidadArticulos; i++){
                        if(precios[i] >= numeroDado){
                           pos = i;
                           break;
                        }
                    }
                    if(pos!=-1){
                       System.out.println(pos+1 + " - " + precios[pos] + " - " + unidadesVendidas[pos] + " - " + precios[pos]*unidadesVendidas[pos]);
                    }else{
                        System.out.println("No hay articulos con un precio mayor o igual a " + numeroDado);
                    }
                    break;
                case 5:
                    double mayorRecaudacionVentas = precios[0]*unidadesVendidas[0];
                    pos = 0;
                    for(int i = 0; i<cantidadArticulos; i++){
                        if((precios[i]*unidadesVendidas[i]) > mayorRecaudacionVentas){
                            mayorRecaudacionVentas = precios[i]*unidadesVendidas[i];
                            pos = i;
                        }
                    }
                    System.out.println("----------------------");
                    System.out.println(pos+1 + " - " + precios[pos] + " - " + unidadesVendidas[pos] + " - " + precios[pos]*unidadesVendidas[pos]);
                    break;
                default:
                    System.out.println("Opción inválida");
                    break;
            }
        }while(opcion!=0);     
    }
}
