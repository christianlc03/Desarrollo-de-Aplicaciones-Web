package mi.almacen;

import mi.almacen.articulos.Articulo;
import java.util.Scanner;


public class PruebaArticulo {

    public static void main(String[] args) {
        // Creamos el objeto Scanner para leer la entrada del usuario
        Scanner sc = new Scanner(System.in);
        
        // 1. Crear un objeto de la clase Articulo
        Articulo miArticulo = new Articulo();
        
        // Pedir al usuario la información del artículo
        System.out.println("Por favor, introduce los datos del articulo:");
        
        System.out.print("Descripcion: ");
        String desc = sc.nextLine();
        
        System.out.print("Precio unitario (sin IVA): ");
        double precio = sc.nextDouble();
        
        System.out.print("Stock inicial: ");
        int stockInicial = sc.nextInt();
        
        // 2. Utilizar los métodos estableceXXX
        miArticulo.estableceDescripcion(desc);
        miArticulo.establecePrecioUnitario(precio);
        miArticulo.estableceStock(stockInicial);
        miArticulo.estableceIva(0.21); // IVA fijo según el enunciado
        
        // 3. Imprimir todos los datos para verificar
        System.out.println("\n--- DATOS DEL ARTICULO GUARDADOS ---");
        System.out.println("Descripcion: " + miArticulo.obtieneDescripcion());
        System.out.println("Precio Unitario: " + miArticulo.obtienePrecioUnitario() + " euros");
        System.out.println("Stock: " + miArticulo.obtieneUnidadesEnStock());
        System.out.println("IVA: " + (miArticulo.obtieneIva() * 100) + "%");
        System.out.println("------------------------------------");
        
        // 4. Realizar una venta
        miArticulo.vender(5);
        System.out.println("\nSe ha realizado una venta de 5 unidades.");
        
        // 5. Realizar una reposición
        miArticulo.reponer(10);
        System.out.println("Se ha realizado una reposicion de 10 unidades.");
        
        // 6. Volver a imprimir el stock actual
        System.out.println("El stock actual es: " + miArticulo.obtieneUnidadesEnStock() + " unidades.");
        
        // 7. Calcular y mostrar PVP y PVP con descuento
        double pvpNormal = miArticulo.calculaPvp();
        double pvpDescuento = miArticulo.calculaPvpConDescuento(15);
        
        System.out.println("\n--- CALCULO DE PRECIOS ---");
        System.out.println("El PVP del articulo es: " + pvpNormal + " euros");
        System.out.println("El PVP con un 15% de descuento es: " + pvpDescuento + " euros");
        System.out.println("--------------------------");
    }
}
