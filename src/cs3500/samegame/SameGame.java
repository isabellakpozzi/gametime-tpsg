package cs3500.samegame;

import java.io.InputStreamReader;

import cs3500.samegame.controller.SameGameTextController;
import cs3500.samegame.model.hw02.SameGameModel;
import cs3500.samegame.model.hw04.SameGameCreator;

/**
 * SameGame class containing the main method.
 * Used through editing the run configurations.
 * Allows the client to switch between different game types.
 */
public final class SameGame {

  /**
   * Main method.
   * Arguments are gameType, rows, columns, and swaps. (R C S)
   * Throws an exception if no game type is specified or if the game type is invalid.
   * Options include GravitySameGame, AutoMatchSameGame, and FourPieceSameGame.
   *
   * @param args the arguments being passed through the main method.
   */
  public static void main(String[] args) {
    if (args.length == 0) {
      throw new IllegalArgumentException("Game type not specified.");
    }

    int rows = 10;
    int cols = 10;
    int swaps = 10;

    try {
      if (args.length > 1) {
        rows = Integer.parseInt(args[1]);
      }
      if (args.length > 2) {
        cols = Integer.parseInt(args[2]);
      }
      if (args.length > 3) {
        swaps = Integer.parseInt(args[3]);
      }
    } catch (IllegalArgumentException e) {
      System.out.println("Invalid number for rows, columns, or swaps.");
    }

    SameGameCreator.GameType gameType;
    switch (args[0].toLowerCase()) {
      case "fourpiece":
        gameType = SameGameCreator.GameType.FOURPIECE;
        break;
      case "gravity":
        gameType = SameGameCreator.GameType.GRAVITY;
        break;
      case "automatch":
        gameType = SameGameCreator.GameType.AUTOMATCH;
        break;
      default:
        throw new IllegalArgumentException("Invalid game type specified.");
    }

    try {
      SameGameModel game = SameGameCreator.createGame(gameType);
      new SameGameTextController<>(new InputStreamReader(System.in),
              System.out).playGame(game, rows, cols, swaps, false);
    } catch (IllegalArgumentException | IllegalStateException ex) {
      System.out.println("Game could not be started.");
    }
  }
}
