import java.util.*;
public class SnakeLadderGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // for takings input
        Random random = new Random(); // for generating random dicer numbre

        int playerPosition = 0;
        int dice;

        int snakeFrom[] = {99 ,95 ,93 , 52 , 25 , 90};
        int snaketo[] = {10 ,40 ,58 , 32 , 11 , 5};

        int ladderFrom[] = {21 , 9 , 38 ,67 ,80 };
        int ladderTo[] = {70 , 31 , 57 ,78 ,98 };

        while (playerPosition < 100) {
            System.out.println("Please Enter to Roll the DICE");
            sc.nextLine(); // waitin for user to press enter
            dice = random.nextInt(6) + 1;

            System.out.println("The DICE : " + dice);

            playerPosition += dice; // incrementin the position accordings to Dice Number 

            if (playerPosition > 100) {
                playerPosition -=dice;
                System.out.println("Need Exact Number to Reach the GOAL ");
            }

            // IF SNAKE BITES 
            for(int i = 0 ; i < snakeFrom.length ;i++){
                if (playerPosition == snakeFrom[i]) {
                    System.out.println(" NOOOOO!!! 🐍 Bite's GO DOWN from : " + snakeFrom[i] + " to : "+snaketo[i]);
                    playerPosition = snaketo[i];
                }
            }

            // IF YOU GOT THE LADDER 
            for(int i = 0 ; i < ladderFrom.length;i++){
                if (playerPosition == ladderFrom[i]) {
                    System.out.println("BOOM 💥 Your got the Ladder 🪜 from : "+ladderFrom[i]+" to : "+ladderTo[i]);
                    playerPosition = ladderTo[i];
                }
            }

            System.out.println("Your Current Position "+playerPosition);
        }

        System.out.println("🎉🥳 CONGRATULATION YOU WON THE GAME 🥳🎉");
        
    }
}