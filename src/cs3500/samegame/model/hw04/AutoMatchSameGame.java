package cs3500.samegame.model.hw04;

import cs3500.samegame.model.hw02.FourPieceSameGame;
import cs3500.samegame.model.hw02.Piece;

/**
 * AutoMatchSameGame automatically matches pieces if there is a valid match on the board.
 * Extends the functionality of FourPieceSameGame.
 */
public final class AutoMatchSameGame extends FourPieceSameGame {

  public AutoMatchSameGame() {
    super();
  }

  /**
   * void method autoMatch automatically matches pieces on the board.
   * void method is called by removeMatch and swap methods.
   */
  private void autoMatch() {
    for (int rowIndex = 0; rowIndex < this.width(); rowIndex++) {
      for (int colIndex = 0; colIndex < this.length(); colIndex++) {
        Piece match = pieceAt(rowIndex, colIndex);
        if (amountTouching(rowIndex, colIndex, match)
                && pieceAt(rowIndex, colIndex) != null) {
          removeMatch(rowIndex, colIndex);
        }
      }
    }
  }

  @Override
  public void swap(int fromRow, int fromCol, int toRow, int toCol) {
    super.swap(fromRow, fromCol, toRow, toCol);
    autoMatch();
  }

  @Override
  public void removeMatch(int row, int col) {
    super.removeMatch(row, col);
    autoMatch();
  }

}
