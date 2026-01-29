/*
 *	Author:
 *  Date:
 * 	Collaborator(s): 
*/

import java.util.Scanner;
import java.util.Random;
import java.util.LinkedList;

class casino {
	public static void main(String args[]) {
		Scanner input = new Scanner(System.in);
		String black = "\u001B[30m";
		String reset = "\u001B[0m";
		int money = 100;
		int slot1 = 0;
		int slot2 = 0;
		int slot3 = 0;
		LinkedList<String> Item = new LinkedList<String>();
		
		// System.out.println("[BAR]|");
		// System.out.println("   7 |");
		// System.out.println("   💎| ");
		// // System.out.println("   7 |");
		// System.out.println("   🍒|");
		// // System.out.println("   7 |");
		// System.out.println("   🍋|");
		// // System.out.println("   7 |");
		// System.out.println("   |");
		// System.out.println("   7 |");
		// System.out.println("    |");
		// System.out.println("   7 |");
		
		
		
		Item.add("💩");
		Item.add("🔥");
		Item.add("💀");
		Item.add("✨");
		Item.add("⭐");
		Item.add("🎰");
		Item.add("7️");

		// System.out.println("|--------------|");
		// System.out.println("| ⭐ | ⭐ | ⭐|");
		// System.out.println("|------()------|");
		
		
		boolean running = true;
		
		while (running == true) {
			
			System.out.println("You have $" + money);
			System.out.println("Would you like to g\u0336a\u0336m\u0336b\u0336l\u0336e test?");
			String answer = input.nextLine();
			if (answer.equals("Yes") || answer.equals("yes") || answer.equals("Y") || answer.equals("y")) {
				System.out.println("How much would you like to g\u0336a\u0336m\u0336b\u0336l\u0336e test?");
				int bet = input.nextInt();
				input.nextLine();
				if (bet <= money) {
					slot1 = (int)(Math.random() * 7);
					int closechance = (int)(Math.random() * 100 + 1);
					slot2 = (int)(Math.random() * 7);
					slot3 = (int)(Math.random() * 7);
					if (slot1 == 6 && closechance >= 30) {
						slot2 = 6;
						if (slot3 == 6 && closechance < 90) {
							slot3 = (int)(Math.random() * 6);
						}
					}
					
					
					
					
					System.out.println("▪️_______________________▪️");
					System.out.println("▪️|▪️-----------------▪️|▪️");
					System.out.println("▪️|▪️" + Item.get(slot1) + "▪️|▪️" + Item.get(slot2) + "▪️|▪️" + Item.get(slot3)  + "▪️|▪️");
					System.out.println("▪️|-------(▪️▪▪️)-------|▪️");
					if ((slot1 == 6 && slot2 == 6) || (slot2 == 6 && slot3 == 6) || (slot3 == 6 && slot1 == 6)) {
						if (slot1 == 6 && slot2 == 6 && slot3 == 6) {
							System.out.println("JACKPOT!!!!!!!!");
							money = money + (bet * 10);
						}
						else {
							System.out.println("So close!");
							money = money - bet;
						}
					}
					else if (slot1 == slot2 && slot1 == slot3) {
						System.out.println("Big Win!");
						money = money + (bet * 3);
					}
					else if (slot1 == slot2 || slot2 == slot3 || slot1 == slot3) {
						System.out.println("Small win!");
						money = money + (bet * 2);
					}
					else {
					System.out.println("Aw dang it!");
					money = money - bet;
					}
				}
				
				
			}
			
			else if (answer.equals("No") || answer.equals("no") || answer.equals("N") || answer.equals("n")) {
				running = false;
			}
			
			if (money <= 0) {
				running = false;
			}
			
			
		}
		
		
		
		
		
	}
}
