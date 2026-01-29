/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner input = new Scanner(System.in);
		System.out.println("Please insert the first number: ");
		int num1 = input.nextInt();
		System.out.println("Please insert the second number: ");
		int num2 = input.nextInt();
		if (num1 == num2) {
			System.out.println("Your numbers are equal");
		}
		if (num1 != num2) {
			System.out.println("Your numbers are different");
		}
		
		
		
	}
}
