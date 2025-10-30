/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pagereplacementdemo;

import java.util.Scanner;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

import pagereplacementdemo.PageReplacementGUI;
/**
 *
 * @author Elyse Dela Cruz
 */
public class PageReplacementDemo extends JFrame{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
       SwingUtilities.invokeLater(()->{
       new Greet().setVisible(true);
       });
        
    }
    }
    

