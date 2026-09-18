/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.u1.e2.bombilla;

/**
 *
 * @author chris
 */
public class PruebaBombilla {

    public static void main(String[] args) {
        
        Bombilla bo = new Bombilla();
        
        bo.imprimeMarca();
        bo.imprimePotencia();
        
        bo.cambiarMarca("Philips");
        bo.cambiaPotencia(100);
        
        bo.encender();
        bo.apagar();
        bo.encender();
        
        bo.imprimeMarca();
        bo.imprimePotencia();
        bo.imprimeEstado();
    }
}
