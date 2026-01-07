package mi.almacen.articulos;

public class Articulo {
    // --- PROPIEDADES ---
    public String descripcion;
    public double precioUnitario;
    public int unidadesEnStock;
    public double iva;

    // --- MÉTODOS ---

    public void estableceDescripcion(String nuevaDesc) {
        descripcion = nuevaDesc;
    }

    public void establecePrecioUnitario(double nuevoPrecio) {
        precioUnitario = nuevoPrecio;
    }

    public void estableceStock(int nuevoStock) {
        unidadesEnStock = nuevoStock;
    }

    public void estableceIva(double nuevoIva) {
        iva = nuevoIva;
    }

    public String obtieneDescripcion() {
        return descripcion;
    }

    public double obtienePrecioUnitario() {
        return precioUnitario;
    }

    public int obtieneUnidadesEnStock() {
        return unidadesEnStock;
    }

    public double obtieneIva() {
        return iva;
    }

    public void vender(int cantidad) {
        unidadesEnStock = unidadesEnStock - cantidad;
    }

    public void reponer(int cantidad) {
        unidadesEnStock = unidadesEnStock + cantidad;
    }

    public double calculaPvp() {
        double pvp = precioUnitario + precioUnitario * iva;
        return pvp;
    }

    public double calculaPvpConDescuento(int descuento) {
        // Se define la constante como pide el enunciado
        final int PORCENTAJE_DESCUENTO = descuento;
        
        // Se calcula el PVP (reutilizando la lógica del otro método)
        double pvp = calculaPvp();
        
        // Se calcula el descuento y se resta del PVP
        double importeDescuento = pvp * PORCENTAJE_DESCUENTO / 100;
        double pvpFinal = pvp - importeDescuento;
        
        return pvpFinal;
    }
}