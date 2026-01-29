/*
 *	Author:  
 *  Date: 
*/
import java.util.Scanner;
class starter {
	public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    ////////////////////////////////////
    // Variables and stuff
    int count = 1; 
    int ammount = 0;
    String name = "name";
    
    ////////////////////////////////////
    // Program
    System.out.println("What is your name?");
    name = sc.nextLine();
    System.out.println("How many times do you want me to say your name for some reason?");
    ammount = sc.nextInt();
    System.out.println("I will now say your name that many times I guess.");
    
    while(true)
    {
	System.out.println(name);
    if(count >= ammount)
    {
	break;
    }
    count = count + 1; 
    }
   
    
    
    

	}
}