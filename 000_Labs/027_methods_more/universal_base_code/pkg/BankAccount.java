/*
 *	Author:  
 *  Date: 
*/

package pkg;
import java.util.*;

public class BankAccount {
	// -------GLOBAL VARIABLES-------
	String name;
	int balance;
	
	// -------CONSTRUCTORS-------
	public BankAccount() {
		name = "Bob";
		balance = 0;
	}
	
	public BankAccount(String a) {
		name = a;
		balance = 0;
	}
	
	public BankAccount(String a, int b) {
		name = a;
		balance = b;
	}

	// -------METHODS-------
	public int CheckBalance() {
		return balance;
	}
	
	public void PrintInfo() {
		System.out.println("-----------------------------");
		System.out.println("Account name: " + name);
		System.out.println("Account balance: " + CheckBalance());
		System.out.println("-----------------------------");
	}
	
	
}