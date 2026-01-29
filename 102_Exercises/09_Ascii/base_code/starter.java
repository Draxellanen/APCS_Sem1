/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner input = new Scanner(System.in);
		System.out.println("Choose between Animal, Object, or Face");
		String answer = input.nextLine();
		String black = "\u001B[30m";
		String reset = "\u001B[0m";
		
		if (answer.equals("Animal")) {
			System.out.println("  /\\          /\\  ");
			System.out.println(" //\\\\________//\\\\ ");
			System.out.println("/  __        __  \\ ");
			System.out.println("| |()|      |()| |");
			System.out.println("|       /\\       |");
			System.out.println(" \\   \\______/   / ");
			System.out.println("  \\____________/  ");
		}
		
		if (answer.equals("Object")) {
            System.out.println("  _______");
            System.out.println(black + "⁻" + reset + "/______/" + black +  "⁻" + reset + "|");
            System.out.println("|      | |");
            System.out.println("|  ()  | /");
            System.out.println("|______|/");
			
		}
		
		if (answer.equals("Face")) {
			System.out.println("   __________    ");
			System.out.println("  /          \\  ");
			System.out.println(" /  __    __  \\ ");
			System.out.println("|  /  \\  /  \\  |");
			System.out.println("|  \\__/  \\__/  |");
			System.out.println("|      /\\      |");
			System.out.println("|      ||      |");
			System.out.println("|     ____     |");
			System.out.println(" \\_          _/");
			System.out.println("   \\________/ ");
			
		}
	}
}
