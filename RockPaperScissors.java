import java.util.Scanner;
import java.util.Random;

public class RockPaperScissors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        
        String[] choices = {"rock", "paper", "scissors"};
        
        System.out.println("Welcome to Rock, Paper, Scissors!");
        
        while (true) {
            System.out.print("\nEnter your move (rock, paper, scissors). To quit, type 'exit': ");
            String userMove = sc.nextLine().toLowerCase();
            
            if (userMove.equals("exit")) {
                System.out.println("Thanks for playing!");
                break;
            }
            
            // Validate user input
            if (!userMove.equals("rock") && !userMove.equals("paper") && !userMove.equals("scissors")) {
                System.out.println("Invalid move! Try again.");
                continue;
            }
            
            // Computer move
            int compIndex = rand.nextInt(3);
            String compMove = choices[compIndex];
            
            System.out.println("Computer chose: " + compMove);
            
            // Determine winner
            if (userMove.equals(compMove)) {
                System.out.println("It's a tie!");
            } else if ((userMove.equals("rock") && compMove.equals("scissors")) ||
                       (userMove.equals("paper") && compMove.equals("rock")) ||
                       (userMove.equals("scissors") && compMove.equals("paper"))) {
                System.out.println("You win!");
            } else {
                System.out.println("Computer wins!");
            }
        }
        
        sc.close();
    }
}
