/*
 *	Author:
 *  Date:
*/

import java.util.*;
import java.io.*;

class starter {
	public static void main(String args[]) throws FileNotFoundException {
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter the file name of one of the text files in the \'books\' folder: (Ex: test.txt)");
		String textFile = sc.nextLine();		// This is one of the files in the 'books' folder. It MUST exist.
		String[] arr = fillArray(textFile);		// Uses the fillArray method that has been built below. This fills the array 'arr' with each word individually in the text file.
		System.out.println();
		


		/*
			The only time you should use Scanner with (System.in) is within the 'main' method.
			At no point should any other method use Scanner(System.in)
		*/
		while(true){
			System.out.println("What action would you like to take?");
			System.out.println("1. Check text file (file)");
			System.out.println("2. Print the text given (print)");
			System.out.println("3. Print the text backwards (printBack)");
			System.out.println("4. Print a certain number of words (printNum)");
			System.out.println("5. Change the text file (change)");
			System.out.println("6. Check the number of words in a text (check)");
			System.out.println("7. Most common word (common)");
			String choice = sc.nextLine();
			System.out.println();
			if (choice.equals("file")) {
				System.out.println(textFile);
			}
			if (choice.equals("print")) {
				printsArray(arr);
			}
			if (choice.equals("printBack")) {
				printsArrayBack(arr);
			}
			if (choice.equals("printNum")) {
				System.out.println("Please insert a number.");
				int number = sc.nextInt();
				printsNumber(arr, number);
			}
			if (choice.equals("change")) {
				System.out.println("Please enter the file name of one of the text files in the \'books\' folder: (Ex: test.txt)");
				textFile = sc.nextLine();
				arr = fillArray(textFile);	
			}
			if (choice.equals("check")) {
				System.out.println("The most common word is " + mostCommon(arr));
			}
			if (choice.equals("common")) {
				System.out.println("The most common word is " + mostCommon(arr));	
			}
			System.out.println("----------");
		}
	}


	/* ---------------------------------------------------------------------------------------
		The printsArray method prints the entire array given.
	*/
	public static void printsArray(String[] arr){
		for (int count = 0; count < arr.length; count += 1) {
			System.out.print(arr[count] + " ");
		}
		System.out.println("");
	}


	/* ---------------------------------------------------------------------------------------
		The printsArrayBack method prints the entire array given in opposite order.
	*/
	public static void printsArrayBack(String[] arr){
		for (int count = arr.length; count != 0; count -= 1) {
			System.out.print(arr[count - 1] + " ");
		}
		System.out.println("");
	}


	/* ---------------------------------------------------------------------------------------
		The printsNumber method prints "num" words out of the entire given array.
		If the number is larger than the number of words in the array, it tells the user too large and to try again.
			This should immediately end the method.
	*/
	public static void printsNumber(String[] arr, int num){
		if (num > arr.length) {
			System.out.println("That number is too large, try again");
			return;
		}
		else {
			for (int count = 0; count != num; count += 1) {
				System.out.print(arr[count] + " ");
			}
			System.out.println("");
		}
	}


	/* ---------------------------------------------------------------------------------------
		The checksArray method checks the given array for a given String.
		It counts the number of occurences that the given String shows up.
		The count is returned to the call.
	*/
	public static int checksArray(String[] arr, String check){
		int tempindex = 0;
		int index = 0;
		int num = 0;
		for (int count = 0; count != arr.length; count += 1) {
			if (check.equals(arr[count])) {
				num += 1;
			}
		}
		return num;
	}


	/* ---------------------------------------------------------------------------------------
		The mostCommon method finds the most common word in the given array.
		It returns the String of the most common word.
		This is a harder method but is doable!
		Do this one last!
	*/
	public static String mostCommon(String[] arr){
		String currenthighestword = "";
		int highestwordcount = 0;
		int wordcount = 0;
		for (int count = 0; count != arr.length; count += 1) {
			for (int count2 = 0; count2 != arr.length; count2 +=1) {
				if (arr[count].equals(arr[count2])) {
					wordcount += 1;
				}
			}
			if (wordcount > highestwordcount) {
				highestwordcount = wordcount;
				currenthighestword = arr[count];
			}
			wordcount = 0;
		}
		return currenthighestword;	// Dummy value, delete when needed.
	}




	// ---------------------------------------------------------------------------------------
	/*
		The fillArray method returns an array filled of all of the words in a given text file (String).
		Each word is slotted into its own index in the array.
		The array length is the number of words in the text file.
		A precondition is that "String args" must be a valid .txt file stored in the "books" folder.
	*/
	public static String[] fillArray(String arg) throws FileNotFoundException {
		File text = new File("./books/" + arg);
		Scanner sc = new Scanner(text);
		int lineNumber = 0;
		while(sc.hasNext()){
			sc.next();
			lineNumber++;
		}

		String[] arr = new String[lineNumber];
		sc = new Scanner(text);
		for(int i = 0; i < lineNumber; i++){
			arr[i] = sc.next();
        }
		return arr;
	}

}
