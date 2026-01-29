import java.util.*;
import java.io.*;

class starter {
	public static void main(String args[]) throws Exception {
		//Creating File instance to reference text file in Java
        File text = new File("./passwords.txt");			// This file must be in the same folder as your java/class files.
     
        //Creating Scanner instance to read File in Java
        Scanner numLines = new Scanner(text);			// Scanner for counting number of lines
        Scanner sc = new Scanner(text);					// New Scanner for taking in the lines.
     
	 	// Count number of lines in text file.
		int count = 0; 
        while(numLines.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
			numLines.nextLine();
            count++;
        }  
		
		String [] passwords = new String[count];		// This is the array you will be using.

        //Reading each line of the file using Scanner class
		int i = 0;
        while(sc.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
            String line = sc.nextLine();
            passwords[i] = line;
			i++;
        }  

		/* ----------------------------------------------------------------------------------------- */
		// Start here, use the array passwords
		int str1 = 0;
		    int str2 = 0;
		    int str3 = 0;
		for (i = 0; i < count; i++) {
		  //  for (int counter = 0; counter < passwords[i].length(); counter++) {
		        if (passwords[i].length() >= 8 && (passwords[i].contains("!") || passwords[i].contains("@") || passwords[i].contains("#") || passwords[i].contains("$") || passwords[i].contains("%") || passwords[i].contains("^") || passwords[i].contains("&") || passwords[i].contains("*"))) {
		            str3++;
		        }
		        else if (passwords[i].contains("!") || passwords[i].contains("@") || passwords[i].contains("#") || passwords[i].contains("$") || passwords[i].contains("%") || passwords[i].contains("^") || passwords[i].contains("&") || passwords[i].contains("*")) {
		            str2++;
		        }
		        else if (passwords[i].length() >= 8) {
		            str1++;
		        }
		       
		        //There are 3 strengths to passwords.
                //1. If a password has 8 or more characters.
                //2. If a password has any of the following symbols: ! @ # $ % ^ & *
                //3. If 1 and 2 are both in used.
		  //  }
		  
		    
		    
		}
 System.out.println("There are " + str1 + " passwords of strength 1");
		        System.out.println("There are " + str2 + " passwords of strength 2");
		        System.out.println("There are " + str3 + " passwords of strength 3");
		        System.out.println("There are " + (count - (str1 + str2 + str3)) + " passwords of strength 1");
		
	}
}
