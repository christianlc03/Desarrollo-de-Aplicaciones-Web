/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pruebacuentabancaria;

/**
 *
 * @author Usuario25
 */
public class PruebaCuentaBancaria {

    public static void main(String[] args) {
        CuentaBancaria cb = new CuentaBancaria();
        cb.estableceTitular("Carlos Sanchez");
        cb.estableceInteresAnual(0.02);
        cb.estableceComisionMantenimientoAnual(15.50);
        cb.depositar(10000);
        cb.imprimeDatosCuenta();
        cb.retirar(2500);
        cb.depositar(550.25);
        cb.aplicarInteresMensual();
        cb.aplicarComisionMensual();
        cb.imprimeDatosCuenta();
        
    }
}
