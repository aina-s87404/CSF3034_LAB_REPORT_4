/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab.pkg4;

/**
 *
 * @author User
 */
import java.util.Scanner;
public class ACT6 {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        
        //get values
        System.out.println("enter value for x1: ");
        int x1 = read.nextInt();
        System.out.println("enter value for x2: ");
        int x2 = read.nextInt();
        System.out.println("enter value for x3: ");
        int x3 = read.nextInt();
        
        //calculate mean
        double mean = (x1+x2+x3)/3;
        System.out.println("mean: " +mean);
        
        //calculate variance
        double variance = ((x1+mean*mean) + (x2+mean*mean) +(x3+mean*mean))/3;
        System.out.println("variance: "  +variance);
        
        //calculate deviation
        double deviation = Math.sqrt(variance*variance);
        System.out.println("deviation: " + deviation);
        
    }
    
}
