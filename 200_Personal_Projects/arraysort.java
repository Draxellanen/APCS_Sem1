import java.util.Random;
import java.util.Scanner;

class arraysort{
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);
        int [] numbers = new int[100];
        int count1 = 0;
        int count2 = 0;
        int currenthighest = 0;
        int currenthighestarray = 0;
        // numbers[0] = 2;
        // numbers[1] = 4;
        // numbers[2] = 8;
        // numbers[3] = 12;
        // numbers[4] = 6;
        // numbers[5] = 9;
        // numbers[6] = 128;
        // numbers[7] = 252;
        int count = 0;
        
        while (count != numbers.length) {
            numbers[count] = (int)(Math.random() *1000);
            count += 1;
        }
        
//         boolean running = true;
//         count = 0;
// 		while (running == true) {
// 			System.out.println(numbers[count]);
// 			count += 1;
// 			if (count == numbers.length) {
// 				running = false;
// 			}
// 		}
        
        while (count1 != numbers.length) {
            if (numbers[count2] > currenthighest) {
                currenthighest = numbers[count2];
                currenthighestarray = count2;
            }
            count2 += 1;
            if (count2 == 100) {
                count1 += 1;
                count2 = 0;
                System.out.println(currenthighest);
                numbers[currenthighestarray] = 0;
                currenthighest = 0;
            }
        }
        
        
        
    }
}