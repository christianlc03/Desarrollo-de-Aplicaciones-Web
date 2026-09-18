/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.u2ejercicio15;

import java.util.Scanner;

/**
 *
 * @author Usuario25
 */
public class RimaNumero {
    
    //VARIABLES
    
    public int num;
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Numero n = new Numero();
        
        System.out.println("Dame un numero del 1 al 5");
        n.setNum(sc.nextInt());
        
        if (n.getNum() == 1){
            System.out.println("Que no pare ninguno");
        }
        else if(n.getNum() == 2){
            System.out.println("Espera que me da tos");
        }
        else if (n.getNum() == 3){
            System.out.println("Ahora no me ves");
        }
        else if (n.getNum() == 4){
            System.out.println("Se ha roto el aparato");
        }
        else if (n.getNum() == 5){
            System.out.println("Por el culo te la hinco");
        }
        else{
            System.out.println("No me se ninguna rima para el numero " + n.getNum());
        }
    }
}
