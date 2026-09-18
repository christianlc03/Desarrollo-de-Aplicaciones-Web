/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.examenud3_prueba;

import java.util.Scanner;

/**
 *
 * @author Usuario25
 */
public class PruebaSucursal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bibliotecario jefe = new Bibliotecario("David","Caraballo Sanchez", 3312, 19);
        Bibliotecario bib1 = new Bibliotecario("Paco","Alcapone Yoquese", 20);
        Bibliotecario bib2 = new Bibliotecario("Luke","Alzheimer Ruiz", 1280.91, 20);
        
        SucursalBiblioteca centro = new SucursalBiblioteca("Ibercaja", jefe, bib1, bib2);
        
        int opcion;
        
        do{
            System.out.println("ESCOGE UNA OPCIÓN");
            System.out.println("1 - Imprimir el costo mensual de la sucursal");
            System.out.println("2 - Imprimir la edad promedio de los biibliotecarios");
            System.out.println("3 - Imprimir el nombre y apellidos del jefe de la sucursal");
            System.out.println("4 - Salir"); 
            
            opcion = sc.nextInt();
            
            switch(opcion){
                default:
                    System.out.println("Numero no valido");
                    break;
                case 1:
                    imprimirCostoMensual(centro);
                    break;
                case 2:
                    edadPromedio(centro);
                    break;
                case 3:
                    imprimirJefe(centro);
                    break;
                case 4:
                    System.out.println("Adios");
                    break;
            }
        }while (opcion!=4);
        
        
    }

    public static void imprimirCostoMensual(SucursalBiblioteca centro){
        System.out.println(centro.getCostoMensual() + " euros");
    }

    public static void edadPromedio(SucursalBiblioteca centro){
        System.out.println(centro.getEdadPromedio() + " años");
    }

    public static void imprimirJefe(SucursalBiblioteca centro){
        System.out.println("Nombre : " + centro.getJefeSucursal().getNombre());
        System.out.println("Apellidos : " + centro.getJefeSucursal().getApellidos());
    }
}
