/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.u2_ejercicio_42;

/**
 *
 * @author Usuario25
 */
public class Compara {
    String cadena1, cadena2;

    public String getCadena1() {
        return cadena1;
    }

    public void setCadena1(String cadena1) {
        this.cadena1 = cadena1;
    }

    public String getCadena2() {
        return cadena2;
    }

    public void setCadena2(String cadena2) {
        this.cadena2 = cadena2;
    }
    
    public boolean sonIguales(){
        if (cadena1.length() != cadena2.length()){
            return false;
        }
        
        for (int i=0; i<cadena1.length(); i++){
            if(cadena1.charAt(i) != cadena2.charAt(i)){
                return false;
            }
            
        }
        return true;
    }
    
}
