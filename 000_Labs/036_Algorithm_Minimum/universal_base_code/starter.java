/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		// Your code goes below here
		BaseClass test = new BaseClass();
		int [] numbers = new int[(int)(Math.random() * 149 + 52)];
        int count1 = 0;
        int count2 = 0;
        int currenthighest = 0;
        int currenthighestarray = 0;
        int count = 0;
        
        while (count != numbers.length) {
            numbers[count] = (int)(Math.random() *100);
            count += 1;
        }
        System.out.println("Maximum:");
        while (count1 != numbers.length) {
            if (numbers[count2] > currenthighest) {
                currenthighest = numbers[count2];
                currenthighestarray = count2;
            }
            count2 += 1;
            if (count2 == 100) {
                count1 += 1;
                count2 = 0;
                currenthighest = 0;
            }
        }
        System.out.println(numbers[currenthighestarray]);
        
        System.out.println("Minimum:");
        int currentlowest = 0;
        int currentlowestarray = 0;
        while (count1 != numbers.length) {
            if (numbers[count2] < currentlowest) {
                currentlowest = numbers[count2];
                currentlowestarray = count2;
            }
            count2 += 1;
            if (count2 == 100) {
                count1 += 1;
                count2 = 0;
                currentlowest = 0;
            }
        }
        System.out.println(numbers[currentlowestarray]);
		
		double num = 0;
		for (int counter = 0; counter != numbers.length; counter += 1) {
			num += numbers[counter];
		}
		num = num / numbers.length;
		System.out.println("Average:");
		System.out.println(num);
		System.out.println("Length:");
		System.out.println(numbers.length);
		System.out.println("The Numbers are:");
		for (int counter = 0; counter != numbers.length; counter += 1) {
			System.out.print(numbers[counter] + " ");
		}

		
		
	}
}
