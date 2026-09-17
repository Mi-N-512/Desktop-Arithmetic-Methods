/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package methodsstartlearn;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class MethodsStartlearn {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        	welcome();
		multiply(5, 100);
		multiply(2, 3);
		multiply(6, 8);
		divide(20, 5);
		divide(100, 10);
		divide(66, 11);
                String number1 = JOptionPane.showInputDialog("Enter number 1");
                int num1 = Integer.parseInt(number1);
                  String number2 = JOptionPane.showInputDialog("Enter number 1");
                int num2 = Integer.parseInt(number1);
                 multiply(num1,num2);
 
	}

	public static void welcome() {
		System.out.println("Welcome to our calculator!");
	}

	public static void multiply(int a, int b) {
		System.out.println(a * b);
	}

	public static void divide(int a, int b) {
		System.out.println(a / b);
	}
        
        
        
        
    }
    

