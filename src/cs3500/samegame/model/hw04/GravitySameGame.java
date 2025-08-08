package cs3500.samegame.model.hw04;


import java.util.List;

import cs3500.samegame.model.hw02.FourPieceSameGame;
import cs3500.samegame.model.hw02.Piece;

/**
 * GravitySameGame extends FourPieceSameGame.
 * Pieces fall if the pieces underneath them are null.
 */
public final class GravitySameGame extends FourPieceSameGame {

  public GravitySameGame() {
    super();
  }


  @Override
  public void swap(int fromRow, int fromCol, int toRow, int toCol) {
    super.swap(fromRow, fromCol, toRow, toCol);
    applyGravity();
  }

  @Override
  public void removeMatch(int row, int col) {
    super.removeMatch(row, col);
    applyGravity();
  }

  @Override
  public void startGame(int rows, int cols, int swaps, boolean random) {
    super.startGame(rows, cols, swaps, random);
    applyGravity();
  }

  @Override
  public void startGame(List<List<Piece>> board, int swaps) {
    super.startGame(board, swaps);
    applyGravity();
  }

  private void applyGravity() {
    for (int rows = 0; rows < width(); rows++) {
      for (int colIndex = 0; colIndex < length(); colIndex++) {
        for (int rowIndex = 1; rowIndex < width(); rowIndex++) {
          if (startBoard[rowIndex][colIndex] == null) {
            startBoard[rowIndex][colIndex] = startBoard[rowIndex - 1][colIndex];
            startBoard[rowIndex - 1][colIndex] = null;
          }
        }
      }
    }
    checkOver();
  }


}
