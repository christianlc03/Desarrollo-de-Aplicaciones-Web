/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.u2_ejercicio_reto;

/**
 *
 * @author Usuario25
 */
public class CarritoCompra {
    
    public Articulo arrayArticulos[] = new Articulo[10];
    int contadorArticulos = 0;
    
    public void guardarArticulo(Articulo nuevoArticulo){
        if(contadorArticulos < 10){
            arrayArticulos[contadorArticulos] = nuevoArticulo;
            contadorArticulos ++;
            //System.out.println("El numero de articulos que hay en la array ahora es de " + contadorArticulos);
        }
        else{
            System.out.println("No puedo guardar el articulo");
        }
//        for(int i=0; i<10; i++){
//            if(arrayArticulos[i] == null){
//                arrayArticulos[i] = nuevoArticulo;
//            }
//            else{
//            System.out.println("No puedo guardar el articulo");
//            }
//        }
        
    }
    
    
    public void mostrarArticulos(){
        for(Articulo elem: arrayArticulos){
            if(elem != null){
                System.out.println("Id = " + elem.getId_articulo() + ", nombre = " + elem.getNombre() + ", precio = " + elem.getPrecio() + " euros.");
            }
        }
    }
    
    public void buscarArticuloPorId(int id_filtro){
        for(int i=0; i < contadorArticulos; i++){
            if(arrayArticulos[i].id_articulo == id_filtro){
                System.out.println("ID: " + arrayArticulos[i].getId_articulo());
                System.out.println("Nombre: " + arrayArticulos[i].getNombre());
                System.out.println("Precio: " + arrayArticulos[i].getPrecio());
                break;
            }
            else{
                System.out.println("Articulo no encontrado");
            }
        }
    }
    
    public double calcularPrecioTotalCarrito(){
        double sumaPrecios = 0;
        for(int i=0; i < contadorArticulos; i++){
            System.out.println(arrayArticulos[i].getPrecio());
            sumaPrecios += arrayArticulos[i].getPrecio();
        }
//            for(Articulo elem : arrayArticulos){
//                if(elem != null){
//                    sumaPrecios += elem.getPrecio();
//                }
//            }
        return sumaPrecios;
    }
}
