/*
 *	Author:
 *  Date:
*/
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		int [] array1 = new int[1000];
		int count = 0;
		int num = 3;
		while (count != array1.length) {
			array1[count] = num;
			count += 1;
			num += 3;
		}
		count = 0;
		while (count != array1.length) {
			System.out.println(array1[count]);
			count += 1;
		}
		int [] array2 = new int[1000];
		count = 0;
		num = 1000;
		while (count != array2.length) {
			array2[count] = num;
			count += 1;
			num -= 1;
		}
		count = 0;
		while (count != array2.length) {
			System.out.println(array2[count]);
			count += 1;
		}
		 
	}
}
