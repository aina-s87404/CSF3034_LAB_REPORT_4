/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab.pkg4;

/**
 *
 * @author User
 */
import java.util.Scanner;
public class ACT1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        
        //get value
        System.out.println("enter num1: ");
        int num1= read.nextInt();
        System.out.println("enter num2: ");
        int num2= read.nextInt();
        
        //square value
        int sqr1= num1*num1;
        int sqr2= num2*num2;
        System.out.println("square of num1:" +sqr1);
        System.out.println("square of num2: " +sqr2);
        
        //calculate sum
        int sum= sqr1+sqr2;
        System.out.println("the sum of both square value: " +sum);
        
        //calculate difference
        int diff= sqr1-sqr2;
        System.out.println("the difference of both square value: "+diff);
        
        
        
        
        
                
                    
    }
    
}
