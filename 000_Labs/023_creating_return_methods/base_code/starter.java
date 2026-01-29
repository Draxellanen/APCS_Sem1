/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner input = new Scanner(System.in);
		System.out.println("Insert the first number");
		int x = input.nextInt();
		System.out.println("Insert the second number");
		int y = input.nextInt();
		System.out.println(pow(x,y));



		
	}
	
	public static int pow(int a, int b) {
		int count = 1;
		int num = a;
		
		while (count < b) {
			num = num * a;
			count = count + 1;
		}
		return num;
		
	}
}
