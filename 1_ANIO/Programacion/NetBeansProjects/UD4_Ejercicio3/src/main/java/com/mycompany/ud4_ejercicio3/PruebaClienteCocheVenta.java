/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ud4_ejercicio3;

/**
 *
 * @author Usuario25
 */
public class PruebaClienteCocheVenta {
    public static void main(String[] args) {
        Cliente johnCli = new Cliente("John","12K");
        Cliente anneCli = new Cliente("Anne","10M");
        Cliente tomCli = new Cliente("Tom", "934873H");
        
        Coche seatIbi = new Coche("Seat","Ibiza","1234-IBZ");
        Venta compraJohn = new Venta("En el dia de ayer",12000,johnCli,seatIbi);
        
        Coche opelCor = new Coche("Opel","Corsa","4321-COR");
        Venta compraAnne = new Venta("Hoy",9900,anneCli,opelCor);
        
        Coche seatTol = new Coche("Seat","Toledo","5678-TOL");
        Venta coompraTom = new Venta("Antes de ayer",12900,tomCli,seatTol);
    }
}
