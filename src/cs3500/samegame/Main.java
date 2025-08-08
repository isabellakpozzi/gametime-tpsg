package cs3500.samegame;

import java.io.InputStreamReader;

import cs3500.samegame.controller.SameGameTextController;
import cs3500.samegame.model.hw02.FourPieceSameGame;
import cs3500.samegame.model.hw02.SameGameModel;

/**
 * Run a FourPieceSameGame game interactively on the console.
 */
public class Main {
  /**
   * Run a FourPieceSameGame game interactively on the console.
   */
  public static void main(String[] args) {
    SameGameModel model = new FourPieceSameGame();
    new SameGameTextController<>(new InputStreamReader(System.in),
            System.out).playGame(model, 5, 5, 2, false);
  }
}
