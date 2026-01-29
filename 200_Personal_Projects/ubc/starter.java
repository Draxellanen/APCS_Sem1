/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Scanner input = new Scanner(System.in);
		int selfX = 4;
		int selfY = 3;
		boolean running = true;
        for (int y1 = 5 - selfY; y1 > 0; y1--) {
            System.out.println("[] [] [] [] []");
        }
        for (int x1 = selfX - 1; x1 > 0; x1--) {
            System.out.print("[] ");
        }
        System.out.print("{} ");
        for (int x2 = 5 - selfX; x2 > 0; x2--) {
            System.out.print("[]");
        }
        System.out.println("");
        for (int y2 = selfY - 1; y2 > 0; y2--) {
            System.out.println("[] [] [] [] []");
        }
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
            if (answer.equals("Stop") || answer.equals("stop") || answer.equals("Quit") || answer.equals("quit") {
                running = false;
            }
            
            for (int y1 = 5 - selfY; y1 > 0; y1--) {
            System.out.println("[] [] [] [] []");
            }
            for (int x1 = selfX - 1; x1 > 0; x1--) {
                System.out.print("[] ");
            }
            System.out.print("{} ");
            for (int x2 = 5 - selfX; x2 > 0; x2--) {
                System.out.print("[] ");
            }
            System.out.println("");
            for (int y2 = selfY - 1; y2 > 0; y2--) {
            System.out.println("[] [] [] [] []");
            }
        }
	}
}
