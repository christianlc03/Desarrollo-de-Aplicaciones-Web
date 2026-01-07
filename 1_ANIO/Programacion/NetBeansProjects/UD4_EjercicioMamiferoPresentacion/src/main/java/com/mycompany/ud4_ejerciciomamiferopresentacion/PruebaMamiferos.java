/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ud4_ejerciciomamiferopresentacion;

/**
 *
 * @author Usuario25
 */
public class PruebaMamiferos {

    public static void main(String[] args) {
        
        Tigre tiger = new Tigre();
        Gato cat = new Gato();
        Equino equi = new Equino();
        
        tiger.ruge();
        tiger.nace();
        tiger.reproduce(cat);
        
        equi.muere();
    }
}
