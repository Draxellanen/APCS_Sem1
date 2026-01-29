/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		BaseClass test = new BaseClass();
		String[] Lyrics = new String[10];
		Lyrics[0] = "Have you heard the word?";
		Lyrics[1] = "I thought everybody knew that the bird is the word.";
		Lyrics[2] = "Bird bird bird, b-bird's the word";
		Lyrics[3] = "A-well-a bird bird bird, bird is the word";
		Lyrics[4] = "A-well-a bird bird bird, well-a bird is the word";
		Lyrics[5] = "A-well-a bird bird bird, b-bird's the word";
		Lyrics[6] = "A-well-a bird bird bird, well-a bird is the word";
		Lyrics[7] = "A-well-a bird, bird, b-bird's the word";
		Lyrics[8] = "A-well-a bird bird bird, b-bird's the word";
		Lyrics[9] = "A-well-a bird bird bird, well-a bird is the word";
	
		boolean running = true;
		int count = 0;
		while (running == true) {
			System.out.println(Lyrics[count]);
			count += 1;
			if (count == Lyrics.length) {
				running = false;
			}
		}


		
	}
}
