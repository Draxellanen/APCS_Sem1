/*
 *	Author:  
 *  Date: 
*/

import java.util.*;
import java.util.Random;
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner input = new Scanner(System.in);
		/*
			Create a program that creates a crossword puzzle hiding 1 word given by the user!

			1. Take a word from the user
			2. Create a 2D String array with a size of 5 larger than the word size in both directions
			3. Choose what direction the word should hide in
				- Vertical, Horizontal, Diagonal
				- EXTRA: Choose if the word should hide forward or backwards
			4. For each letter in the word, hide it into a spot in the 2D array
				- This spot should be chosen randomly within the bounds of the 2D array
			5. Once the word is stored in the array, fill up the rest of the array
				- Note what value is stored in the String array and replacing non-filled values with random letters
				- Given the letters array, choose a random letter to populate it with
			6. Print out the crossword puzzle!
			7. Ask a friend to find the word!
		*/

		String[] letters = {
            "a","b","c","d","e","f","g","h","i","j",
            "k","l","m","n","o","p","q","r","s","t",
            "u","v","w","x","y","z"
        };
        String word = "";
        System.out.println("Insert a word");
        word = input.nextLine();
        String[][] board = new String[word.length() + 5][word.length() + 5];
        System.out.println("What direction to hide it in?");
        System.out.println("1. Vertical");
        System.out.println("2. Horizontal");
        System.out.println("3. Diagonal");
        int choice = input.nextInt();
        if (choice == 1) {
        	int r = (int)(Math.random() * board.length - word.length());
        	int c = (int)(Math.random() * board[0].length);
        	for (int num = 0; num < word.length(); num++) {
        		board[r+num][c] = word.substring(num, num+1);
        	}
        	
        }
        if (choice == 2) {
        	int r = (int)(Math.random() * board.length);
        	int c = (int)(Math.random() * board[0].length - word.length());
        	for (int num = 0; num < word.length(); num++) {
        		board[r][c+num] = word.substring(num, num+1);
        	}
        	
        }
        if (choice == 3) {
        	int r = (int)(Math.random() * board.length - word.length());
        	int c = (int)(Math.random() * board[0].length - word.length());
        	for (int num = 0; num < word.length(); num++) {
        		board[r+num][c+num] = word.substring(num, num+1);
        	}
        	
        }
        for (int r = 0; r < board.length; r++) {
			for (int c = 0; c < board[0].length; c++) {
        		if (board[r][c] == null) {
        			int letter = (int)(Math.random() * letters.length);
        			board[r][c] = letters[letter];
        		}
			}
        }
        
		for (int r = 0; r < board.length; r++) {
			for (int c = 0; c < board[0].length; c++) {
				System.out.print(board[r][c] + "  ");
			}
			System.out.println(" ");
		}
		
	}
}
