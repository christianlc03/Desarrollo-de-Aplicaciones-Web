/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mi.almacen;
import java.util.Scanner;
import mi.almacen.articulos.Articulo;

/**
 *
 * @author Usuario25
 */
public class PruebaArticulo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Articulo a = new Articulo();
        
        System.out.println("La descipcion del articulo: ");
        a.estableceDescripcion(sc.nextLine());
        
        System.out.println("El precio unitario (sin IVA): ");
        a.establecePrecioUnitario(sc.nextDouble());
        
        System.out.println("El numero de unidades del articulo en stock: ");
        a.estableceStock(sc.nextInt());
        
        a.estableceIva(0.21);
        
        System.out.println("---------------------------------");
        System.out.println("La descripcion del articulo es " + a.obtieneDescripcion());
        System.out.println("El precio unitario es de " + a.obtienePrecioUnitario() + " euros");
        System.out.println("Hay " + a.obtieneUnidadesEnStock() + " en stock ");
        System.out.println("El iva es de " + a.obtieneIva() + " %");
        
        a.vender(5);
        a.reponer(10);
        
        System.out.println("Hay " + a.obtieneUnidadesEnStock() + " en stock ");
        
        double precioPublico = a.calculaPvp();
        double precioPublicoConDescuento = a.calculaPvpConDescuento(15);
        System.out.println("El PVP del articulo es: " + precioPublico + " €");
        System.out.println("El PVP del articulo con el descuento es: " + precioPublicoConDescuento + " €");
    }
    
}
