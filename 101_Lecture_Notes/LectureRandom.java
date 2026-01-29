/*
    Lecture note example - Random!!
*/
import java.util.Random;

class LectureRandom{
    public static void main(String args[]) {
        // Your Code Goes here!
        int roll = (int)(Math.random() * ((Math.random() * (105 - 80) + 80) - (Math.random() * (55 - 30) + 30)) + (Math.random() * (55 - 30) + 30));
        System.out.println(roll);
        // System.out.println(roll);
    }
}