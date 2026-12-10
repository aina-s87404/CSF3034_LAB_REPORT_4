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
public class ACT2 {
    public static void main(String[] args) {
    
    
    String radiusStr = JOptionPane.showInputDialog(null, "enter radius");
    double radius = Double.parseDouble(radiusStr);
    double diameter = 2*radius;
    double circumference= 2*3.14159*radius;
    double area= 3.14159*(radius*radius);
    JOptionPane.showInternalMessageDialog(null,"diameter " +diameter);
    JOptionPane.showMessageDialog(null,"circumference " +circumference);
    JOptionPane.showInternalMessageDialog(null,"area " +area);
    
    
   
            
   }
}
