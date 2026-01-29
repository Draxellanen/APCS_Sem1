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
		int [] numarray = new int[10];
		numarray[0] = 9;
		numarray[1] = 8;
		numarray[2] = 7;
		numarray[3] = 6;
		numarray[4] = 5;
		numarray[5] = 4;
		numarray[6] = 3;
		numarray[7] = 2;
		numarray[8] = 1;
		numarray[9] = 0;
		boolean running = true;
		int count = 0;
		while (running == true) {
			System.out.println(numarray[count]);
			count += 1;
			if (count == numarray.length) {
				running = false;
			}
		}


		
	}
}
