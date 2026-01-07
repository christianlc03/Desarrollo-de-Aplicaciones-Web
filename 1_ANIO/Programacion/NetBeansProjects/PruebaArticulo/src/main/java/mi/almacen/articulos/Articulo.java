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

    public String descripcion;
    public double precioUnitario, iva;
    public int unidadEnStock;

    //Metodos Establece
    public void estableceDescripcion(String nuevaDesc) {
        descripcion = nuevaDesc;
    }

    public void establecePrecioUnitario(double nuevoPrecio) {
        precioUnitario = nuevoPrecio;
    }

    public void estableceStock(int nuevoStock) {
        unidadEnStock = nuevoStock;
    }

    public void estableceIva(double nuevoIva) {
        iva = nuevoIva;
    }

    //Metodos Obtiene
    public String obtieneDescipcion() {
        return descripcion;
    }

    public double obtienePrecioUnitario() {
        return precioUnitario;
    }

    public int obtieneUnidadesEnStock() {
        return unidadEnStock;
    }

    public double obtieneIva() {
        return iva;
    }

    //Venta de articulos
    public void vender(int cantidad) {
        unidadEnStock -= cantidad;
    }

    //Reponer articulos
    public void reponer(int cantidad) {
        unidadEnStock += cantidad;
    }

    //Calcular Precio normal con Iva
    public double calculaPvp() {
        return precioUnitario + precioUnitario * iva;
    }

    //Calcular el precio con Descuento
    public double calculaPvpConDescuento(int descuento) {
        double precioNormal = calculaPvp();
        double precioDescuento = precioNormal - (precioNormal * descuento / 100);
        return precioDescuento;
    }
}
