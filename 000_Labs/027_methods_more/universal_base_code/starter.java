/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;
import java.util.Scanner;

class starter {

	public static void main(String args[]) {
		Scanner input = new Scanner(System.in);
		System.out.println("What information do we have to create your account?");
		System.out.println("1. None  2. Name  3. Name and Deposit");
		int info = input.nextInt();
		String name = "";
		int deposit = 0;
		BankAccount user = new BankAccount();
		if (info == 1) {
			user = new BankAccount();
		}
		
		else if (info == 2) {
			System.out.println("What is the name for the account?");
			name = input.nextLine();
			user = new BankAccount(name);
		}
		
		else if (info == 3) {
			System.out.println("What is the name for the account?");
			name = input.nextLine();
			System.out.println("What is the deposit for the account?");
			deposit = input.nextInt();
			user = new BankAccount(name, deposit);
		}
		
		user.PrintInfo();
		

		
	}
	
	
}
