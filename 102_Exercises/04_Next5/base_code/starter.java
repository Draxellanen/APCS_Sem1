/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner input = new Scanner(System.in);
		System.out.println("Please insert a number: ");
		int num = input.nextInt();
		int counter = 0;
		for (int count = num + 1; counter < 5; count = count + 1) {
			System.out.print(count + ", ");
			counter = counter + 1;
		}
		System.out.println("");
		counter = 0;
		for (int count = 1; counter < 5; count = count + 1) {
			System.out.print((num * count) + ", ");
			counter = counter + 1;
		}
		System.out.println("");
		System.out.println(num/100);
		System.out.println(num/10);


	}
}
