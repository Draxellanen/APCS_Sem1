/*
 *	Author:
 *  Date:
*/

import java.util.Scanner;

class starter {
	
	public static void main(String args[]) {
		Scanner input = new Scanner(System.in);
		System.out.println("Please input a number to check all primes up to.");
		int num = input.nextInt();
		printPrimes(num);
		
		
	}
	
	public static boolean checkPrime(int a) {
		int b = a - 1;
		while (b > 1) {
			if (a%b == 0) {
				return false;
			}
			b -= 1;
		}
		return true;
	}
	
	public static void printPrimes(int a) {
		int b = a ;
		int count = 0;
		int total = 0;
		while (b > 1) {
			int c = b - 1;
			while (c > 1) {
				if (b%c != 0) {
					count += 1;
				}
				c -= 1;
				total += 1;
			}
			if (count == total) {
				System.out.println(b);
			}
			count = 0;
			total = 0;
			b -= 1;
		}
	}
	


}
