/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eva1_14_if_votar;

import java.util.Scanner;

/**
 *
 * @author ALEJANDRO JAQUEZ
 */
public class EVA1_14_IF_VOTAR {

    public static void main(String[] args) {
      
   
        //Declaración de variables
        Scanner input = new Scanner(System.in);
        int año;
        int edad;
        //Captura
        System.out.println("Introduse tu año de nacimiento: ");
        año = input.nextInt();
        
        
     
        if(año >= 2007){
            
            System.out.println("si puedes votar");
        }else{
            System.out.println("No puedes votar");
        }
    }
}
