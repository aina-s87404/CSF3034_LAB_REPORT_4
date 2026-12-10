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
public class ACT4 {
    
    public static void main(String[] args) {
       
        // Read string input from the user using JOptionPane
        String input = JOptionPane.showInputDialog(null, 
                "Enter a string (fully uppercase or fully lowercase):", 
                "Activity 4 - Case Converter", 
                JOptionPane.QUESTION_MESSAGE);
        
        // Check if user provided input and it is not empty
        if (input != null && !input.isEmpty()) {
            String convertedString = "";
            
            // Check the case of the first character (since input is fully uppercase or lowercase)
            char firstChar = input.charAt(0);
            
            if (Character.isLowerCase(firstChar)) {
                // If lowercase, convert to uppercase
                convertedString = input.toUpperCase();
            } else if (Character.isUpperCase(firstChar)) {
                // If uppercase, convert to lowercase
                convertedString = input.toLowerCase();
            } else {
                convertedString = input; // fallback if non-alphabetical
            }
            
            // Display the results using a message dialog
            JOptionPane.showMessageDialog(null, 
                    "Original String: " + input + "\nConverted String: " + convertedString, 
                    "Result", 
                    JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, 
                    "No input entered or operation canceled.", 
                    "Warning", 
                    JOptionPane.WARNING_MESSAGE);
        }
        
        
      
    }
}
