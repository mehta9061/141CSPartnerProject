/*
- Problem 1: Escape Room
- 
- V1.0
- 10/10/2019
- Copyright(c) 2019 PLTW to present. All rights reserved
*/
import java.util.Scanner;

/**
- Create an escape room game where the player must navigate
- to the other side of the screen in the fewest steps, while
- avoiding obstacles and collecting prizes.
 */
public class EscapeRoom
{
    public static void main(String[] args) 
    {      
      // welcome message
      // describe the game with brief welcome message
      // determine the size (length and width) a player must move to stay within the grid markings
      // Allow game commands:// right, left, up, down: if you try to go off grid or bump into wall, score decreases
      // jump over 1 space: you cannot jump over walls
      // if you land on a trap, spring a trap to increase score: you must first check if there is a trap, if none exists, penalty
      // pick up prize: score increases, if there is no prize, penalty
      // help: display all possible commands
      // end: reach the far right wall, score increase, game ends, if game ended without reaching far right wall, penalty
      // replay: shows number of player steps and resets the board, you or another player can play the same board
      // Note that you must adjust the score with any method that returns a score
      // Optional: create a custom image for your player use the file player.png on disk
      // set up the game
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
      "pickup", "p", "quit", "q", "replay", "help", "?", "trap", "t"};
    
      // set up game
      boolean play = true;
      while (play)
      {
        if (in.hasNext()) {
          String command = in.nextLine();
          
          if (command.equals(validCommands[1]) || command.equals(validCommands[5])) {
            game.movePlayer(m, 0);
            px += m;
          } else if (command.equals(validCommands[2]) || command.equals(validCommands[6])) {
            game.movePlayer(-m, 0);
            px -= m;
          } else if (command.equals(validCommands[3]) || command.equals(validCommands[7])) {
            game.movePlayer(0, -m);
            py -= m;
          } else if (command.equals(validCommands[4]) || command.equals(validCommands[8])) {
            game.movePlayer(0, m);
            py += m;
          } else if (command.equals(validCommands[9]) || command.equals(validCommands[10])) {
            game.movePlayer(2 * m, 0);
            px += 2 * m;
          } else if (command.equals(validCommands[11]) || command.equals(validCommands[12])) {
            game.movePlayer(-2 * m, 0);
            px -= 2 * m;
          } else if (command.equals(validCommands[13]) || command.equals(validCommands[14])) {
            game.movePlayer(0, -2 * m);
            py -= 2 * m;
          } else if (command.equals(validCommands[15]) || command.equals(validCommands[16])) {
            game.movePlayer(0, 2 * m);
            py += 2 * m;
          } else if (command.equals(validCommands[17]) || command.equals(validCommands[18])) {
            score += game.pickupPrize();
            score++; // supplementary score increment from your original logic
          } else if (command.equals(validCommands[23]) || command.equals(validCommands[24])) {
            if (game.isTrap(0, 0)) {
              score += game.springTrap(0, 0);
            }
          } else if (command.equals("replay")) {
            System.out.println("score=" + score);
            System.out.println("steps=" + game.getSteps());
            score += game.replay();
            score = 0;
            px = 0;
            py = 0;
          } else if (command.equals(validCommands[19]) || command.equals(validCommands[20])) {
            score += game.endGame();
            play = false;
          } else if (command.equals(validCommands[21]) || command.equals(validCommands[22])) {
            System.out.println(validCommands);
          } else {
            System.out.println("Invalid command. Type 'help' for a list of valid commands.");
          }     
        }
        System.out.println("score=" + score);
        System.out.println("steps=" + game.getSteps());
      }
      in.close();
  }
}
