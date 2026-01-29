import java.util.*;
import java.util.Random;

class Game{
    static int Player1R;
    static int Player1C;
    static int Player2R;
    static int Player2C;
    public static void main(String[] args){
        System.out.println("Welcome to GameTest");
        System.out.println("On the grid, 0 means empty space.");
        System.out.println("1 is your player");
        System.out.println("2 is a placeholder currently");
        System.out.println("8 is a rock");
        System.out.println();  
        Player1R = 2;
        Player1C = 0;
        Player2R = 2;
        Player2C = 4;
        
        Scanner sc = new Scanner(System.in);
        int[][] map = new int[5][5];
        for(int i = 0; i < map.length; i++){
            for(int j = 0; j < map[0].length; j++){
                map[i][j] = 0;
            }
        }
        map[Player1R][Player1C] = 1;
        map[Player2R][Player2C] = 2;
        mapSetUp(4,map);
        
        printMap(map);
        int direction = 0;
        int choice = 0;
        
        boolean alive = true;
        while(alive){
            System.out.println("Player 1's Turn");
            System.out.println("What would you like to do?");
            System.out.println("1. Move");
            System.out.println("2. Attack");
            System.out.println("3. Wait");
            choice = sc.nextInt();
            printMap(map);
            if (choice == 1) {
            System.out.println("What direction would you like to move in?");
            System.out.println("1. Left");
            System.out.println("2. Up");
            System.out.println("3. Right");
            System.out.println("4. Down");
            direction = sc.nextInt();
            if (move(direction,map) == true) {
                printMap(map);
            }
            else {
                System.out.println("Illegal Move");
                printMap(map);
            }
            }
            if (choice == 2) {
                System.out.println("What direction would you like to attack in?");
                System.out.println("1. Left");
                System.out.println("2. Up");
                System.out.println("3. Right");
                System.out.println("4. Down");
                direction = sc.nextInt();
                if (attack(direction,map) == true) {
                    System.out.println("Player 1 Wins!");
                    alive = false;
                    break;
                }
                else {
                    System.out.println("Player 1 Miss");
                }
                
            }
            if (choice == 3) {
                System.out.println("Player 1 Passes");
            }
            System.out.println("Player 2's Turn");
            System.out.println("What would you like to do?");
            System.out.println("1. Move");
            System.out.println("2. Attack");
            System.out.println("3. Wait");
            choice = sc.nextInt();
            printMap(map);
            if (choice == 1) {
            System.out.println("What direction would you like to move in?");
            System.out.println("1. Left");
            System.out.println("2. Up");
            System.out.println("3. Right");
            System.out.println("4. Down");
            direction = sc.nextInt();
            if (move2(direction,map) == true) {
                printMap(map);
            }
            else {
                System.out.println("Illegal Move");
                printMap(map);
            }
            }
            if (choice == 2) {
                System.out.println("What direction would you like to attack in?");
                System.out.println("1. Left");
                System.out.println("2. Up");
                System.out.println("3. Right");
                System.out.println("4. Down");
                direction = sc.nextInt();
                if (attack2(direction,map) == true) {
                    System.out.println("Player 2 Wins!");
                    alive = false;
                    break;
                }
                else {
                    System.out.println("Player 2 Miss");
                }
                
            }
            if (choice == 3) {
                System.out.println("Player 2 Passes");
            }
        }
        
        
        
    }
    
    public static void mapSetUp(int rocks, int [][] map){
        int rocktotal = 0;
        int rockchance = 0;
        while (rocktotal < rocks) {
            for (int r = 0; r < map.length; r++) {
                for (int c = 0; c < map[0].length; c++) {
                    if (map[r][c] != 1 && map[r][c] != 2) {
                        if (map[r][c] != 8) {
                        rockchance = (int)(Math.random() * 10);
                        if (rockchance == 8) {
                            map[r][c] = 8;
                            rocktotal++;
                            if (rocktotal == rocks) {
                                break;
                            }
                        }
                        }
                    }
                }
                
            }
        }
    }
    
