import java.util.Scanner;
import java.util.Random;

public class guessaNUMBER {


    public static void main(String[] args) {
        Random rand = new Random();
        int num = rand.nextInt(10);
        System.out.println("I'm thinking of a number from 1 to 10.");
        Scanner scat = new Scanner(System.in);
        int guessNum = -1;
        while (guessNum!=num) {
        guessNum = scat.nextInt();
        if (guessNum>num) {
                System.out.println("Too high!");
            };
            if (guessNum<num) {
                System.out.println("Too low!");
            };
        };
        scat.close();
        System.out.println("YOU WIN!!!!");
    };
};