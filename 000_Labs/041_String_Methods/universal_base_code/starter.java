/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("What is your first and last name? (First, Last)");
		String name = sc.nextLine();
		System.out.println("Your last name is " + name.substring(name.indexOf(" ")));


		
	}
}
