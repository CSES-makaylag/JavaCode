import java.util.Scanner;
import java.util.Random;

public class RockPaperScissors {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String[] options = {"rock", "paper", "scissors"};
        int humanWins = 0;
        int computerWins = 0;
        int roundsPlayed = 0;

        System.out.println("Welcome to Rock, Paper, Scissors! Best of 3 rounds.");

        while (humanWins < 2 && computerWins < 2 && roundsPlayed < 3) {
            System.out.print("Enter rock, paper, or scissors: ");
            String humanChoice = scanner.nextLine().toLowerCase();

            // Validate user input
            if (!(humanChoice.equals("rock")) && !(humanChoice.equals("paper")) && !(humanChoice.equals ("scissors"))) {
                System.out.println("Invalid input. Please enter rock, paper, or scissors.");
                continue; // ask again without counting round
            }

            // Computer makes a choice
            String computerChoice = options[random.nextInt(3)];
            System.out.println("Computer chose: " + computerChoice);

            // Determine winner of the round
            if (humanChoice == (computerChoice)) {
                System.out.println("It's a tie!");
            } else if (
                (humanChoice == ("rock") && computerChoice ==("scissors")) ||
                (humanChoice == ("paper") && computerChoice == ("rock")) ||
                (humanChoice == ("scissors") && computerChoice == ("paper"))
            ) {
                System.out.println("You win this round!");
                humanWins++;
            } else {
                System.out.println("Computer wins this round!");
                computerWins++;
            }

            roundsPlayed++;
            System.out.println("Score: You " + humanWins + " - " + computerWins + " Computer\n");
        }

        // Announce overall winner
        if (humanWins > computerWins) {
            System.out.println("Congratulations! You won the game!");
        } else if (computerWins > humanWins) {
            System.out.println("Computer wins the game! Better luck next time.");
        } else {
            System.out.println("The game is a tie!");
        }

        scanner.close();
    }
}
