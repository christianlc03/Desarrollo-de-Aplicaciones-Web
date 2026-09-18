package com.mycompany.pruebaprocesadorproductos;

import java.util.Scanner;

public class PruebaProcesadorProductos {

    public static void main(String[] args) {

        ProcesadorProductos p = new ProcesadorProductos();
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce los parametros del producto");
        double preciobase;
        int diascaducidad;
        boolean organico;
        boolean importado;
        boolean television;

        System.out.println("cual es su precio base");
        preciobase = sc.nextInt();
        System.out.println("cuantos dias quedan para que caduque");
        diascaducidad = sc.nextInt();
        System.out.println("es organico?");
        organico = sc.nextBoolean();
        System.out.println("Es importado?");
        importado = sc.nextBoolean();
        System.out.println("Sale en television?");
        television = sc.nextBoolean();

        p.categorizaProducto();

        System.out.println("Indica etiqueta para renovar preio");
        int respuesta = sc.nextInt();

        switch (respuesta) {

            case 1:

                preciobase = preciobase + preciobase * 0.20;
                System.out.println("El precio base del producto actualizado es " + preciobase);

                break;

            case 2:

                preciobase = preciobase + preciobase * 0.25;
                System.out.println("El precio base del producto actualizado es " + preciobase);

                break;

            case 3:

                preciobase = preciobase + preciobase * 0.10;
                System.out.println("El precio base del producto actualizado es " + preciobase);

                break;

            case 4:

                preciobase = preciobase + preciobase * 0.20;
                System.out.println("El precio base del producto actualizado es " + preciobase);

                break;

            default:
                System.out.println("codigo de categoria incorrecto");

        }

    }
}
