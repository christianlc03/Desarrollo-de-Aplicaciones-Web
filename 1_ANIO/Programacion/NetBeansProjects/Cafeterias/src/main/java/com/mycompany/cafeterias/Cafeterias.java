package com.mycompany.cafeterias;

import java.util.Scanner;

public class Cafeterias {

    public static void main(String[] args) {
        EquipoBaristas b1 = ("Ana Lopez", 34, 1550);
        EquipoBaristas b2 = ("Diego Ramos", 27, 1400);
        EquipoBaristas b3 = ("Lucia Perez", 30, 1600);
        EquipoBaristas b4 = ("Marcos Vidal", 22);
        
        EquipoBaristas team = new EquipoBaristas();
        
        Scanner sc = new Scanner(System.in);
        int opcion;
        do{
            System.out.println("Menú opciones");
            System.out.println("0. Salir");
            System.out.println("1. Mostrar información del equipo");
            System.out.println("2. Mostrar coste mensual del equipo");
            System.out.println("3. Mostrar el nombre y apellidos del jefe de turno");
            System.out.println("4. Cambiar el jefe de turno");
            opcion = sc.nextInt();
            
            switch(opcion){
                case 0 ->
                    break;
                    
                case 1 -> 
                    System.out.println(team.getInfoEquipo());
                    break;
                    
                case 2 -> 
                    System.out.println("El coste mensual del equipo es de "+team.getCosteMensual());
                    break;
                
                case 3 -> 
                    System.out.println("El jefe del turno actual es: "+b1.getNombre()+", "+b1.getApellidos());
                    break;
                    
                case 4 -> 
                    System.out.println("El nuevo jefe es: "+team.cambiaJefeTurno());
                    break;
            }
        }
    } while (case != 0);
}
