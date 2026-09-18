/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package figuras.practicaevaluable_ud1;

/**
 *
 * @author Usuario25
 */
public class PruebaCuentaBancaria {

    public static void main(String[] args) {
        CuentaBancaria cb = new CuentaBancaria();
        
        cb.estableceTitular("Carlos Sánchez");
        cb.estableceInteresAnual(2);
        cb.estableceComisionMantenimientoAnual(15.50);
        
        cb.depositar(10000);
        
        cb.imprimeDatosCuenta();
        System.out.println("---------------------------");
        
        cb.retirar(2500);
        
        cb.depositar(550.25);
        
        cb.aplicarInteresMensual();
        
        cb.aplicarComisionMensual();
        
        cb.imprimeDatosCuenta();
    }
}
