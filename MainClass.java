import java.util.Scanner;

abstract class Game {
    private final int maxAttempts;

    public Game(int maxAttempts) {
        this.maxAttempts = maxAttempts;
    }

    public int getMaxAttempts() {
        return maxAttempts;
    }

    public abstract void play();
}

class NumberAnalyzer {

    public boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public void printDigitAscii(int guess) {
        String digits = String.valueOf(Math.abs(guess));
        System.out.print("ASCII for digits: ");
        for (int j = 0; j < digits.length(); j++) {
            char digitChar = digits.charAt(j);
            int asciiVal = (int) digitChar;
            char backToChar = (char) asciiVal;
            System.out.print(digitChar + " -> " + asciiVal + " ('" + backToChar + "')");
            if (j < digits.length() - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }
}

class NumberGuessingGame extends Game {
    private final int min;
    private final int max;
    private final int secretNumber;
    private final Scanner scanner;
    private final NumberAnalyzer analyzer;

    public NumberGuessingGame(int min, int max, int maxAttempts, Scanner scanner) {
        super(maxAttempts);
        this.min = min;
        this.max = max;
        this.secretNumber = min + (int) ((max - min + 1) * Math.random());
        this.scanner = scanner;
        this.analyzer = new NumberAnalyzer();
    }

    @Override
    public void play() {
        System.out.println("A number is chosen between " + min + " and " + max + ".");
        System.out.println("You have " + getMaxAttempts() + " attempts to guess the correct number.");

        for (int i = 0; i < getMaxAttempts(); i++) {
            System.out.print("Enter your guess: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a number, not a name or text.");
                scanner.next();
                i--;
                continue;
            }

            int guess = scanner.nextInt();

            if (guess < min || guess > max) {
                System.out.println("Please enter a number between " + min + " and " + max + ".");
                i--;
                continue;
            }

            analyzer.printDigitAscii(guess); //hey proffesor! this thing was hell i hope you like it :]

            if (guess == secretNumber) {
                System.out.println("Congratulations! You guessed the correct number.");
                return;
            }

            String primeHint = "";
            if (analyzer.isPrime(guess)) {
                primeHint = analyzer.isPrime(secretNumber)
                        ? " and is a prime number."
                        : " and is not a prime number.";
            }

            if (guess < secretNumber) {
                System.out.println("The number is greater than " + guess + primeHint);
            } else {
                System.out.println("The number is less than " + guess + primeHint);
            }
        }

        System.out.println("You've exhausted all attempts. The correct number was: " + secretNumber);
    }
}

class MainClass {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            Game game = new NumberGuessingGame(1, 100, 6, scanner);
            game.play();
        }
    }
}
