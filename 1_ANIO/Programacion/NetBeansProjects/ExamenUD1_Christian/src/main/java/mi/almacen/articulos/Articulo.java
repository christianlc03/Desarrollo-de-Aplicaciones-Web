/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mi.almacen.articulos;

/**
 *
 * @author Usuario25
 */
public class Articulo {
    
    //VARIABLES
    
    public String descripcion;
    public double precioUnitario;
    public int unidadesEnStock;
    public double iva;
    
    //METODOS
    
    public void estableceDescripcion(String nuevaDesc){
        descripcion = nuevaDesc;
    }
    
    public void establecePrecioUnitario(double nuevoPrecio){
        precioUnitario = nuevoPrecio;
    }
    
    public void estableceStock(int nuevoStock){
        unidadesEnStock = nuevoStock;
    }
    
    public void estableceIva(double nuevoIva){
        iva = nuevoIva;
    }
    
    public String obtieneDescripcion(){
        return descripcion;
    }
    
    public double obtienePrecioUnitario(){
        return precioUnitario;
    }
    
    public int obtieneUnidadesEnStock(){
        return unidadesEnStock;
    }
    
    public double obtieneIva(){
        return iva;
    }
    
    public void vender(int cantidad){
        unidadesEnStock -= cantidad;
    }
    
    public void reponer(int cantidad){
        unidadesEnStock += cantidad;
    }
    
    public double calculaPvp(){
        return precioUnitario + iva * precioUnitario;
    }
    
    public double calculaPvpConDescuento(int descuento){
        final double porcentajeDescuento = descuento/100;
        double precioPvp = precioUnitario + iva * precioUnitario;
        return precioPvp - porcentajeDescuento * precioPvp;
    }
}
