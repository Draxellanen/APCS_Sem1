/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Scanner input = new Scanner(System.in);
		int number = 438;
		System.out.println("Guess my number, 1-1000");
		int guess = input.nextInt();
		if (guess > number) {
			System.out.println("Too high");
		}
		else if (number > guess) {
			System.out.println("Too low");
		}
		else if (guess == number) {
			System.out.println("You got it!");
		}
		else {
			System.out.println("what did you do");
		}
	}
}
