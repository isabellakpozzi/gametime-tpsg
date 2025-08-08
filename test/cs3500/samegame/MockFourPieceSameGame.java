package cs3500.samegame;

import java.util.List;
import java.util.Objects;

import cs3500.samegame.model.hw02.Piece;
import cs3500.samegame.model.hw02.SameGameModel;

/**
 * Mock SameGameModel class to test user inputs.
 * For Swap, removeMatch, and playGame inputs.
 */
public class MockFourPieceSameGame implements SameGameModel<Piece> {

  private final StringBuilder log;

  public MockFourPieceSameGame(StringBuilder log) {
    this.log = Objects.requireNonNull(log);
  }

  @Override
  public void swap(int fromRow, int fromCol, int toRow, int toCol) {
    log.append("fromRow: " + fromRow + "\n"
            + "fromCol: " + fromCol + "\n" + "toRow: " + toRow + "\n" + "toCol: " + toCol + "\n");
  }

  @Override
  public void removeMatch(int row, int col) {
    log.append("row: " + row + "\n" + "col: " + col + "\n");
  }

  @Override
  public int width() {
    return 0;
  }

  @Override
  public int length() {
    return 0;
  }

  @Override
  public Piece pieceAt(int row, int col) {
    return null;
  }

  @Override
  public int score() {
    return 0;
  }

  @Override
  public int remainingSwaps() {
    return 0;
  }

  @Override
  public boolean gameOver() {
    return false;
  }

  @Override
  public void startGame(List<List<Piece>> board, int swaps) {
    log.append(board.toString() + "\n");
    log.append(swaps + "\n");
  }

  @Override
  public void startGame(int rows, int cols, int swaps, boolean random) {
    log.append("rows: " + rows + "\n"
            + "cols: " + cols + "\n" + "swaps: " + swaps + "\n" + "random? " + random + "\n");
  }

  @Override
  public Piece[] createListOfPieces() {
    return new Piece[0];
  }


}
