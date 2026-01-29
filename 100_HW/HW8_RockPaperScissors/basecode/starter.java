
import java.util.Scanner;
import java.util.Random;

class starter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String Player1 = "";
        String Player2 = "";
        int Player1Wins = 0;
        int Player2Wins = 0;
        int Ties = 0;
        int result = 0;
        boolean running = true;
        while (running == true) {
            Player1 = "";
            Player2 = "";
            Player1Wins = 0;
            Player2Wins = 0;
            Ties = 0;
            result = 0;
            System.out.println("Would you like to play the computer?");
            String response = input.nextLine();
            if (response.equals("Yes")) {
                System.out.println("What would you like to play?");
                Player1 = input.nextLine();
                Player2 = getObject();
                result = compare2(Player1, Player2);
                System.out.println("You played " + Player1);
                System.out.println("The computer played " + Player2);
                if (result == 0) {
                    System.out.println("Its a tie!");
                }
                if (result == 1) {
                    System.out.println("You won!");
                }
                if (result == 2) {
                    System.out.println("You lost!");
                }
            }
            
            if (response.equals("No")) {
                System.out.println("How many games would you like the computer to play?");
                int games = input.nextInt();
                while (games > 0) {
                    Player1 = getObject();
                    Player2 = getObject();
                    result = compare2(Player1, Player2);
                    if (result == 0) {
                        Ties += 1;
                    }
                    if (result == 1) {
                        Player1Wins += 1;
                    }
                    if (result == 2) {
                        Player2Wins += 1;
                    }
                    games -= 1;
                }
                System.out.println("Player 1 Wins: " + Player1Wins);
                System.out.println("Player 2 Wins: " + Player2Wins);
                System.out.println("Ties: " + Ties);
            }
            
            if (response.equals("Done")) {
                break;
            }
            input.nextLine();
        }

    }
    
    public static String getObject() {
        int choice = (int) (Math.random() * 3) + 1;
        if (choice == 1) {
            return "Rock";
        }
        if (choice == 2) {
            return "Paper";
        }
        if (choice == 3) {
            return "Scissors";
        }
        return "gun";
    }
    
    public static int compare2(String a, String b) {
        if (a.equals("Rock")) {
            if (b.equals("Rock")) {
                return 0;
            }
            if (b.equals("Paper")) {
                return 2;
            }
            if (b.equals("Scissors")) {
                return 1;
            }
        }
        if (a.equals("Paper")) {
            if (b.equals("Rock")) {
                return 1;
            }
            if (b.equals("Paper")) {
                return 0;
            }
            if (b.equals("Scissors")) {
                return 2;
            }
        }
        if (a.equals("Scissors")) {
            if (b.equals("Rock")) {
                return 2;
            }
            if (b.equals("Paper")) {
                return 1;
            }
            if (b.equals("Scissors")) {
                return 0;
            }
        }
        return -1;
    }
    
}
