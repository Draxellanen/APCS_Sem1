/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;
import java.util.LinkedList;
// import map.*;

class test {
	public static void main(String args[]) {
		Scanner input = new Scanner(System.in);
		
		/////////////////////////////////////////////////////////
		int selfX = 3;
		int selfY = 2;
		int y1 = 5 - selfY;
		int x1 = selfX -1;
		int x2 = 5 - selfX;
		int y2 = selfY - 1;
		boolean running = true;
		String blue = "\u001B[34m";
		String green = "\u001B[32m";
		String brightgreen = "\u001B[92m";
		String black = "\u001B[30m";
		String yellow = "\u001B[33m";
		String brown = "\u001B[38;5;94m";
		String brightyellow = "\u001B[93m";
		String reset = "\u001B[0m";
		String greenbg = "\u001B[42m";
		String brightgreenbg = "\u001B[102m";
		String yellowbg = "\u001B[103m";
		String bluebg = "\u001B[44m";
		String bgreset = "\u001B[0m";
		/////////////////////////////////////////////////////////
		
// 		/////////////////////////////////////////////////////////
		LinkedList<String> Row1 = new LinkedList<String>();
		Row1.add(brightgreen + greenbg + "1- " +  bgreset + reset);
		Row1.add(brightgreen + greenbg + "(- " + bgreset + reset);
		Row1.add(brightgreen + greenbg + "-0 " + bgreset + reset);
		Row1.add(brightgreen + greenbg + "-- " + bgreset + reset);
		Row1.add(brightyellow + yellowbg + "/" + reset + bgreset + bluebg + "  " + bgreset);
		LinkedList<String> Row2 = new LinkedList<String>();
		Row2.add(brightgreen + greenbg + "2/ " + bgreset + reset);
		Row2.add(brightgreen +  greenbg + "'- " + reset);
		Row2.add(brightgreen + greenbg + "-- " + reset);
		Row2.add(brightgreen + greenbg + "-[ " + reset);
		Row2.add(brown + yellowbg + "=" + bgreset + brown + bluebg + "= " + reset + bgreset);
		LinkedList<String> Row3 = new LinkedList<String>();
		Row3.add(brightgreen + greenbg + "3/ " + reset);
		Row3.add(brightgreen + greenbg + "a- " + reset);
		Row3.add(brightgreen + greenbg + "-b " + reset);
		Row3.add(brightgreen + greenbg + "c- " + reset);
		Row3.add(brightyellow + yellowbg + "\\" + reset + bgreset + bluebg + "  " + bgreset);
		LinkedList<String> Row4 = new LinkedList<String>();
		Row4.add(brightgreen + greenbg + "4- " + reset);
		Row4.add(brightgreen + greenbg + "-d " + reset);
		Row4.add(brightgreen + greenbg + "-- " + reset);
		Row4.add(brightgreen + greenbg + "c- " + reset);
		Row4.add(brightyellow + yellowbg + "-|" + reset + bgreset + bluebg + " " + bgreset);
		LinkedList<String> Row5 = new LinkedList<String>();
		Row5.add(brightgreen + greenbg + "5b " + reset);
		Row5.add(brightgreen + greenbg + "a- " + reset);
		Row5.add(brightgreen + greenbg + "-- " + reset);
		Row5.add(brightgreen + greenbg + "-p " + reset);
		Row5.add(brightyellow + yellowbg + "-\\" + reset + bgreset + bluebg + " " + bgreset);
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
		// -- -- -- -- /
		// -- -- -- -- ==
		// -- -- -- -- \
		// -- -- -- -- -|
		// -- -- -- -- -\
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
		int playerrow = 0;
		if (selfY == 1) {
			playerrow = 5;
		}
		if (selfY == 2) {
			playerrow = 4;
		}
		if (selfY == 3) {
			playerrow = 3;
		}
		if (selfY == 4) {
			playerrow = 2;
		}
		if (selfY == 5) {
			playerrow = 1;
		}
		// int x = selfY;
		// int y = 1;
		for (int x = 1; x <= x1; x=x+1) {
			System.out.print(Map[playerrow].get(x-1));
		}
		String playerbg = "none";
		String playerbg2 = "none";
		String playerbg3 = "\u001B[42m";
		if (selfX == 1) {
			if (selfY == 1) {
				playerbg = "\u001B[42m";
				playerbg2 = "\u001B[42m";
			}
			if (selfY == 2) {
				playerbg = "\u001B[42m";
				playerbg2 = "\u001B[42m";
			}
			if (selfY == 3) {
				playerbg = "\u001B[42m";
				playerbg2 = "\u001B[42m";
			}
			if (selfY == 4) {
				playerbg = "\u001B[42m";
				playerbg2 = "\u001B[42m";
			}
			if (selfY == 5) {
				playerbg = "\u001B[42m";
				playerbg2 = "\u001B[42m";
			}
		}
		if (selfX == 2) {
			if (selfY == 1) {
				playerbg = "\u001B[42m";
				playerbg2 = "\u001B[42m";
			}
			if (selfY == 2) {
				playerbg = "\u001B[42m";
				playerbg2 = "\u001B[42m";
			}
			if (selfY == 3) {
				playerbg = "\u001B[42m";
				playerbg2 = "\u001B[42m";
			}
			if (selfY == 4) {
				playerbg = "\u001B[42m";
				playerbg2 = "\u001B[42m";
			}
			if (selfY == 5) {
				playerbg = "\u001B[42m";
				playerbg2 = "\u001B[42m";
			}
		}
		if (selfX == 3) {
			if (selfY == 1) {
				playerbg = "\u001B[42m";
				playerbg2 = "\u001B[42m";
			}
			if (selfY == 2) {
				playerbg = "\u001B[42m";
				playerbg2 = "\u001B[42m";
			}
			if (selfY == 3) {
				playerbg = "\u001B[42m";
				playerbg2 = "\u001B[42m";
			}
			if (selfY == 4) {
				playerbg = "\u001B[42m";
				playerbg2 = "\u001B[42m";
			}
			if (selfY == 5) {
				playerbg = "\u001B[42m";
				playerbg2 = "\u001B[42m";
			}
		}
		if (selfX == 4) {
			if (selfY == 1) {
				playerbg = "\u001B[42m";
				playerbg2 = "\u001B[42m";
			}
			if (selfY == 2) {
				playerbg = "\u001B[42m";
				playerbg2 = "\u001B[42m";
			}
			if (selfY == 3) {
				playerbg = "\u001B[42m";
				playerbg2 = "\u001B[42m";
			}
			if (selfY == 4) {
				playerbg = "\u001B[42m";
				playerbg2 = "\u001B[42m";
			}
			if (selfY == 5) {
				playerbg = "\u001B[42m";
				playerbg2 = "\u001B[42m";
			}
		}
		if (selfX == 5) {
			if (selfY == 1) {
				playerbg = "\u001B[103m";
				playerbg2 = "\u001B[103m";
				playerbg3 = "\u001B[44m";
			}
			if (selfY == 2) {
				playerbg = "\u001B[103m";
				playerbg2 = "\u001B[103m";
				playerbg3 = "\u001B[44m";
			}
			if (selfY == 3) {
				playerbg = "\u001B[103m";
				playerbg2 = "\u001B[44m";
				playerbg3 = "\u001B[44m";
			}
			if (selfY == 4) {
				playerbg = "\u001B[103m";
				playerbg2 = "\u001B[44m";
				playerbg3 = "\u001B[44m";
			}
			if (selfY == 5) {
				playerbg = "\u001B[103m";
				playerbg2 = "\u001B[44m";
				playerbg3 = "\u001B[44m";
			}
			}
		System.out.print(black + playerbg + "{" + reset + black + playerbg2 + "}" + reset + playerbg3 + " " + reset);
		for (int x = selfX+1; x <= 5; x = x+1) {
			System.out.print(Map[playerrow].get(x-1));
		}
		System.out.println("");
		int row = 0;
		if (selfY == 1) {
			row = 0;
		}
		if (selfY == 2) {
			row = 5;
		}
		if (selfY == 3) {
			row = 4;
		}
		if (selfY == 4) {
			row = 3;
		}
		if (selfY == 5) {
			row = 2;
		}
		for (int x = selfY-1; x > 0; x = x -1) {
			System.out.print(Map[row].get(0));
			System.out.print(Map[row].get(1));
			System.out.print(Map[row].get(2));
			System.out.print(Map[row].get(3));
			System.out.print(Map[row].get(4));
			row = row + 1;
			System.out.println("");
		}
		System.out.println("");
		
		while (running == true) {
            System.out.println("What direction do you want to move in?");
            String answer = input.nextLine();
            if (answer.equals("Up") || answer.equals("up")) {
            	selfY = selfY + 1;
            	if (selfY > 5) {
            		selfY = selfY - 1;
            	}
            } 
            if (answer.equals("Down") || answer.equals("down")) {
            	selfY = selfY - 1;
            	if (selfY < 1) {
            		selfY = selfY + 1;
            	}
            }
            if (answer.equals("Left") || answer.equals("left")) {
            	selfX = selfX - 1;
            	if (selfX < 1) {
            		selfX = selfX + 1;
            	}
            }
            if (answer.equals("Right") || answer.equals("right")) {
            	selfX = selfX + 1;
            	if (selfX > 5) {
            		selfX = selfX - 1;
            	}
            }
            if (answer.equals("Stop") || answer.equals("stop") || answer.equals("Quit") || answer.equals("quit")) {
                running = false;
            }
            y1 = 5 - selfY;
			x1 = selfX -1;
			x2 = 5 - selfX;
			y2 = selfY - 1;
            
            for (int x = 1; x <= y1; x = x+1) {
			System.out.print(Map[x].get(0));
			System.out.print(Map[x].get(1));
			System.out.print(Map[x].get(2));
			System.out.print(Map[x].get(3));
			System.out.print(Map[x].get(4));
			System.out.println("");
			}
			playerrow = 0;
			if (selfY == 1) {
				playerrow = 5;
			}
			if (selfY == 2) {
				playerrow = 4;
			}
			if (selfY == 3) {
				playerrow = 3;
			}
			if (selfY == 4) {
				playerrow = 2;
			}
			if (selfY == 5) {
				playerrow = 1;
			}
			// int x = selfY;
			// int y = 1;
			for (int x = 1; x <= x1; x=x+1) {
				System.out.print(Map[playerrow].get(x-1));
			}
			playerbg3 = "\u001B[42m";
			if (selfX == 1) {
				if (selfY == 1) {
					playerbg = "\u001B[42m";
					playerbg2 = "\u001B[42m";
				}
				if (selfY == 2) {
					playerbg = "\u001B[42m";
					playerbg2 = "\u001B[42m";
				}
				if (selfY == 3) {
					playerbg = "\u001B[42m";
					playerbg2 = "\u001B[42m";
				}
				if (selfY == 4) {
					playerbg = "\u001B[42m";
					playerbg2 = "\u001B[42m";
				}
				if (selfY == 5) {
					playerbg = "\u001B[42m";
					playerbg2 = "\u001B[42m";
				}
			}
			if (selfX == 2) {
				if (selfY == 1) {
					playerbg = "\u001B[42m";
					playerbg2 = "\u001B[42m";
				}
				if (selfY == 2) {
					playerbg = "\u001B[42m";
					playerbg2 = "\u001B[42m";
				}
				if (selfY == 3) {
					playerbg = "\u001B[42m";
					playerbg2 = "\u001B[42m";
				}
				if (selfY == 4) {
					playerbg = "\u001B[42m";
					playerbg2 = "\u001B[42m";
				}
				if (selfY == 5) {
					playerbg = "\u001B[42m";
					playerbg2 = "\u001B[42m";
				}
			}
			if (selfX == 3) {
				if (selfY == 1) {
					playerbg = "\u001B[42m";
					playerbg2 = "\u001B[42m";
				}
				if (selfY == 2) {
					playerbg = "\u001B[42m";
					playerbg2 = "\u001B[42m";
				}
				if (selfY == 3) {
					playerbg = "\u001B[42m";
					playerbg2 = "\u001B[42m";
				}
				if (selfY == 4) {
					playerbg = "\u001B[42m";
					playerbg2 = "\u001B[42m";
				}
				if (selfY == 5) {
					playerbg = "\u001B[42m";
					playerbg2 = "\u001B[42m";
				}
			}
			if (selfX == 4) {
				if (selfY == 1) {
					playerbg = "\u001B[42m";
					playerbg2 = "\u001B[42m";
				}
				if (selfY == 2) {
					playerbg = "\u001B[42m";
					playerbg2 = "\u001B[42m";
				}
				if (selfY == 3) {
					playerbg = "\u001B[42m";
					playerbg2 = "\u001B[42m";
				}
				if (selfY == 4) {
					playerbg = "\u001B[42m";
					playerbg2 = "\u001B[42m";
				}
				if (selfY == 5) {
					playerbg = "\u001B[42m";
					playerbg2 = "\u001B[42m";
				}
			}
			if (selfX == 5) {
				if (selfY == 1) {
					playerbg = "\u001B[103m";
					playerbg2 = "\u001B[103m";
					playerbg3 = "\u001B[44m";
				}
				if (selfY == 2) {
					playerbg = "\u001B[103m";
					playerbg2 = "\u001B[103m";
					playerbg3 = "\u001B[44m";
				}
				if (selfY == 3) {
					playerbg = "\u001B[103m";
					playerbg2 = "\u001B[44m";
					playerbg3 = "\u001B[44m";
				}
				if (selfY == 4) {
					playerbg = "\u001B[103m";
					playerbg2 = "\u001B[44m";
					playerbg3 = "\u001B[44m";
				}
				if (selfY == 5) {
					playerbg = "\u001B[103m";
					playerbg2 = "\u001B[44m";
					playerbg3 = "\u001B[44m";
				}
			}
			System.out.print(black + playerbg + "{" + reset + black + playerbg2 + "}" + reset + playerbg3 + " " + reset);
			for (int x = selfX+1; x <= 5; x = x+1) {
				System.out.print(Map[playerrow].get(x-1));
			}
			System.out.println("");
			row = 0;
			if (selfY == 1) {
				row = 0;
			}
			if (selfY == 2) {
				row = 5;
			}
			if (selfY == 3) {
				row = 4;
			}
			if (selfY == 4) {
				row = 3;
			}
			if (selfY == 5) {
				row = 2;
			}
			for (int x = selfY-1; x > 0; x = x -1) {
				System.out.print(Map[row].get(0));
				System.out.print(Map[row].get(1));
				System.out.print(Map[row].get(2));
				System.out.print(Map[row].get(3));
				System.out.print(Map[row].get(4));
				row = row + 1;
				System.out.println("");
			}
			System.out.println("");
		
		}
            
            
            
            
		
		
		// for (int x = selfY+1; x < 6; x = x+1) {
		// 	System.out.print(Map[x].get(0));
		// 	System.out.print(Map[x].get(1));
		// 	System.out.print(Map[x].get(2));
		// 	System.out.print(Map[x].get(3));
		// 	System.out.print(Map[x].get(4));
		// 	System.out.println("");
		// }
		
		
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