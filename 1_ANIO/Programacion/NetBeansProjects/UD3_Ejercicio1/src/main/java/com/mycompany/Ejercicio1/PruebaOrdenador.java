/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.Ejercicio1;

/**
 *
 * @author Usuario25
 */
public class PruebaOrdenador {
    public static void main(String[] args) {
        Ordenador pc1 = new Ordenador();
//        
//        pc1.setMarca("Lenovo");
//        pc1.setModelo("LI3600");
//        pc1.setAnioFabricacion(2021);
//        pc1.setEncendido(false);
//        
        pc1.setMarca("");
        pc1.setAnioFabricacion(1249);
        Ordenador pc2 = new Ordenador("Gigabyte","G3-D4560");
        Ordenador pc3 = new Ordenador("PCom","PC1300",2025);
        
        pc1.imprimeEstado();
        pc2.imprimeEstado();
        pc3.imprimeEstado();
    }
}
