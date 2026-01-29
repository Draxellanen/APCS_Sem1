/*
	Author:
	Date:
*/
import java.util.*;
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner input = new Scanner(System.in);
		String sentence = input.nextLine();
		boolean TurnUpper = false;
		String newword = "";
		for (int num = 0; num < sentence.length(); num += 1) {
			
			if (TurnUpper == true) {
				newword += sentence.substring(num,num+1).toUpperCase();
				TurnUpper = false;
			}
			else {
				newword += sentence.substring(num,num+1).toLowerCase();
				TurnUpper = true;
			}
			if (sentence.substring(num,num+1).equals(" ")) {
				TurnUpper = false;
			}
		}
		System.out.println(newword);

	}
}
