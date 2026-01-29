/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Scanner input = new Scanner(System.in);
		System.out.println("Collect my number (1)");
		int num1 = input.nextInt();
		System.out.println("Collect my number (2), (Bigger then the first)");
		int num2 = input.nextInt();
		int WRONG = 0;
		while ((num1 >= num2) && (WRONG != 3)) {
			System.out.println("Pick a different number");
			num2 = input.nextInt();
			WRONG = WRONG + 1;
		}
		while ((num1 >= num2) && (WRONG >= 3)) {
			System.out.println("WRONG");
			num2 = input.nextInt();
		}
		int r1 = (int) (Math.random() * (num2 - num1) + (num1));
		int r2 = (int) (Math.random() * (num2 - num1) + (num1));
		int r3 = (int) (Math.random() * (num2 - num1) + (num1));
		int r4 = (int) (Math.random() * (num2 - num1) + (num1));
		int r5 = (int) (Math.random() * (num2 - num1) + (num1));
		System.out.println("Here are 5 numbers in that range: " + r1 + ", " + r2 + ", " + r3 + ", " + r4 + ", " + r5);
		
	}
}
