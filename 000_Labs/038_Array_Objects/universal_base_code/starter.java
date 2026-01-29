/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		Warrior[] WarriorArmy = new Warrior[100];
		for (int count = 0; count != 100; count += 1) {
			WarriorArmy[count] = new Warrior();
		}
		Wizard[] WizardArmy = new Wizard[100];
		for (int count = 0; count != 100; count += 1) {
			WizardArmy[count] = new Wizard();
		}
		boolean running = true;
		String winner = "";
		int WarriorNumber = 0;
		int WizardNumber = 0;
		int battles = 0;
		while (running == true) {
			WizardArmy[WizardNumber].attack(WarriorArmy[WarriorNumber]);
			if (WarriorArmy[WarriorNumber].isDead() == true) {
				WarriorNumber += 1;
				if (WarriorNumber == 100) {
				running = false;
				winner = "Wizards";
				break;
				}
			}
			WarriorArmy[WarriorNumber].attack(WizardArmy[WizardNumber]);
			if (WizardArmy[WizardNumber].isDead() == true) {
				WizardNumber += 1;
				if (WizardNumber == 100) {
				running = false;
				winner = "Warriors";
				break;
				}
			}
			battles += 1;
			
			
		}
		
		System.out.println("The Winner was the " + winner);
		System.out.println("There are " + (100 - WarriorNumber) + " Warriors left and " + (100 - WizardNumber) + " Wizards left");
		System.out.println("There were " + battles + " battles fought");

	}
}
