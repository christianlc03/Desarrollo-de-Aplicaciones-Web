/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package es.alquilame.u2ejercicio18;

import java.util.Scanner;

/**
 *
 * @author chris
 */
public class LavadoraBruto {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Introduce el numero del programa de la lavadora");
        int programas = sc.nextInt();
        
        switch (programas){
            case 1:
                System.out.println("1-Prelavado");
                System.out.println("2-Lavado");
                System.out.println("3-Centrifugado");
                System.out.println("4-Fin");
            break;
            
            case 2:
                System.out.println("2-Lavado");
                System.out.println("3-Centrifugado");
                System.out.println("4-Fin");
            break;
            
            case 3:
                System.out.println("3-Centrifugado");
                System.out.println("4-Fin");
            break;
            
            case 5:
                System.out.println("5-Prelavado");
                System.out.println("6-Lavado en caliente");
                System.out.println("7-Centrifugado 1");
                System.out.println("8-Lavado en frío");
                System.out.println("9-Suavizante");
                System.out.println("10-Centrifugado 2");
                System.out.println("11-Secado");
                System.out.println("12-Fin");
            break;
            
            case 6:
                System.out.println("6-Lavado en caliente");
                System.out.println("7-Centrifugado 1");
                System.out.println("8-Lavado en frío");
                System.out.println("9-Suavizante");
                System.out.println("10-Centrifugado 2");
                System.out.println("11-Secado");
                System.out.println("12-Fin");
            break;
            
            case 7:
                System.out.println("7-Centrifugado 1");
                System.out.println("8-Lavado en frío");
                System.out.println("9-Suavizante");
                System.out.println("10-Centrifugado 2");
                System.out.println("11-Secado");
                System.out.println("12-Fin");
            break;
            
            case 8:
                System.out.println("8-Lavado en frío");
                System.out.println("9-Suavizante");
                System.out.println("10-Centrifugado 2");
                System.out.println("11-Secado");
                System.out.println("12-Fin");
            break;
            
            case 9:
                System.out.println("9-Suavizante");
                System.out.println("10-Centrifugado 2");
                System.out.println("11-Secado");
                System.out.println("12-Fin");
            break;
                
            case 10:
                System.out.println("10-Centrifugado 2");
                System.out.println("11-Secado");
                System.out.println("12-Fin");
            break;
            
            case 11:
                System.out.println("11-Secado");
                System.out.println("12-Fin");
            break;
            
            default:
                System.out.println("Opción incorrecta");
            break;
        }
        
    }
}
