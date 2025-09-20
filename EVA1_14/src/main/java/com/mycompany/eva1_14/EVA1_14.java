/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eva1_14;

import java.util.Scanner;

/**
 *
 * @author osman
 */
public class EVA1_14 {

    public static void main(String[] args) {
        Scanner captu = new Scanner(System.in);
        double califa;
        System.out.println("Captura la calificacion:");
        califa = captu.nextDouble();
        if(califa >=70){//solo para verdadero o falso
        System.out.println("FELICITACIONES, ACREDITASTE!!");}
        if (califa < 70){
        System.out.println("LASTIMA NO ACREDITASTE");}
        
        
        

    }
}