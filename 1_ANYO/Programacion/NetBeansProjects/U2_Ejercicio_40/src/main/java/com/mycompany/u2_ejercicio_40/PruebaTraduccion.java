/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.u2_ejercicio_40;

/**
 *
 * @author Usuario25
 */
public class PruebaTraduccion {
    public static void main(String[] args) {
        Traduccion arrayTradu[] = new Traduccion[5];
        int i;
        for(i = 0; i<arrayTradu.length;i++){
            arrayTradu[i] = new Traduccion();           
        }
        
        for (i = 0; i<arrayTradu.length;i++){
            switch(i){
                case 0:
                    arrayTradu[0].setEnglish("To break down");
                    arrayTradu[0].setSpanish("Averiar");
                    break;
                case 1:
                    arrayTradu[1].setEnglish("To fix");
                    arrayTradu[1].setSpanish("Arreglar");
                    break;
                case 2:
                    arrayTradu[2].setEnglish("To reboot");
                    arrayTradu[2].setSpanish("Reiniciar");
                    break;
                case 3:
                    arrayTradu[3].setEnglish("To work");
                    arrayTradu[3].setSpanish("Funcionar");
                    break;
                case 4:
                    arrayTradu[4].setEnglish("To type");
                    arrayTradu[4].setSpanish("Teclear");
                    break;
                default:
                    System.out.println("Hola");
                    break;
                }
                    
            }
            for (Traduccion elem : arrayTradu) {
            System.out.println(elem.getSpanish() + " en español se traduce por " + elem.getEnglish());

            }
                
        }
       
    }
