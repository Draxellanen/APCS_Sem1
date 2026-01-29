/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;
import java.util.LinkedList;

class test1 {
	public static void main(String args[]) {
		Scanner input = new Scanner(System.in);
		
		/////////////////////////////////////////////////////////
		int selfX = 4;
		int selfY = 3;
		int y1 = 5 - selfY;
		int x1 = selfX -1;
		int x2 = 5 - selfX;
		int y2 = selfY - 1;
		boolean running = true;
		String blue = "\u001B[34m";
		String green = "\u001B[32m";
		String black = "\u001B[30m";
		String yellow = "\u001B[33m";
		String reset = "\u001B[0m";
		/////////////////////////////////////////////////////////
		
// 		/////////////////////////////////////////////////////////
		LinkedList<String> Row1 = new LinkedList<String>();
		Row1.add(green + "-- " + reset);
		Row1.add(green + "(- " + reset);
		Row1.add(green + "-0 " + reset);
		Row1.add(green + "-- " + reset);
		Row1.add(black + "[] " + reset);
		LinkedList<String> Row2 = new LinkedList<String>();
		Row2.add(green + "-/ " + reset);
		Row2.add(green + "'- " + reset);
		Row2.add(green + "-- " + reset);
		Row2.add(green + "-" " + reset);
		Row2.add(green + "-- " + reset);
		LinkedList<String> Row3 = new LinkedList<String>();
		Row3.add(green + "-/ " + reset);
		Row3.add(green + "a- " + reset);
		Row3.add(green + "-b " + reset);
		Row3.add(green + "c- " + reset);
		Row3.add(green + "-d " + reset);
		LinkedList<String> Row4 = new LinkedList<String>();
		Row4.add(green + "-- " + reset);
		Row4.add(green + "-d " + reset);
		Row4.add(green + "-- " + reset);
		Row4.add(green + "c- " + reset);
		Row4.add(green + "-- " + reset);
		LinkedList<String> Row5 = new LinkedList<String>();
		Row5.add(green + "-b " + reset);
		Row5.add(green + "a- " + reset);
		Row5.add(green + "-- " + reset);
		Row5.add(green + "-p " + reset);
		Row5.add(green + "-- " + reset);
		// LinkedList<String> Map = new LinkedList<String>();
		// Map.add(Row1);
		// Map.add(Row2);
		// Map.add(Row3);
		// Map.add(Row4);
		// Map.add(Row5);
		LinkedList[] Map = new LinkedList[6];
		Map[1] = Row1;
		Map[2] = Row2;
		Map[3] = Row3;
		Map[4] = Row4;
		Map[5] = Row5;
		/////////////////////////////////////////////////////////
		
		// System.out.println(Map[1]);
		// Map[].remove();
		// for (int x = 1; x < 6; x = x + 1) {
		// 	System.out.println(Map[x]);
		// }
		
		
		
		// for (int x = 1; x <= y1; x = x+1) {
		// 	System.out.println(Map[x]);
		// }
		for (int x = 1; x <= y1; x = x+1) {
			System.out.print(Map[x].get(0));
			System.out.print(Map[x].get(1));
			System.out.print(Map[x].get(2));
			System.out.print(Map[x].get(3));
			System.out.print(Map[x].get(4));
			System.out.println("");
		}
		int x = selfY;
		int y = 1;
		for (y = 1; y < x1; y = y+1) {
			System.out.print(Map[x].get(y-1));
		}
		// System.out.println(y);
		System.out.print(yellow + "{} " + reset);
		for (y =+ 3; y < 5; y = y+1) {
			System.out.print(Map[x].get(y));
		}
		System.out.println("");
		for (x = selfY+1; x < 6; x = x+1) {
			System.out.print(Map[x].get(0));
			System.out.print(Map[x].get(1));
			System.out.print(Map[x].get(2));
			System.out.print(Map[x].get(3));
			System.out.print(Map[x].get(4));
			System.out.println("");
		}
		
		
		// for (int y2 = selfY - 1; y2 > 0; y2--) {
        //     System.out.println("[] [] [] [] []");
        // }
		
		// for (int x = 1; x <= x1; x = x+1) {
		// 	System.out.println(Map[x]);
		// }
		// for (int x1 = selfX - 1; x1 > 0; x1--) {
  //           System.out.print("[] ");
  //      }
		
		
		
		
		
		/////////////////////////////////////////////////////////
	   // System.out.println(Row1);
	   // for (String x : Row1)  {
	   //     System.out.print(x);
	   // }
	   // System.out.println();
	   // for (String x : Row2)  {
	   //     System.out.print(x);
	   // }
	   // System.out.println();
	   // for (String x : Row3)  {
	   //     System.out.print(x);
	   // }
	   // System.out.println();
	   // for (String x : Row4)  {
	   //     System.out.print(x);
	   // }
	   // System.out.println();
	   // for (String x : Row5)  {
	   //     System.out.print(x);
	   // }
	   // System.out.println();
		
		
		
		
		
		
		
		
        // for (int y1 = 5 - selfY; y1 > 0; y1--) {
        //     System.out.println("[] [] [] [] []");
        // }
        // for (int x1 = selfX - 1; x1 > 0; x1--) {
        //     System.out.print("[] ");
        // }
        // System.out.print("{} ");
        // for (int x2 = 5 - selfX; x2 > 0; x2--) {
        //     System.out.print("[]");
        // }
        // System.out.println("");
        // for (int y2 = selfY - 1; y2 > 0; y2--) {
        //     System.out.println("[] [] [] [] []");
        // }
	}
}