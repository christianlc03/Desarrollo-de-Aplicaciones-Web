/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.u2_ejercicio_reto;

import java.util.Scanner;

/**
 *
 * @author chris
 */
public class PruebaCarrito {

    public static void main(String[] args) {
        CarritoCompra carro = new CarritoCompra();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("---------------------");
            System.out.println("Elige una opcion");
            System.out.println("1 - Guardar articulo");
            System.out.println("2 - Mostrar articulo");
            System.out.println("3 - Buscar articulo por id");
            System.out.println("4 - Calcular precio total carrito");
            System.out.println("5 - Salir");
            opcion = sc.nextInt();
            switch (opcion) {
                case 1 -> {
                    Articulo nuevoArticulo = new Articulo();
                    System.out.println("Dime el id del articulo");
                    nuevoArticulo.setId_articulo(sc.nextInt());
                    System.out.println("Dime el nombre del articulo");
                    sc.nextLine();
                    nuevoArticulo.setNombre(sc.nextLine());
                    System.out.println("Dime el precio del articulo");
                    nuevoArticulo.setPrecio(sc.nextDouble());
                    sc.nextLine();
                    carro.guardarArticulo(nuevoArticulo);
                }
                case 2 -> carro.mostrarArticulos();
                case 3 -> {
                    System.out.println("Dime el ID del articulo");
                    carro.buscarArticuloPorId(sc.nextInt());
                }
                case 4 -> System.out.println("El precio total del carrito es de " + carro.calcularPrecioTotalCarrito() + " euros");
                case 5 -> System.out.println("Adios");
                default -> System.out.println("Opcion incorrecta");
            }
        } while (opcion != 5);

    }
}
