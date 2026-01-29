/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;
import java.util.LinkedList;

class thing {
	public static void main(String args[]) {
		Scanner input = new Scanner(System.in);
		
		/////////////////////////////////////////////////////////
		map test = new map();
		int selfX = 3;
		int selfY = 2;
		boolean running = true;
		/////////////////////////////////////////////////////////
		test.PrintMap(selfX,selfY);
		
		while (running == true) {
            System.out.println("What direction do you want to move in?");
            String answer = input.nextLine();
            if (answer.equals("Up") || answer.equals("up")) {
            	selfY = selfY + 1;
            	if (selfY > 5) {
            		selfY = selfY - 1;
            	}
            } 
            if (answer.equals("Down") || answer.equals("down")) {
            	selfY = selfY - 1;
            	if (selfY < 1) {
            		selfY = selfY + 1;
            	}
            }
            if (answer.equals("Left") || answer.equals("left")) {
            	selfX = selfX - 1;
            	if (selfX < 1) {
            		selfX = selfX + 1;
            	}
            }
            if (answer.equals("Right") || answer.equals("right")) {
            	selfX = selfX + 1;
            	if (selfX > 5) {
            		selfX = selfX - 1;
            	}
            }
            if (answer.equals("Stop") || answer.equals("stop") || answer.equals("Quit") || answer.equals("quit")) {
                running = false;
            }
            test.PrintMap(selfX,selfY);
		
		}
	}
}