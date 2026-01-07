/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.escanerprueba;
import java.util.Scanner;

/**
 *
 * @author Usuario25
 */
public class EscanerPrueba {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        System.out.println("Introduce tu nombre");
        String nombre = entrada.nextLine();
        
        System.out.println("Tu nombre es : " + nombre);
    }
}
