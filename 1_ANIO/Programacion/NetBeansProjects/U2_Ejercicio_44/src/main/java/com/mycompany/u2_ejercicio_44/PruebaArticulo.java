/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.u2_ejercicio_44;

import java.util.Scanner;

/**
 *
 * @author Usuario25
 */
public class PruebaArticulo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Articulo arrayArticulos[] = new Articulo[5];
        
        for (int i=0; i<arrayArticulos.length; i++){
            arrayArticulos[i] = new Articulo();
        }
        
        arrayArticulos[0].setId_articulo(1);
        arrayArticulos[0].setNombre("Raton");
        arrayArticulos[0].setPrecio(15.0);
        
        arrayArticulos[1].setId_articulo(2);
        arrayArticulos[1].setNombre("Teclado");
        arrayArticulos[1].setPrecio(25.0);
        
        arrayArticulos[2].setId_articulo(3);
        arrayArticulos[2].setNombre("Monitor");
        arrayArticulos[2].setPrecio(120.0);
        
        arrayArticulos[3].setId_articulo(4);
        arrayArticulos[3].setNombre("Disco SSD");
        arrayArticulos[3].setPrecio(70.0);
        
        arrayArticulos[4].setId_articulo(5);
        arrayArticulos[4].setNombre("Pendrive");
        arrayArticulos[4].setPrecio(12.0);
        
        
        System.out.println("¿Que articulo quieres buscar?");
        int articuloBuscado = sc.nextInt();
        
        int pos = buscaArticulo(articuloBuscado, arrayArticulos);
        
        if(pos!=-1){
            System.out.println("El articulo se llama " + arrayArticulos[pos].getNombre() + " y tiene un precio de " + arrayArticulos[pos].getPrecio() + " euros");
        }
        else{
            System.out.println("Articulo no encontrado");
        }
        
        for (int i=0; i<arrayArticulos.length; i++){
            System.out.println("Posicion " + i + ": idArticulo = " + arrayArticulos[i].getId_articulo() + ", nombre = " + arrayArticulos[i].getNombre() + ", precio = " + arrayArticulos[i].getPrecio() + " euros.");
        }
    }
    
    public static int buscaArticulo(int id_articulo, Articulo[]array){
        for(int i=0; i<array.length; i++){
            int id_articuloActual = array[i].getId_articulo();
            if(id_articuloActual == id_articulo){
                return i;
            }
        }
        return -1;
    }
}
