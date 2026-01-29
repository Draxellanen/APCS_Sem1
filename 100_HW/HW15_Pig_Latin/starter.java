/*
   * Author:
   * Date:
   * Collaborator(s):
*/
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Insert a sentence (caps sensitive cause im lazy)");
		String word = sc.nextLine();
		word = word + " ";
		System.out.println("That transltes to: ");
		int counter = 0;
		boolean running = true;
		while (running == true) {
			if (word.charAt(counter) == 'A' || word.charAt(counter) == 'E' || word.charAt(counter) == 'I' || word.charAt(counter) == 'O' || word.charAt(counter) == 'U') {
				counter++;
				if (word.charAt(counter) != 'a' || word.charAt(counter) != 'e' || word.charAt(counter) != 'i' || word.charAt(counter) != 'o' || word.charAt(counter) != 'u') {
					System.out.print(word.substring(1,word.indexOf(" ")) + word.charAt(0) + "ay ");
				}
				else {
					System.out.print(word + "way ");
				}
			}
			else {
				counter ++;
				if (word.charAt(counter) == 'a' || word.charAt(counter) == 'e' || word.charAt(counter) == 'i' || word.charAt(counter) == 'o' || word.charAt(counter) == 'u') {
					System.out.print(word.substring(1,word.indexOf(" ")) + word.charAt(0) + "ay ");
				}
				else {
					System.out.print(word.substring(2,word.indexOf(" ")) + word.charAt(0) + word.charAt(1) + "ay ");
				}
			}
			counter = 0;
			
			word = word.substring(word.indexOf(" ") + 1, word.length());
			if (word.indexOf(" ") == -1) {
				running = false;
			}
			
		}
		System.out.println("");
		
	//If a word starts with a consonant and a vowel, put the first letter of the word at the end of the word and add "ay." ...
	//If a word starts with two consonants move the two consonants to the end of the word and add "ay." ...
	//If a word starts with a vowel add the word "way" at the end of the word.
		System.out.println("In Pig Latin.");
	}
}
