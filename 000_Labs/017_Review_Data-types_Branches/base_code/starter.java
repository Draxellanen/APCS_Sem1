/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Scanner input = new Scanner(System.in);
		String name;
		String title;
		String role;
		int points = 20;
		int Strength = 0;
		int Dexterity = 0;
		int Intelligence = 0;
		int Charisma = 0;
		System.out.println("What is your name?");
		name = input.nextLine();
		System.out.println("What is your title?");
		title = input.nextLine();
		System.out.println("What is your role?");
		role = input.nextLine();
		System.out.println("You have " + points + " points left.");
		System.out.println("How many points would you like to put into Strength?");
		Strength = input.nextInt();
		if (Strength <= points) {
			points = points - Strength;
		}
		else {
			System.out.println("Brokie");
		}
		System.out.println("You have " + points + " points left.");
		System.out.println("How many points would you like to put into Dexterity?");
		Dexterity = input.nextInt();
		if (Dexterity <= points) {
			points = points - Dexterity;
		}
		else {
			System.out.println("Brokie");
		}
		System.out.println("You have " + points + " points left.");
		System.out.println("How many points would you like to put into Intelligence?");
		Intelligence = input.nextInt();
		if (Intelligence <= points) {
			points = points - Intelligence;
		}
		else {
			System.out.println("Brokie");
		}
		System.out.println("You have " + points + " points left.");
		System.out.println("How many points would you like to put into Charisma?");
		Charisma = input.nextInt();
		if (Charisma <= points) {
			points = points - Charisma;
		}
		else {
			System.out.println("Brokie");
		}
		System.out.print("Your name is " + name);
		System.out.println(", The " + title);
		System.out.println("You are a " + role);
		System.out.println("You have " + Strength + " points in Strength");
		System.out.println("You have " + Dexterity + " points in Dexterity");
		System.out.println("You have " + Intelligence + " points in Intelligence");
		System.out.println("You have " + Charisma + " points in Charisma");
	}
}
