/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sumof;

import java.util.Scanner;

/**
 *
 * @author lab_services_student
 */
public class SumOf {

   
         static {

    /**
     *
     * @param args
     */
    public static void main(String[] args){
        Scanner input;
        input = new Scanner (System.in);
        
        int number =0;
        int sum= 0;
        
        //continue asking for numbers untill a negative number is enterd 
        while (number >= 0){
            System.out.print("Enter a positive number (negative to stop):");
            number = input.nextInt();
            
            
            
                sum += number ;
           
        }
        
        System.out.println("the sum of all positive numbers is :" +  sum);
        
        input.close();
    }
}

    
    

