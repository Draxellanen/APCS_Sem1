/*
 *	Author:
 *  Date:
 * 	Collaborator:
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner input = new Scanner(System.in);
		String word = "Chicken Jockey";
		System.out.println("You want me to...");
		String guess = input.nextLine();
		if (guess.equals(word)) {
			System.out.println("first we mine... then we craft");
		}
		else {
			System.out.println("... fight the chicken?");
			guess = input.nextLine();
			if (guess.equals(word)) {
			System.out.println("first we mine... then we craft");
			}
			else {
				System.out.println("stupid");
			}
		}
		
	}
}
