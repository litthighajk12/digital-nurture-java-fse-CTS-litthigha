import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int targetNumber = random.nextInt(100) + 1;
        int guess;

        do {

            System.out.print("Guess a number between 1 and 100: ");
            guess = sc.nextInt();

            if (guess > targetNumber) {
                System.out.println("Too High");
            }
            else if (guess < targetNumber) {
                System.out.println("Too Low");
            }
            else {
                System.out.println("Correct! You guessed the number.");
            }

        } while (guess != targetNumber);

        sc.close();
    }
}