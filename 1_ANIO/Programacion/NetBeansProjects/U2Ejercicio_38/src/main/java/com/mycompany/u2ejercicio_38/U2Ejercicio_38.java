/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.u2ejercicio_38;

/**
 *
 * @author Usuario25
 */
public class U2Ejercicio_38 {

    public static void main(String[] args) {
        final int NUM_TIRADAS = 1000;
        int num[] = new int[NUM_TIRADAS];
        int i;
        int probabilidad[] = new int[6];
//        int num1 = 0;
//        int num2 = 0;
//        int num3 = 0;
//        int num4 = 0;
//        int num5 = 0;
//        int num6 = 0;
        
        for(i = 0; i<NUM_TIRADAS; i++){
            num[i] = (int)(Math.random()*6+1);
            switch (num[i]) {
                case 1 -> probabilidad[0]++;
                case 2 -> probabilidad[1]++;
                case 3 -> probabilidad[2]++;
                case 4 -> probabilidad[3]++;
                case 5 -> probabilidad[4]++;
                case 6 -> probabilidad[5]++;
                default -> System.out.println("No vale");
            }
        }
        
//        for(i = 0; i<NUM_TIRADAS; i++){
//            switch (num[i]) {
//                case 1:
//                    probabilidad[0]++;
//                    break;
//                case 2:
//                    probabilidad[1]++;
//                    break;
//                case 3:
//                    probabilidad[2]++;
//                    break;
//                case 4:
//                    probabilidad[3]++;
//                    break;
//                case 5:
//                    probabilidad[4]++;
//                    break;
//                case 6:
//                    probabilidad[5]++;
//                    break;
//                default:
//                    System.out.println("No vale");
//                    break;
//            }
//        }
        
        System.out.println("Se ha analizado " + NUM_TIRADAS + " tiradas de un dado de 6 caras y se obtienen los siguientes resultados:");
        System.out.println("El numero 6 ha aparecido " + probabilidad[5] + " veces.");
        System.out.println("El numero 5 ha aparecido " + probabilidad[4] + " veces.");
        System.out.println("El numero 4 ha aparecido " + probabilidad[3] + " veces.");
        System.out.println("El numero 3 ha aparecido " + probabilidad[2] + " veces.");
        System.out.println("El numero 2 ha aparecido " + probabilidad[1] + " veces.");
        System.out.println("El numero 1 ha aparecido " + probabilidad[0] + " veces.");
    }
}
