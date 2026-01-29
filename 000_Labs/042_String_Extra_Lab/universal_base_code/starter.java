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
		System.out.println("Insert a sentence");
		String input = sc.nextLine();
		int num2 = 0;
		while (input.indexOf(" ") != -1) {
			System.out.print(input.substring(input.lastIndexOf(" "), input.length()));
			num2 = input.lastIndexOf(" ");
			input = input.substring(0,num2);
			
		}
		System.out.print(input);
		// System.out.println("Before: " + input);
		// System.out.print("After: ");
		// for (int num = input.length(); num >= 0; num--) {
		// 	if (input.charAt(num) == ' ') {
		// 		System.out.println(input.substring(num + 1, num2));
		// 		num2 = num;
		// 	}
		// 	else if (num == 0) {
		// 	System.out.println(input.substring(num,num2));
		// }
		// }
		
		// while (input2.indexOf(" ") != -1) {
		// 	while (input.indexOf(" ", num) != -1) {
		// 		num = input.indexOf(" ");
		// 		word = input.substring(num,input.length());
		// 		input = input.substring(0,num);
		// 		if (input.indexOf(" ") == -1) {
		// 			break;
		// 		}
		// 		else {
		// 		num2 = input.indexOf(" ");
		// 		}
		// 	}
		// 	num = 0;
		// 	num2 = 0;
		// 	System.out.print(word + " ");
		// 	input2 = input2.substring(num2,input2.length());
		// 	input = input2;
		// }
		
		


		
	}
}
