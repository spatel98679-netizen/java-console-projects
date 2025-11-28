import java.util.Random;//random number lene ke liye
import java.util.Scanner;
public class NumberGuessingGame {
    public static void main(String[] args) {
        Random random = new Random();
        int numberToGuess = random.nextInt(100) + 1; //(0-99)+1=0-100
        Scanner scanner = new Scanner(System.in);
        int guess;
        int attempts = 0;
        System.out.println(" welcome in Number Guessing Game!");
        System.out.println("i choose a number between 1-100 guess it:");
        while (true) {
            System.out.print("tell your guess");
            if (!scanner.hasNextInt()) {//if number is not integer 
                System.out.println("Invalid input");
                scanner.next();
                continue;
            }
            guess = scanner.nextInt();
            attempts++;
            if (guess == numberToGuess) {
                System.out.println("\ncongrates your attempt is " + attempts + " and right number is(" + numberToGuess + ")");
                break;
            } else if (guess < numberToGuess) {
                System.out.println("your gues is minimum");
            } else {
                System.out.println("your gues is maximum");
            }
        }
        scanner.close();
    }
}