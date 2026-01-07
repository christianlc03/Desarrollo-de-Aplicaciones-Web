/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.marca.futbol.jugadores;

/**
 *
 * @author Usuario25
 */
public class Futbolista {
    private String nombre, apellidos;
    private int numGoles;
    private double salario;
    private boolean lesionado;

    public Futbolista(String nombre, String apellidos) {
        this.nombre = nombre;
        this.apellidos = apellidos;
    }
    
    public Futbolista(){
        
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public int getNumGoles() {
        return numGoles;
    }

    public void setNumGoles(int numGoles) {
        this.numGoles = numGoles;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
//        if(salario > 0){
//            this.salario = salario;
//        }else{
//            System.out.println("No puedes darle un salario negativo");
//        }
          assert  salario > 0 : "No puedes darle un salario negativo";
          this.salario = salario;
    }

    public boolean isLesionado() {
        return lesionado;
    }

    public void setLesionado(boolean lesionado) {
        this.lesionado = lesionado;
    }
    
    public void marcaGol(){
//        if(!lesionado){
//            numGoles++;
//        }else{
//            System.out.println("Esta lesionado no puede");
//        }

          assert !lesionado : "Esta lesionado no puede";
          numGoles++;
    
    }
    
    public void marcaGol(int numGoles){
        if(lesionado){
            System.out.println("Esta lesionado no puede");
        }else if (numGoles <= 0){
            System.out.println("El numero de goles no puede ser 0 o menor que 0");
        }else{
            this.numGoles+=numGoles;
        }
    }
    
    public void golAnulado(){
//        if(numGoles > 0){
//         numGoles--;
//        }else{
//            System.out.println("No puedo anular ningun gol");
//        }
            
          assert numGoles > 0 : "No puedo anular ningun gol";
    }
    
    public void golAnulado(int nunmGoles){
//        if(this.numGoles < numGoles){
//            System.out.println("No se puede anular el gol");
//        }else if(numGoles <= 0){
//            System.out.println("El numero de goles anulados no puede ser 0 o menor que 0");
//        }else{
//            this.numGoles = this.numGoles - numGoles;
//        }

          assert (this.numGoles >= numGoles) : "No se puede anular el gol";
          this.numGoles = this.numGoles - numGoles;
    }
}
