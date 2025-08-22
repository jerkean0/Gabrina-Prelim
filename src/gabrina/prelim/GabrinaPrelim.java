/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gabrina.prelim;

import java.util.Scanner;

/**
 *
 * @author PC 17
 */
public class GabrinaPrelim {

    private static double ammount;
    private static double rate;

    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      
      double  ammount;
      double  rate;
        
         System.out.print("Enter principal amount: ");
        ammount = sc.nextDouble();
        System.out.print("Enter annual interest rate (%): ");
        rate = sc.nextDouble();
        System.out.print("\n");
        
        float interest = (float)(ammount * rate) / 100;
        
        System.out.printf("Interest for one year: %.2f", interest);
              
      
    }
    
}
