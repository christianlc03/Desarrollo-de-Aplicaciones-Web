/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.examenud2_2023;

import java.util.Scanner;

/**
 *
 * @author Usuario25
 */
public class TestCandidaturas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arrayCandidaturas[] = {63, 56, 34, 87, 90, 97, 29, 49, 78, 96, 68, 69, 77, 89, 33, 24, 89, 77, 99, 71};
        int i = 0;
        int opcion;
        do{

            System.out.println("----------------");
            System.out.println("0 - Salir");
            System.out.println("1 - Listar los resultados de ambas candidaturas");
            System.out.println("2 - Calcular la media de ambas candidaturas");
            System.out.println("3 - Busca el peor resultado de todos los test");
            System.out.println("4 - Buscar el primer test que supere un valor dado");
            System.out.println("5 - Mostrar los resultados de una candidatura que superen un valor dado");
            System.out.println("SELECCIONE UNA OPCION");
            opcion = sc.nextInt();
            
            switch(opcion){
                case 0:
                    System.out.println("Adios");
                    break;
                case 1:
                    //Listar los resultados de ambas candidaturas
                    for(i=0; i<arrayCandidaturas.length/2; i++){
                        System.out.println("----------------");
                        System.out.println("Candidatura 1: " + arrayCandidaturas[i]);
                    }
                    for(i = arrayCandidaturas.length/2; i<arrayCandidaturas.length; i++){
                        System.out.println("----------------");
                        System.out.println("Candidatura 2: " + arrayCandidaturas[i]);
                    }
                    break;
                case 2:
                    //Calcular la media de ambas candidaturas
                    double suma1 = 0;
                    double suma2 = 0;
                    for(i=0; i<arrayCandidaturas.length/2; i++){
                        suma1 += arrayCandidaturas[i];
                    }
                    for(i = arrayCandidaturas.length/2; i<arrayCandidaturas.length; i++){
                        suma2 += arrayCandidaturas[i];
                    }
                    double media1 = suma1 / (arrayCandidaturas.length/2);
                    double media2 = suma2 / (arrayCandidaturas.length - arrayCandidaturas.length/2);
                    System.out.println("----------------");
                    System.out.println("Media candidatura 1: " + media1);
                    System.out.println("Media candidatura 2: " + media2);
                    break;
                case 3:
                    //Busca el peor resultado de todos los test
                    int peorNota = arrayCandidaturas[0];
                    for (int item: arrayCandidaturas){
                        if (item < peorNota){
                            peorNota = item;
                        }
                    }
                    System.out.println("----------------");
                    System.out.println("La peor nota es de: " + peorNota);
                    break;
                case 4:
                    //Buscar el primer test que supere un valor dado
                    int numeroDado;
                    do {
                        System.out.println("Introduce el numero");
                        numeroDado = sc.nextInt();
                        if (!(numeroDado >= 0 && numeroDado <= 100)){
                            System.out.println("Numero incorrecto");
                        }
                    }while (!(numeroDado >= 0 && numeroDado <= 100));
                    
                    int pos = -1;
                    for (i = 0; i<arrayCandidaturas.length; i++) {
                            if (arrayCandidaturas[i] > numeroDado) {
                                int testActual = arrayCandidaturas[i];
                                pos = i;
                                //System.out.println("----------------");
                                //System.out.println("El primer test que supera " + numeroDado + " es de " + testActual);
                                break;
                            }
                        }
                    
                    if(pos == -1){
                        System.out.println("Ningun valor supera los " + numeroDado + " puntos");
                    }
                    else{
                        System.out.println("El primer resultado que supera la nota " + numeroDado + " es " + arrayCandidaturas[pos] + " que esta en la posición " + pos);
                    }
                    break;
                case 5:
                    //Mostrar los resultados de una candidatura que superen un valor dado
                    do {
                        System.out.println("Introduce el numero");
                        numeroDado = sc.nextInt();
                        for(int item : arrayCandidaturas){
                            if(item > numeroDado){
                                int testActual = item;
                                System.out.println("----------------");
                                System.out.println("Supera el valor " + numeroDado + " la nota: " + testActual);
                            }
                        }
                        if (numeroDado > 100){
                            System.out.println("----------------");
                            System.out.println("Numero incorrecto");
                        }
                    }while (numeroDado > 100);
                    break;
                default:
                    System.out.println("----------------");
                    System.out.println("Opcion incorrecta");
                    break;
            }
        }while(opcion!=0);
    }
    
}
