/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ud2ejercicio11;

/**
 *
 * @author Usuario25
 */
public class PruebaPersonaCondicionalDoble {

    public static void main(String[] args) {
        PersonaCondicionalDoble p = new PersonaCondicionalDoble();
        p.setEdad(20);
        p.setAltura(165);
        p.setCasado(false);
        p.setTrabajando(true);
        
        //Pon tus instrucciones aquí
        if (p.getEdad() < 18){
            System.out.println("Eres menor de edad");
        }
        else{
            System.out.println("Eres mayor de edad");
        }
        
        if(p.getAltura() >= 185){
            System.out.println("Eres alto/a");
        }
        else{
            System.out.println("No eres alto/a");
        }
        
        if (p.isCasado()){
            if (p.isTrabajando()){
                System.out.println("Casado y con trabajo");
            }
            else{
                System.out.println("Casado y sin trabajo");
            }
        }
        else{
            System.out.println("No esta casado");
        }
    }
}
