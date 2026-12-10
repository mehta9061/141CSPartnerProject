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

  // describe the game with brief welcome message
  // determine the size (length and width) a player must move to stay within the grid markings
  // Allow game commands:
  //    right, left, up, down: if you try to go off grid or bump into wall, score decreases
  //    jump over 1 space: you cannot jump over walls
  //    if you land on a trap, spring a trap to increase score: you must first check if there is a trap, if none exists, penalty
  //    pick up prize: score increases, if there is no prize, penalty
  //    help: display all possible commands
  //    end: reach the far right wall, score increase, game ends, if game ended without reaching far right wall, penalty
  //    replay: shows number of player steps and resets the board, you or another player can play the same board
  // Note that you must adjust the score with any method that returns a score
  // Optional: create a custom image for your player use the file player.png on disk

  // set up the game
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
      
      int score = 0;

      Scanner in = new Scanner(System.in);
      String[] validCommands = { "right", "left", "up", "down", "r", "l", "u", "d",
      "jump", "jr", "jumpleft", "jl", "jumpup", "ju", "jumpdown", "jd",
      "pickup", "p", "quit", "q", "replay", "help", "?"};
    
      // set up game
      boolean play = true;
      while (play)
      {
        if (in.hasNext()) {
          String command = in.nextLine();
          if (command.equals("right") || command.equals("r")) {
            game.movePlayer(m, 0);
          } else if (command.equals("left") || command.equals("l")) {
            game.movePlayer(-m, 0);
          } else if (command.equals("up") || command.equals("u")) {
            game.movePlayer(0,m);
          } else if (command.equals("down") || command.equals("d")) {
            game.movePlayer(0,-m);
          } else if (command.equals("jump") || command.equals("jr")) {
            game.movePlayer(2 * m, 0);
          } else if (command.equals("jumpleft") || command.equals("jl")) {
            game.movePlayer(- 2 * m, 0);
          } else if (command.equals("jumpup") || command.equals("ju")) {
            game.movePlayer(0, 2 * m);
          } else if (command.equals("jumpdown") || command.equals("jd")) {
            game.movePlayer(0, - 2 * m);
          } else if (command.equals("pickup") || command.equals("p")) {
            score += game.pickupPrize();
          } else if (command.equals("quit") || command.equals("q")) {
            play = false;
          } else if (command.equals("help") || command.equals("?")) {
            System.out.println("Valid commands: right, left, up, down, jump, pickup, quit, replay, help");
          } else {
            System.out.println("Invalid command. Type 'help' for a list of valid commands.");
          }
          System.out.println(px);

      }

      else if (input.equals("pickup") || input.equals("p"))
      {
        int prizePoints = game.pickupPrize();
        score += prizePoints;
        if (prizePoints > 0)
        {
          score++;
        }
      }
      else if (input.equals("replay"))
      {
        System.out.println("score=" + score);
        System.out.println("steps=" + game.getSteps());
        score += game.replay();
        score = 0;
        px = 0;
        py = 0;
      }
      else if (input.equals("help") || input.equals("?"))
      {
        System.out.println("Valid commands: right (r), left (l), up (u), down (d), jump (jr), jumpleft (jl), jumpup (ju), jumpdown (jd), pickup (p), replay, quit (q), help (?)");
      }
      else if (input.equals("quit") || input.equals("q"))
      {
        play = false;
      }

      if (play)
      {
        score += game.springTrap(0, 0);
      }

      System.out.println("score=" + score);
      System.out.println("steps=" + game.getSteps());
    }
  score += game.endGame();
  }
}

        
