package com.mycompany.tienda;

import java.util.Scanner;

public class Tienda {

    public static void main(String[] args) {
        double[] precios = {12.99, 20.99, 6.49, 30.75, 5.99, 59.99, 7.89, 4.75, 80.75, 15.80};
        int[] unidadesVendidas = {40, 33, 55, 90, 12, 80, 12, 2, 118, 20};
        int opcion;

        Scanner sc = new Scanner(System.in);

        System.out.println("MENÚ DE OPCIONES");
        System.out.println("0. Salir");
        System.out.println("1. Listar todos los artículos");
        System.out.println("2. Mostrar la recaudación total de la tienda");
        System.out.println("3. Mostrar todos los artículos con unidades vendidas inferiores que una cantidad dada");
        System.out.println("4. Buscar el primer artículo con precio mayor o igual que una cantidad dada");
        System.out.println("5. Mostrar el artículo con mayor recaudación de ventas");
        System.out.println("¿Qué opción quieres escoger?");
        opcion = sc.nextInt();

        do {
            switch (opcion) {
                case 0:
                    break;

                case 1:
                    int posPrecios = 0;
                    double precio = 0;
                    for (int i = 0; i < precios.length; i++) {
                        posPrecios = i;
                        precio = precios[i];

                    }

                    int posUnidadesVendidas = 0;
                    int unidades = 0;
                    double recaudacion = 0;
                    for (int i = 0; i < unidadesVendidas.length; i++) {
                        posUnidadesVendidas = i;
                        unidades = unidadesVendidas[i];
                        System.out.println(i);
                        recaudacion = precio * unidades;
                        System.out.println("Número- " + i + " Precio euros- " + precios[i] + " Unidades vendidas- " + unidadesVendidas[i] + " Recaudación de ventas euros " + recaudacion);
                    }
                    break;

                case 2:

                    double valor = 0;
                    double posValor = 0;
                    for (int i = 0; i < precios.length; i++) {
                        posValor = i;
                        valor = precios[i];
                        valor++;
                    }

                    int posVentas = 0;
                    int ventas = 0;
                    for (int i = 0; i < unidadesVendidas.length; i++) {
                        posVentas = i;
                        ventas = unidadesVendidas[i];
                        ventas++;
                    }

                    double recaudacion_total;
                    recaudacion_total = ventas * valor;
                    System.out.println("La recaudacion de la tienda asciende a " + recaudacion_total + "euros");
                    break;

                case 3:
                    int numero;
                    int posUdVendidas = 0;
                    int udVendidas = 0;
                    int resultado;
                    do {
                        System.out.println("Introduce un numero mayor que 0");
                        numero = sc.nextInt();
                        if (numero < 0) {
                            System.out.println("El numero que has introducido no es mayor que 0");
                        }
                    } while (numero < 0);

                    for (int i = 0; i < unidadesVendidas.length; i++) {
                        posUdVendidas = i;
                        udVendidas = unidadesVendidas[i];
                        if (numero > udVendidas) {
                            resultado = unidadesVendidas[i];
                            System.out.println("Número- " + i + "Precio euros- " + precios[i] + "Unidades vendidas- " + unidadesVendidas[i]);
                        }
                    }
                    break;

                case 4:
                    System.out.println("Dime un precio");
                    precio = sc.nextDouble();

                    double precio_real = 0;
                    int posPrecio_real = 0;
                    for (int i = 0; i < precios.length; i++) {
                        posPrecio_real = i;
                        precio_real = precios[i];

                        if (precio >= precio_real) {
                            System.out.println("No hay articulos con un precio mayor o igual a " + precio_real);
                        } else {
                            System.out.println("Numero -" + i + " Precio euros- " + precio_real);
                        }
                    }
                    break;

                case 5:
                    int posValores = 0;
                    double valores = 0;
                    for (int i = 0; i < precios.length; i++) {
                        posValores = i;
                        valores = precios[i];

                    }

                    int posUdsVendidas = 10;
                    int uds = 0;
                    double max_recaudacion = 0;
                    for (int i = 0; i < unidadesVendidas.length; i++) {
                        posUdsVendidas = i;
                        uds = unidadesVendidas[i];
                        uds--;
                        max_recaudacion = posUdsVendidas;
                        System.out.println("Número- " + i + " Precio euros- " + precios[i] + " Unidades vendidas- " + unidadesVendidas[i]);

                    }
                    break;

                default:
                    System.out.println("Opcion invalida");
            }
        } while (opcion != 0);

    }
}
