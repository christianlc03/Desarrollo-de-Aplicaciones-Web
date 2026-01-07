/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package figuras.practicaevaluable_ud1;

/**
 *
 * @author Usuario25
 */
public class CuentaBancaria {
    
    //VARIABLES
    
    public String titular;
    public double saldo;
    public double interesAnual;
    public double comisionMantenimientoAnual;
    public int numMovimientos;
    
    //METODOS
    
    public void estableceTitular(String t){
        titular = t;
    }
    
    public void estableceInteresAnual(double i){
        interesAnual = i;
    }
    
    public void estableceComisionMantenimientoAnual(double c){
        comisionMantenimientoAnual = c;
    }
    
    public void imprimeDatosCuenta(){
        System.out.println("Titular: " + titular);
        System.out.println("Saldo: " + saldo);
        System.out.println("Interes Anual: " + interesAnual);
        System.out.println("Comision Mantenimiento Anual: " + comisionMantenimientoAnual);
        System.out.println("Numero de movimientos: " + numMovimientos);
    }
    
    public void depositar(double cantidad){
        saldo = saldo + cantidad;
        numMovimientos++;
    }
    
    public void retirar(double cantidad){
        saldo = saldo - cantidad;
        numMovimientos++;
    }
    
    public double calculaInteresMensual(){
        double interesMensual;
        interesMensual = saldo * (interesAnual/100);
        return interesMensual;
    }
    
    public void aplicarInteresMensual(){
        double interesMensual = calculaInteresMensual();
        saldo = saldo + interesMensual;
    }
    
    public void aplicarComisionMensual(){
        saldo = saldo - (comisionMantenimientoAnual/12);
    }
}
