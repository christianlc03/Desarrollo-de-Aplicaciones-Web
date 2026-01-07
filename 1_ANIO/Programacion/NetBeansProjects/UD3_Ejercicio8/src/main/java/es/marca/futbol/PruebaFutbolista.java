/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.marca.futbol;

import es.marca.futbol.jugadores.Futbolista;
import java.util.Scanner;

/**
 *
 * @author Usuario25
 */
public class PruebaFutbolista {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Futbolista f = new Futbolista();
        
        int opcion;
        
        do{
            System.out.println("Introduce una opcion");
            System.out.println("0 - Salir");
            System.out.println("1 - Mostrar estado");
            System.out.println("2 - Marcar varios goles");
            System.out.println("3 - Anular varios goles");
            System.out.println("4 - Cambiar nombre y apellidos");
            System.out.println("5 - Cambiar salario");
            System.out.println("6 - Se lesiona");
            System.out.println("7 - Se recupera");
            
            opcion = sc.nextInt();
            
            
        }while (opcion!=0);
        
        switch(opcion){
            default :
                System.out.println("Numero no valido");
                break;
            case 0:
                System.out.println("Adios");
                break;
            case 1:
                //Mostrar estado
                mostrarEstado(f);
                break;
            case 2:
                //Marcar varios goles
                marcarVariosGoles(f);
                break;
            case 3:
                //Anular varios goles
                break;
            case 4:
                //Cambiar nombre y apellidos
                break;
            case 5:
                //Cambiar salario
                break;
            case 6:
                //Se lesiona
                break;
            case 7:
                //Se recupera
                break;
        }
    }
    
    public static void mostrarEstado(Futbolista f){
        System.out.println(f.getNombre() + " " + f.getApellidos() + " esta " + f.isLesionado() + " ha marcado " + f.getNumGoles() + " goles y gana " + f.getSalario() + " euros.");
    }
    
    public static void marcarVariosGoles(Futbolista f){
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime cuantos goles");
        f.marcaGol(sc.nextInt());
    }
    
    //public static void 
}
