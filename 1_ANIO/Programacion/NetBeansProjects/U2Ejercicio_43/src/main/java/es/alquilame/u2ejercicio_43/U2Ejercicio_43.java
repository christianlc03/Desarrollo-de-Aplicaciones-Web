/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package es.alquilame.u2ejercicio_43;

import java.util.Scanner;

/**
 *
 * @author chris
 */
public class U2Ejercicio_43 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String nombresPerros[] = {"Toby","Rocky","Filete","Perruedines","Torrija"};
        
        System.out.println("Dime un nombre de perro");
        String nombreBuscado = sc.nextLine();
        
        int pos = buscaNombre(nombreBuscado, nombresPerros);
        
        if(pos!=-1){
            System.out.println("El nombre " + nombreBuscado + " ocupa el puesto " + pos + " del TOP 5 de nombres de perros");
        }else{
            System.out.println("El nombre " + nombreBuscado + " no esta en el TOP 5 de nombres de perros ");
        }
        
        
        
    }
    
    public static int buscaNombre(String nombreBuscado, String[]array){
        for(int i=0; i< array.length; i++){
            String nombreActual = array[i];
            if(nombreActual.equals(nombreBuscado)){
                return i;
            }
        }
        return -1;
    }
}
