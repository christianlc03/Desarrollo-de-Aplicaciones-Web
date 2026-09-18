/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ud2.ej1.menu;

/**El menu del instituto
 *
 * @author Christian
 */
public class JavaDoc {
    
    //VARIABLES
    
    /**
     * Estas son las variables de la clase
     */
    public String primerPlato;
    public String segundoPlato;
    public int calorias;
    public double precio;
    
    //METODOS
    
    /**
     * Este
     * @return 
     */
    public String getPrimerPlato(){
        String getPrimerPlato = primerPlato;
        return getPrimerPlato;
    }
    
    public String getSegundoPlato(){
        String getSegundoPlato = segundoPlato;
        return getSegundoPlato;
    }
    
    public int getCalorias(){
        int getCalorias = calorias;
        return getCalorias;
    }
    
    public double getPrecio(){
        double getPrecio = precio;
        return getPrecio;
    }
    
    public void setPrimerPlato(String plato1){
        primerPlato = plato1;
    }
    
    public void setSegundoPlato(String plato2){
        segundoPlato = plato2;
    }
    
    public void setCalorias(int cal){
        calorias = cal;
    }
    
    public void setPrecio(double nuevoPrecio){
        precio = nuevoPrecio;
    }
    
    public void imprimeMenu(){
        setPrimerPlato("Ensalada de la casa");
        setSegundoPlato("Solomillo al whisky");
        setCalorias(798);
        setPrecio(11.95);
        System.out.printf("%-22s%22S%n","PRIMER PLATO", "SEGUNDO PLATO");
        System.out.printf("%-22s%22s%n",primerPlato, segundoPlato);
        System.out.printf("%s%n","----------------------------------------");
        System.out.printf("%-22ss%22s%n","CALORÍAS", "PRECIO");
        System.out.printf("%-22s%22s%n",calorias, precio + "€");
    }
}
