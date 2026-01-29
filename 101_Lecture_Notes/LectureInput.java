/*
    Lecture note example - Input!!
*/
import java.util.Scanner;

class LectureInput{
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        double chipprice = 4.99;
        double sodaprice = 5.99;
        double knifeprice = 19.99;
        
        System.out.println("*You find a vending machine.*");
        System.out.println("🥔 Potato Chisps - $" + chipprice);
        System.out.println("🥤 Mystery Soda. - $" + sodaprice);
        System.out.println("🗡 Sharp Object. - $" + knifeprice);
        
        // System.out.println("What would you like to purchase?: ");
        // String input = sc.nextLine();
        System.out.println("How many Potato Chisps would you like?: ");
        int chips = sc.nextInt();
        System.out.println("How many Mystery Sodas would you like?: ");
        int sodas = sc.nextInt();
        System.out.println("How many Sharp Objects would you like?: ");
        int knives = sc.nextInt();
        
        System.out.println("How much would you like to tip?: ");
        double tip = sc.nextInt();
        
        double total = ((chips * chipprice) + (sodas * sodaprice) + (knives * knifeprice)) * (1 + (tip/100));
        System.out.println(chips + " Bag of Chisps: $" + (chips* chipprice));
        System.out.println(sodas + " Cans of Mystery Soda: $" + (sodas* sodaprice));
        System.out.println(knives + " Sharp Objects: $" + (knives* knifeprice));
        System.out.println(chips + " Bag of Chisps: $" + (chips* chipprice));
        System.out.println(tip + "% Tip");
        System.out.println("Please insert " + total);
        
        
        
	}
}
