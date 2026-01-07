/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package es.alquilame.pruebavehiculoalquiler;

/**
 *
 * @author chris
 */
public class PruebaVehiculoAlquiler {

    public static void main(String[] args) {
        VehiculoAlquiler v = new VehiculoAlquiler();
        
        v.estableceKilometraje(10000);
        v.estableceMatricula("2323-RTG");
        v.establecePrecioDiario(100);
        
        v.alquilaVehiculo(5);
        v.calculaPrecioTotalAlquilerNormal();
        System.out.println("Con " + v.numDiasAlquilerCliente + " días de alquiler a " + v.precioDiario + " euros por dia debes pagar " + v.calculaPrecioTotalAlquilerNormal() + " euros");
        System.out.println("Con " + v.obtieneNumDiasAlquilerCliente() + " días de alquiler a " + v.obtienePrecioDiario() + " euros por día debes pagar " + v.calculaPrecioTotalAlquilerNormal() + " euros");
        
        
    }
}
