package com.mycompany.u1.e15.factura;

import java.util.Scanner;

public class PruebaFactura {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        final double IVA = 0.21;
        
        System.out.println("Dime el precio de un pen-drive");
        double precio = sc.nextDouble();
        
        System.out.println("Dime el numero de pen-drives que quieres comprar");
        int numPen = sc.nextInt();
        
        System.out.println("FACTURA JAMAZON");
        System.out.println("Precio unitario: " + precio + " €");
        System.out.println("Numero articulos: " + numPen);
        double resultadoSinIva = precio * numPen;
        System.out.println("Subtotal: " + resultadoSinIva);
        System.out.println("-----------------------");
        double resultadoConIva = resultadoSinIva + (resultadoSinIva*IVA);
        System.out.println("Total (IVA incluido): " + resultadoConIva);
    }
}
