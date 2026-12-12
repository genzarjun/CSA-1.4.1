/*
* Problem 1: Escape Room
* 
* V1.0
* 10/10/2019
* Copyright(c) 2019 PLTW to present. All rights reserved
*/
import java.util.Scanner;

/**
 * Create an escape room game where the player must navigate
 * to the other side of the screen in the fewest steps, while
 * avoiding obstacles and collecting prizes.
 */
public class EscapeRoom
{
  /* TO-DO: Process game commands from user input:
      right, left, up, down: move player size of move, m, if player try to go off grid or bump into wall, score decreases
      jump over 1 space: player cannot jump over walls
      pick up prize: score increases, if there is no prize, penalty
      help: display all possible commands
      end: reach the far right wall, score increase, game ends, if game ends without reaching far right wall, penalty
      replay: shows number of player steps and resets the board, player or another player can play the same board
        
      if player land on a trap, spring a trap to increase score: the program must first check if there is a trap, if none exists, penalty
      Note that you must adjust the score with any method that returns a score
      Optional: create a custom image for player - use the file player.png on disk
    */

public static int score = 0;

  public static void main(String[] args) 
  {      
    // welcome message
    System.out.println("Welcome to EscapeRoom!");
    System.out.println("Get to the other side of the room, avoiding walls and invisible traps,");
    System.out.println("pick up all the prizes.\n");
    
    GameGUI game = new GameGUI();
    game.createBoard();

    // size of move
    int m = 60; 
    // individual player moves
    int px = 0;
    int py = 0; 
    int playerSteps = 0;
    
    Scanner in = new Scanner(System.in);
    String[] validCommands = { "right", "left", "up", "down", "r", "l", "u", "d",
    "jump", "jr", "jumpleft", "jl", "jumpup", "ju", "jumpdown", "jd",
    "pickup", "p", "quit", "q", "replay", "help", "?"};
  
    // set up game
    boolean play = true;
    while (play)
    {

      // get user command and validate
      System.out.print("Enter command:");
      String input = UserInput.getValidInput(validCommands);


      if (input.equals("down")) {

        game.movePlayer(0, m);
        score += 2; // increase score for moving down

        playerSteps+=m; // increment player steps by move size
        System.out.println("You moved down. Current score: " + EscapeRoom.score);
      }

      if (input.equals("up")) {

        game.movePlayer(0, -m);
        score += 2; // increase score for moving up
        playerSteps+=m; // increment player steps by move size
        System.out.println("You moved up. Current score: " + EscapeRoom.score);
      }

      if (input.equals("right")) {

        game.movePlayer(m, 0);
        score += 2; // increase score for moving right
        playerSteps+=m; // increment player steps by move size
        System.out.println("You moved right. Current score: " + EscapeRoom.score);
      }

      if (input.equals("left")) {

        game.movePlayer(-m, 0);
        score += 2; // increase score for moving left
        playerSteps+=m; // increment player steps by move size
        System.out.println("You moved left. Current score: " + EscapeRoom.score);
      }

      if (input.equals("jumpup")) {
        
        game.movePlayer(0, -m * 2);
        score += 2; // increase score for jumping up
        playerSteps+=m * 2; // increment player steps by jump size
        System.out.println("You jumped up. Current score: " + EscapeRoom.score);
      }


      if (input.equals("jumpdown")) {
        
        game.movePlayer(0, m * 2);
        score += 2; // increase score for jumping down
        playerSteps+=m * 2; // increment player steps by jump size
        System.out.println("You jumped down. Current score: " + EscapeRoom.score);
      }

      if (input.equals("jumpright")) {
        
        game.movePlayer(m * 2, 0);
        score += 2; // increase score for jumping right
        playerSteps+=m * 2; // increment player steps by jump size
        System.out.println("You jumped right. Current score: " + EscapeRoom.score);
      }

      if (input.equals("jumpleft")) {
        
        game.movePlayer(-m * 2, 0);
        score += 2; // increase score for jumping left
        playerSteps+=m * 2; // increment player steps by jump size
        System.out.println("You jumped left. Current score: " + EscapeRoom.score);
      }

      if (input.equals("pickup")) {

        if (game.pickupPrize() > 0) {

            System.out.println("Current score: " + EscapeRoom.score);

        } 
        
        if (game.springTrap(0, 0) > 0) {

            System.out.println("Current score: " + EscapeRoom.score);

        }

        else  {

            System.out.println("You lost 5 points. Current score: " + EscapeRoom.score);

        }


      }

      if (input.equals("help")) {
        
        System.out.println("Valid commands are: right, left, up, down, jump, pickup, help, quit, replay. Collect the coins or spring the traps. Traps are invisible, and can be on coins as well. You check if there is a trap, and capture coins with pickup.");
      }

      if (input.equals("quit")) {
        System.out.println("Thanks for playing! Your final score is: " + EscapeRoom.score);
        game.endGame();
      }

      if (input.equals("replay")) {
        System.out.println("Replaying the game. Your current score is: " + EscapeRoom.score);
        EscapeRoom.score = 0; // reset score for replay
        game.replay();
      }

	    /* process user commands*/
    
      /* uncomment when user quits */
      // play = false;
    }

  }
}

        
