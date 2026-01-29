/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		double num = 1;
		boolean running = true;
		while (running == true) {
			System.out.println(num);
			num = num * 2;
			if (num == Infinity) {
				running = false;
			}
		}
	}
	
}
