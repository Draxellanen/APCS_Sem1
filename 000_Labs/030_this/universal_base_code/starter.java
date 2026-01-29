/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static String randName(){
		int rand = (int)(Math.random()*7);
		
		switch(rand){
			case 0: return "Dopey"; 
			case 1: return "Bashful";
			case 2: return "Grumpy";
			case 3: return "Sleepy";
			case 4: return "Sneezy";
			case 5: return "Happy";
			case 6: return "Doc";
            default: return "Happy";
		}
		
		
		
	}

	public static void main(String args[]) {
		int age = (int)(Math.random()*7);
		PooleDwarf main = new PooleDwarf(randName(), age);
		PooleDwarf dwarf1 = new PooleDwarf(randName(), age);
		PooleDwarf dwarf2 = new PooleDwarf(randName(), age);
		PooleDwarf dwarf3 = new PooleDwarf(randName(), age);
		PooleDwarf dwarf4 = new PooleDwarf(randName(), age);
		PooleDwarf dwarf5 = new PooleDwarf(randName(), age);
		PooleDwarf dwarf6 = new PooleDwarf(randName(), age);
		int duplicates = 0;
		if (main.getName().equals(dwarf1.getName())) {
			duplicates += 1;
		}
		if (main.getName().equals(dwarf2.getName())) {
			duplicates += 1;
		}
		if (main.getName().equals(dwarf3.getName())) {
			duplicates += 1;
		}
		if (main.getName().equals(dwarf4.getName())) {
			duplicates += 1;
		}
		if (main.getName().equals(dwarf5.getName())) {
			duplicates += 1;
		}
		if (main.getName().equals(dwarf6.getName())) {
			duplicates += 1;
		}
		System.out.println(duplicates + " duplicates of the name " + main.getName());
		
	}
}
