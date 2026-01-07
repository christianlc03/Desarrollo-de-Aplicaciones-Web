package com.mycompany.pruebavg;

public class Runners {
    
    //VARIABLES
    
    public String espacio = " | ";
    public int runner1 = 1;
    public int runner2 = 1;
    public int runner3 = 1;
    public int Tlaps = 10;
    public int laps = 0;
    public int UIlaps = 10;
    
    //java.time
    
    //METODOS
    
    public void UpdateRace(){
        System.out.println("V" + UIlaps + ": " + runner1 + espacio + runner2 + espacio + runner3);
    }
    
    public void StartRace(){
        if (laps <= Tlaps){
            runner1 = RandomNumber();
            runner2 = RandomNumber();
            runner3 = RandomNumber();
        
            UpdateRace();
            laps++;
            UIlaps--;
            StartRace();
        }
        else
        {
            System.out.println("La carrera ya ha terminado");
            System.out.println("2");
        }
    }
    
    public int RandomNumber(){
        //generar un numero aleatorio en Java (del 1 al 10)
        int posicion = 0;
        int numeroAleatorio = (int) (Math.random() * 10) + 1;
        if (numeroAleatorio <= 5){
            posicion = 0;
        }
        else if (numeroAleatorio >= 6){
            posicion = 1;
        }
        return posicion;
    }
}
