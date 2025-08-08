package cs3500.samegame.controller;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

import cs3500.samegame.model.hw02.SameGameModel;
import cs3500.samegame.view.SameGameTextView;
import cs3500.samegame.view.SameGameView;

/**
 * Controller class, enables communication between the user and the model.
 * Two playGame methods, one for pre-provided board, one with the option of randomization.
 *
 * @param <T> The generic type being passed in.
 */
public class SameGameTextController<T> implements SameGameController<T> {

  private final Appendable out;
  private final Scanner sc;
  private boolean quit = false;

  private SameGameView<T> view;

  /**
   * Constructor for the controller.
   *
   * @param in  the Readable input.
   * @param out the Appendable output.
   * @throws IllegalArgumentException if the Readable or Appendable is null.
   */
  public SameGameTextController(Readable in, Appendable out) throws IllegalArgumentException {
    if (in == null || out == null) {
      throw new IllegalArgumentException("Readable or Appendable cannot be null.");
    }
    this.out = out;
    this.sc = new Scanner(in);

  }

  /**
   * Plays the game according to desired amount of rows and columns.
   * Includes the option for randomization.
   *
   * @param model    model of the current game
   * @param rows     number of rows in the board
   * @param cols     number of cols in the board
   * @param swaps    number of swaps allowed in the game
   * @param isRandom true if the board should be setup randomly
   * @throws IllegalStateException if the board is invalid according to the model.
   */
  @Override
  public void playGame(SameGameModel<T> model, int rows, int cols, int swaps, boolean isRandom)
          throws IllegalStateException {

    if (model == null) {
      throw new IllegalArgumentException("Model cannot be null.\n");
    }

    if (!sc.hasNext()) {
      throw new IllegalStateException("No more input.");
    }

    try {
      model.startGame(rows, cols, swaps, isRandom);
      view = new SameGameTextView<T>(model, out);

    } catch (IllegalArgumentException ex) {
      throw new IllegalArgumentException("Couldn't start game board." + ex + "\n");
    }

    handleMoves(model);
  }

  /**
   * Plays the game according to a set starting board.
   *
   * @param model     model of the current game
   * @param initBoard the board to start the game with
   * @param swaps     the number of swaps allowed in the game
   * @throws IllegalStateException if the starting board is invalid according to the model.
   */
  @Override
  public void playGame(SameGameModel<T> model, List<List<T>> initBoard,
                       int swaps) throws IllegalStateException {
    if (model == null) {
      throw new IllegalArgumentException("Model cannot be null.");
    }

    if (!sc.hasNext()) {
      throw new IllegalStateException("No more input.");
    }

    try {
      view = new SameGameTextView<T>(model, out);
      model.startGame(initBoard, swaps);
    } catch (IllegalArgumentException ex) {
      throw new IllegalArgumentException("Couldn't start game board." + ex + "\n");
    }
    handleMoves(model);
  }

  /**
   * Prints the current state of the game according to the view.
   * Includes the Score and remaining swaps at that point in the game.
   *
   * @param view  the View being passed through.
   * @param model the Model being played.
   */
  private void printStateOfGame(SameGameView<T> view, SameGameModel<T> model) {
    try {
      view.render();
      writeMessage("\nRemaining swaps: " + model.remainingSwaps());
      writeMessage("Score: " + model.score());
    } catch (IOException ex) {
      throw new IllegalStateException("IO Exception");
    }
  }

  /**
   * Helper method to write a message to the appendable.
   *
   * @param message the String message being passed through to the appendable.
   * @throws IllegalStateException if an IO Exception is caught.
   */
  protected void writeMessage(String message) throws IllegalStateException {
    try {
      out.append(message + "\n");
    } catch (IOException e) {
      throw new IllegalStateException("IOException" + e);
    }
  }

  /**
   * Handles the user's decided command and implements changes to the model accordingly.
   * Command 'm' to match a block.
   * Command 's' to swap two pieces.
   * Command 'q' or 'Q' to quit the game at any point.
   * If the user enters an invalid move, the Appendable transmits the message and lets
   * the user try again.
   *
   * @param model the Model being played.
   */
  private void handleMoves(SameGameModel<T> model) {
    if (!sc.hasNext()) {
      throw new IllegalStateException("No more input.");
    }

    while (sc.hasNext() && !quit) {
      printStateOfGame(view, model);
      String userInstruction = sc.next();

      if (model.gameOver()) {
        handleGameOver(model);
        return;
      }

      switch (userInstruction) {
        case "Q":
        case "q":
          quit = true;
          break;
        case "s":
          try {
            int fromRow = handleInput(model);
            int fromCol = handleInput(model);
            int toRow = handleInput(model);
            int toCol = handleInput(model);
            model.swap(fromRow - 1, fromCol - 1,
                    toRow - 1, toCol - 1);
          } catch (IllegalArgumentException | IllegalStateException ex) {
            writeMessage("Invalid move. Try again. " + ex);
            continue;
          } catch (RuntimeException ex) {
            quit = true;
          }
          break;
        case "m":
          try {
            int row = handleInput(model);
            int col = handleInput(model);
            model.removeMatch(row - 1, col - 1);
          } catch (IllegalArgumentException | IllegalStateException ex) {
            writeMessage("Invalid move. Try again. " + ex);
            continue;
          } catch (RuntimeException ex) {
            quit = true;
          }
          break;
        default:
          writeMessage("Invalid command. Try again.");
          continue;
      }
    }
    if (quit) {
      handleQuit(model);
      return;
    }
    throw new IllegalStateException("no more input");
  }

  /**
   * Handles the user input within the methods m and r.
   * If the user quits mid-game, the game handles quit.
   * If the input is an invalid character, the game waits for the next valid input.
   * If the input is a negative number, the appendable passes a message and waits for the next
   * valid input.
   *
   * @return the valid integer value.
   */
  private int handleInput(SameGameModel<T> model) {

    while (sc.hasNext() && !quit) {
      String token = sc.next();
      try {
        if (token.equals("q") || token.equals("Q")) {
          quit = true;
          throw new RuntimeException("Quit game.");
        } else if (Integer.parseInt(token) < 0) {
          continue;
        } else {
          return Integer.parseInt(token);
        }
      } catch (IllegalStateException | IllegalArgumentException ex) {
        continue;
      }
    }
    throw new IllegalStateException("No more input.");
  }

  /**
   * Handles the case where the user presses quit during the game.
   *
   * @param model the Model being played.
   */
  private void handleQuit(SameGameModel<T> model) {
    try {
      writeMessage("Game quit!");
      writeMessage("State of game when quit:");
      view.render();
      writeMessage("\nRemaining swaps: " + model.remainingSwaps());
      writeMessage("Score: " + model.score());
    } catch (IOException ex) {
      throw new IllegalStateException("IO Exception");
    }
  }

  /**
   * Handles the case where the game has ended (the game is over according to the model).
   *
   * @param model the Model being played.
   */
  private void handleGameOver(SameGameModel<T> model) {
    try {
      writeMessage("Game over.");
      view.render();
      writeMessage("\nRemaining swaps: " + model.remainingSwaps());
      writeMessage("Score: " + model.score());
    } catch (IOException ex) {
      throw new IllegalStateException("IO Exception");
    }
  }
}
