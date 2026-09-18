/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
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

        //Pedimos al usuario que nos ahag una breve descripcion del articulo
        System.out.println("Dime una descripcion del articulo");
        a.estableceDescripcion(sc.nextLine());

        //Preguntamos al usuario cual es el precio Unitario
        System.out.println("Caul es el precio Unitario");
        a.establecePrecioUnitario(sc.nextDouble());

        //Pedimos al usuario el numero de stock que hay
        System.out.println("Cuantos articulos hay en stock");
        a.estableceStock(sc.nextInt());

        //Pedimos al suaurio que nos diga el Iva
        System.out.println("Dime cual es el porcentaje del Iva");
        a.estableceIva(sc.nextDouble());

        //Llamamos a todos los metodos obtiene
        System.out.println("Descripcion: " + a.obtieneDescipcion());
        System.out.println("Iva: " + a.obtieneIva());
        System.out.println("Precio Unitario: " + a.obtienePrecioUnitario());
        System.out.println("Unidades en Stock: " + a.obtieneUnidadesEnStock());

        //Se realiza una venta de 5 Unidades
        a.vender(5);

        //Se reponen 10 unidades
        a.reponer(10);

        //Imprimos el stock para ver cuantos articulos nos quedan
        System.out.println("Queda en stock: " + a.obtieneUnidadesEnStock());

        //Debemos de crear dos variables nuevas para almacenar
        //en ellas el precio normal y con descuento
        double precioNormal = a.calculaPvp();
        double precioConDescuento = a.calculaPvpConDescuento(15);
        System.out.println("El PVP del articulo es: " + precioNormal);
        System.out.println("El PVP con desceunto  del articulo es: " + precioConDescuento);
    }
}
