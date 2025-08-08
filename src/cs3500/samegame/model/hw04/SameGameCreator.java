package cs3500.samegame.model.hw04;

import cs3500.samegame.model.hw02.FourPieceSameGame;
import cs3500.samegame.model.hw02.Piece;
import cs3500.samegame.model.hw02.SameGameModel;

/**
 * Class which creates a game type.
 * Types of game are FourPieceSameGame, GravitySameGame, AutoMatchSameGame.
 */
public class SameGameCreator {

  /**
   * Enum class represents the different game types.
   * FOURPIECE - FourPieceSameGame.
   * GRAVITY - GravitySameGame.
   * AUTOMATCH - AutoMatchSameGame.
   */
  public enum GameType {
    FOURPIECE,
    GRAVITY,
    AUTOMATCH


  }

  /**
   * Creates the given game.
   * This is according to whether the client chooses FourPieceSameGame,
   * GravitySameGame, or AutoMatchSameGame.
   *
   * @param type the type of gameType being chosen.
   * @return the given gameType accordingly.
   */
  public static SameGameModel<Piece> createGame(GameType type) {
    switch (type) {
      case FOURPIECE:
        return new FourPieceSameGame();
      case GRAVITY:
        return new GravitySameGame();
      case AUTOMATCH:
        return new AutoMatchSameGame();
      default:
        throw new IllegalArgumentException("Unknown Game Type:" + type);
    }
  }
}
