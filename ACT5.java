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
public class ACT5 {
    public static void main(String[] args) {
        
        //get value for time and distance
        String distancestr = JOptionPane.showInputDialog(null, "enter distance value in meter");
        double distance = Double.parseDouble(distancestr);
        String hourstr= JOptionPane.showInputDialog(null, "enter time in hours");
        double hours = Double.parseDouble(hourstr);
        String minstr = JOptionPane.showInputDialog(null, "enter time in minutes");
        double min = Double.parseDouble(minstr);
        String secstr =JOptionPane.showInputDialog(null,"enter time in seconds");
        double sec = Double.parseDouble(secstr);
        
        //calculating total hours and seconds
        double totalH = hours + (min / 60.0) + (sec / 3600.0);
        double totalSec = (hours * 3600.0) + (min * 60.0) + sec;
        
        //calculate m/s,km/h,mph
        double mpersec = distance/totalSec;
        double kmperh= (distance/1000)/totalH;
        double mph= (distance/1609)/totalH;
        
        //display results
        JOptionPane.showMessageDialog(null,"m/s: " +mpersec+ "\nkm/h: " +kmperh+ "\nmph: " +mph );
        
        
    }
}
