/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.u2_ejercicio_reto;

/**
 *
 * @author Usuario25
 */
public class CarritoCompra {

    public void guardarArticulo(Articulo nuevoArticulo, Articulo[]array){
        for(int i=0; i<array.length; i++){
            if(array[i] == null){
                array[i] = nuevoArticulo;
                break;
            }
            else{
                System.out.println("No puedo guardar el articulo");
            }
        }
    }
}
