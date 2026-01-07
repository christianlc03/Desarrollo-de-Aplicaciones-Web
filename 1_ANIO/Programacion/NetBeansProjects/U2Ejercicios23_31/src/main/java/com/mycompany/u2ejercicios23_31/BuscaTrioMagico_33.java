/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.u2ejercicios23_31;

/**
 *
 * @author Usuario25
 */
public class BuscaTrioMagico_33 {
    public static void main(String[] args) {
        for (int x = 0; x <= 9; x++){
            for(int y = 1; y <= 9; y++){
                for(int z = 0; z <= 9; z++){
                    if(x % 2 == 0 && y % 2 == 1 && z % 2 == 0 && x+y+z > 10 && x*y*z < 90){
                        System.out.println("El numero magico es " + x + "" + y + "" + z);
                    }
                }
            }
        }
    }
}