    public static boolean move(int direction,int [][] map) {
        if (direction == 1) {
            if (Player1C != 0 && map[Player1R][Player1C-1] != 8) {
                if (map[Player1R][Player1C-1] != 2) {
                map[Player1R][Player1C]--;
                Player1C--;
                map[Player1R][Player1C]++;
                return true;
                }
            }
        }
        if (direction == 2) {
            if (Player1R != 0 && map[Player1R-1][Player1C] != 8) {
                if (map[Player1R-1][Player1C] != 2) {
                map[Player1R][Player1C]--;
                Player1R--;
                map[Player1R][Player1C]++;
                return true;
                }
            }
        }
        if (direction == 3) {
            if (Player1C != map[0].length - 1 && map[Player1R][Player1C+1] != 8) {
                if (map[Player1R][Player1C+1] != 2) {
                map[Player1R][Player1C]--;
                Player1C++;
                map[Player1R][Player1C]++;
                return true;
                }
            }
        }
        if (direction == 4) {
            if (Player1R != map.length - 1 && map[Player1R+1][Player1C] != 8) {
                if (map[Player1R+1][Player1C] != 2) {
                map[Player1R][Player1C]--;
                Player1R++;
                map[Player1R][Player1C]++;
                return true;
                }
            }
        }
        
        return false;
    }
    
    public static boolean attack(int direction,int [][] map) {
        if (direction == 1) {
            if (Player1C != 0 && map[Player1R][Player1C-1] == 2) {
                return true;
            }
        }
        if (direction == 2) {
            if (Player1R != 0 && map[Player1R-1][Player1C] == 2) {
                return true;
            }
        }
        if (direction == 3) {
            if (Player1C != map[0].length - 1 && map[Player1R][Player1C+1] == 2) {
                return true;
            }
        }
        if (direction == 4) {
            if (Player1R != map.length - 1 && map[Player1R+1][Player1C] == 2) {
                return true;
            }
        }
        
        return false;
    }
    
    public static boolean move2(int direction,int [][] map) {
        if (direction == 1) {
            if (Player2C != 0 && map[Player2R][Player2C-1] != 8) {
                if (map[Player2R][Player2C-1] != 1) {
                map[Player2R][Player2C]-= 2;
                Player2C--;
                map[Player2R][Player2C]+= 2;
                return true;
                }
            }
        }
        if (direction == 2) {
            if (Player2R != 0 && map[Player2R-1][Player2C] != 8) {
                if (map[Player2R-1][Player2C] != 1) {
                map[Player2R][Player2C]-= 2;
                Player2R--;
                map[Player2R][Player2C]+= 2;
                return true;
                }
            }
        }
        if (direction == 3) {
            if (Player2C != map[0].length - 1 && map[Player2R][Player2C+1] != 8) {
                if (map[Player2R][Player2C+1] != 1) {
                map[Player2R][Player2C]-= 2;
                Player2C++;
                map[Player2R][Player2C]+= 2;
                return true;
                }
            }
        }
        if (direction == 4) {
            if (Player2R != map.length - 1 && map[Player2R+1][Player2C] != 8) {
                if (map[Player2R+1][Player2C] != 1) {
                map[Player2R][Player2C]-= 2;
                Player2R++;
                map[Player2R][Player2C]+= 2;
                return true;
                }
            }
        }
        
        return false;
    }
    
    public static boolean attack2(int direction,int [][] map) {
        if (direction == 1) {
            if (Player2C != 0 && map[Player2R][Player2C-1] == 1) {
                return true;
            }
        }
        if (direction == 2) {
            if (Player2R != 0 && map[Player2R-1][Player2C] == 1) {
                return true;
            }
        }
        if (direction == 3) {
            if (Player2C != map[0].length - 1 && map[Player2R][Player2C+1] == 1) {
                return true;
            }
        }
        if (direction == 4) {
            if (Player2R != map.length - 1 && map[Player2R+1][Player2C] == 1) {
                return true;
            }
        }
        
        return false;
    }
    
    public static void printMap(int [][] map){
		System.out.println("_________________________________________");
		for(int i = 0; i < map.length;i++){
			for(int j = 0; j < map[0].length;j++){
				System.out.print("| " + map[i][j] + " | ");
			}
			System.out.println("");
		}
		System.out.println("_________________________________________");
	}
}