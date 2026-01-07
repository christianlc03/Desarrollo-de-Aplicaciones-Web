/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.u2ejercicio_37;

/**
 *
 * @author Usuario25
 */
public class PruebaArraysPares {

    public static void main(String[] args) {
        int num[] = new int[500];
        int i;
        
        for (i = 0; i<num.length; i++){
            num[i] = (int) (Math.random()*1000+1);
        }
        
        for (i = 0; i<num.length; i++){
            if(num[i]%2==0 && num[i] >= 800){
                System.out.println(num[i]);
            }
        }
    }
}
