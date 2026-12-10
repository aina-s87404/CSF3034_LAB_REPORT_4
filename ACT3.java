/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab.pkg4;

/**
 *
 * @author User
 */
import javax.swing.JOptionPane;
public class ACT3 {
        public static void main(String[] args) {
        // Read the 12-digit IC number string from the user
        String icNumber = JOptionPane.showInputDialog(null, "Enter 12-digit IC number:");

        if (icNumber != null && icNumber.length() >= 6) {
            // Using substring() to extract YY, MM, and DD parts
            String yyStr = icNumber.substring(0, 2);
            String mmStr = icNumber.substring(2, 4);
            String ddStr = icNumber.substring(4, 6);

            // Convert string parts to integers directly
            int year = Integer.parseInt(yyStr);
            int age = 2026 - (year+2000);
            
            
                        // Display output
            String outputMessage = "IC Number: " + icNumber +
                                   "\nCurrent Age: " + age + " years old";

            JOptionPane.showMessageDialog(null, outputMessage, "IC Information & Age Calculator", JOptionPane.INFORMATION_MESSAGE);
        }
        }
}

            
            
            
            
    


               
       

    

