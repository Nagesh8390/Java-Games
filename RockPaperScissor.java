package Games;

import java.util.Random;
import java.util.Scanner;

public class RockPaperScissor {

    public static int checkWinner(String userChoice, String computerChoice) {

        if (userChoice.equalsIgnoreCase(computerChoice)) {
            return 0;
        }

        if ((userChoice.equalsIgnoreCase("Rock") && computerChoice.equalsIgnoreCase("Scissor"))
                || (userChoice.equalsIgnoreCase("Paper") && computerChoice.equalsIgnoreCase("Rock"))
                || (userChoice.equalsIgnoreCase("Scissor") && computerChoice.equalsIgnoreCase("Paper"))) {

            return 1;
        }

        return -1;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        String[] options = {"Rock", "Paper", "Scissor"};

        int userScore = 0;
        int computerScore = 0;
        int drawScore = 0;

        while (true) {

            System.out.println("\nEnter Choice (Rock/Paper/Scissor) or Exit:");

            String userChoice = sc.nextLine();

            if (userChoice.equalsIgnoreCase("Exit")) {
                break;
            }

            if (!userChoice.equalsIgnoreCase("Rock")
                    && !userChoice.equalsIgnoreCase("Paper")
                    && !userChoice.equalsIgnoreCase("Scissor")) {

                System.out.println("Invalid Input");
                continue;
            }

            String computerChoice = options[r.nextInt(3)];

            System.out.println("Computer Choice: " + computerChoice);

            int result = checkWinner(userChoice, computerChoice);

            if (result == 1) {

                System.out.println("You Win!");
                userScore++;

            } else if (result == -1) {

                System.out.println("Computer Wins!");
                computerScore++;

            } else {

                System.out.println("Match Draw");
                drawScore++;
            }

            System.out.println(
                    "Score => You: " + userScore +
                    " Computer: " + computerScore +
                    " Draws: " + drawScore);
        }

        System.out.println("\nGame Over");

        System.out.println(
                "Final Score => You: " + userScore +
                " Computer: " + computerScore +
                " Draws: " + drawScore);

        sc.close();
    }
}