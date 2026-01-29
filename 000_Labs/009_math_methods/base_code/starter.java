/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Please insert the first number.");
		double num1 = sc.nextDouble();
		System.out.println("Please insert the second number.");
		double num2 = sc.nextDouble();
		System.out.println("Maximum = " + Math.max(num1,num2));
		System.out.println("Square Root = " + Math.sqrt(num2));
		System.out.println("Power = " + Math.pow(num1,num2));
		System.out.println("");
		
		
	}
}
