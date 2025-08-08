package cs3500.samegame.model.hw02;

import java.util.List;
import java.util.Random;

import static cs3500.samegame.model.hw02.GameState.Ended;

/**
 * Model class for FourPieceSameGame implementation.
 * Handles swap methods, removing match methods, ending and starting the game.
 * Game can be started with pre-made board, or with specific rows and columns.
 * Allows for a randomized or deterministic starting board.
 */
public class FourPieceSameGame implements SameGameModel<Piece> {

  protected int score;
  protected Piece[][] startBoard;
  protected int swaps;

  protected GameState gameState;

  /**
   * Takes in a GameState (Started, NotStarted, Ended) initializing at NotStarted.
   * Sets the initial score of the game to 0.
   */
  public FourPieceSameGame() {
    this.gameState = GameState.NotStarted;
    this.score = 0;
  }


  @Override
  public void swap(int fromRow, int fromCol, int toRow, int toCol) {
    if (gameState == GameState.Ended) {
      throw new IllegalStateException("Game is over.");
    }
    if (gameState == GameState.NotStarted) {
      throw new IllegalStateException("Game has not started.");
    }
    if (fromRow >= this.width() || fromRow < 0
            || fromCol >= this.length() || fromCol < 0
            || toCol >= this.length() || toCol < 0
            || toRow >= this.width() || toRow < 0) {
      throw new IllegalArgumentException("Index is out of bounds.");
    }
    if (startBoard[fromRow][fromCol] == null
            && startBoard[toRow][toCol] == null) {
      throw new IllegalArgumentException("Both coordinates are null.");
    }

    if (this.gameOver()) {
      throw new IllegalStateException("Game is over.");
    }
    if (fromRow == toRow && fromCol == toCol) {
      throw new IllegalStateException("Cannot swap a piece to itself.");
    }
    if (fromCol != toCol && fromRow != toRow) {
      throw new IllegalStateException("Swaps can't be diagonal.");
    }
    if (this.remainingSwaps() == 0) {
      throw new IllegalStateException("No more swaps available.");
    }
    if (startBoard[fromRow][fromCol] == null
            || startBoard[toRow][toCol] == null) {
      this.swapNull(fromRow, fromCol, toRow, toCol);
    } else {

      Piece toPiece = startBoard[toRow][toCol];
      startBoard[toRow][toCol] = startBoard[fromRow][fromCol];
      startBoard[fromRow][fromCol] = toPiece;
      swaps--;
    }
    this.checkOver();
  }

  /**
   * Helper method to swap a non-null piece with a null piece.
   *
   * @param fromRow the row from which to be swapped.
   * @param fromCol the col from which to be swapped.
   * @param toRow   the row to swap to.
   * @param toCol   the col to swap to.
   */
  private void swapNull(int fromRow, int fromCol, int toRow, int toCol) {
    if (startBoard[fromRow][fromCol] == null) {
      startBoard[fromRow][fromCol] = startBoard[toRow][toCol];
      startBoard[toRow][toCol] = null;

    } else if (startBoard[toRow][toCol] == null) {
      startBoard[toRow][toCol] = startBoard[fromRow][fromCol];
      startBoard[fromRow][fromCol] = null;
    }
    swaps--;
    this.remainingSwaps();
    this.checkOver();
  }


  /**
   * Checks if there is a match above the block given, and whether it's within bounds.
   *
   * @param row   row number of block.
   * @param col   column number of block.
   * @param match desired color of block for a match.
   * @return boolean, whether the above block is a match.
   */
  private boolean matchAbove(int row, int col, Piece match) {
    if (row < this.width() && col < this.length()
            && row - 1 >= 0 && col >= 0 && row >= 0) {
      if (startBoard[row - 1][col] != null
              && match == startBoard[row - 1][col]) {
        return true;
      }
    }
    return false;
  }

  /**
   * Checks if there is a match below the block given, and whether it's within bounds.
   *
   * @param row   row number of block.
   * @param col   column number of block.
   * @param match desired color of block for a match.
   * @return boolean, whether the below block is a match.
   */
  private boolean matchBelow(int row, int col, Piece match) {
    if (row < this.width() && col < this.length()
            && row + 1 < startBoard.length
            && row >= 0 && col >= 0) {
      if (startBoard[row + 1][col] != null
              && match == startBoard[row + 1][col]) {
        return true;
      }
    }
    return false;
  }

  /**
   * Checks if there is a match to the right of the block given, and whether it's within bounds.
   *
   * @param row   row number of block.
   * @param col   column number of block.
   * @param match desired color of block for a match.
   * @return boolean, whether the block to the right is a match.
   */
  private boolean matchRight(int row, int col, Piece match) {
    if (row < this.width() && col < this.length()
            && col + 1 < this.length()
            && row >= 0 && col >= 0) {
      if (startBoard[row][col + 1] != null
              && match == startBoard[row][col + 1]) {
        return true;
      }
    }
    return false;
  }

  /**
   * Checks if there is a match to the left of the block given, and whether it's within bounds.
   *
   * @param row   row number of block.
   * @param col   column number of block.
   * @param match desired color of block for a match.
   * @return boolean, whether the block to the left is a match.
   */
  private boolean matchLeft(int row, int col, Piece match) {
    if (row < this.width() && col < this.length()
            && col - 1 < this.length()
            && row >= 0 && col >= 0 && col - 1 >= 0) {

      if (startBoard[row][col - 1] != null
              && match == startBoard[row][col - 1]) {
        return true;
      }
    }
    return false;
  }

  /**
   * Checks whether the given block is within valid bounds for the game.
   *
   * @param row the row being checked.
   * @param col the column being checked.
   * @return boolean, whether the row and column position is within bounds.
   */
  private boolean inBounds(int row, int col) {
    return (col < this.length()
            && row < this.width()
            && row >= 0 && col >= 0);
  }

  /**
   * Creates an ArrayList of the blocks which match the given block.
   * Adds the block to the matchedP array if it's a match.
   * Adds blocks which have already been transversed to the seenP list.
   *
   * @param row the row number being checked.
   * @param col the column number being checked.
   */
  private void toBeRemoved(int row, int col) {
    Piece match = startBoard[row][col];
    startBoard[row][col] = null;
    score++;

    if (this.inBounds(row - 1, col)) {
      if (this.matchAbove(row, col, match)) {
        this.toBeRemoved(row - 1, col);
      }
    }
    if (this.inBounds(row, col + 1)) {
      if (this.matchRight(row, col, match)) {
        this.toBeRemoved(row, col + 1);
      }
    }
    if (this.inBounds(row + 1, col)) {
      if (this.matchBelow(row, col, match)) {
        this.toBeRemoved(row + 1, col);
      }
    }
    if (this.inBounds(row, col - 1)) {
      if (this.matchLeft(row, col, match)) {
        this.toBeRemoved(row, col - 1);
      }
    }
  }

  @Override
  public void removeMatch(int row, int col) {
    if (gameState == GameState.Ended) {
      throw new IllegalStateException("Game is over.");
    }
    if (gameState == GameState.NotStarted) {
      throw new IllegalStateException("Game has not started.");
    }
    if (row > this.width() || col > this.length() || row < 0 || col < 0) {
      throw new IllegalArgumentException("Index out of bounds.");
    }
    if (startBoard[row][col] == null) {
      throw new IllegalStateException("Piece is null.");
    }
    boolean isMatched = false;

    Piece match = startBoard[row][col];
    if (!touching(row, col, match)) {
      throw new IllegalStateException("Invalid match.");
    }

    if (amountTouching(row, col, match)) {
      isMatched = true;
      this.toBeRemoved(row, col);
    }

    if (inBounds(row - 1, col)) {
      if (amountTouching(row - 1, col, match)) {
        isMatched = true;
        this.toBeRemoved(row - 1, col);
      }
    }
    if (inBounds(row + 1, col)) {
      if (amountTouching(row + 1, col, match)) {
        isMatched = true;
        this.toBeRemoved(row + 1, col);
      }
    }
    if (inBounds(row, col - 1)) {
      if (amountTouching(row, col - 1, match)) {
        isMatched = true;
        this.toBeRemoved(row, col - 1);
      }
    }
    if (inBounds(row, col + 1)) {
      if (amountTouching(row, col + 1, match)) {
        isMatched = true;
        this.toBeRemoved(row, col + 1);
      }
    }

    if (!isMatched) {
      throw new IllegalStateException("Invalid match.");
    }


    score = score - 2;
    this.checkOver();
  }

  /**
   * Returns whether the given piece is touching at least two other pieces,
   * making it a valid block to delete.
   *
   * @param row   the row of the piece.
   * @param col   the column of the piece.
   * @param match the piece which needs to be matched to.
   * @return whether this is a valid block to delete.
   */
  protected boolean amountTouching(int row, int col, Piece match) {
    int adj = 0;

    if (startBoard[row][col] == match) {
      if (this.matchAbove(row, col, match)) {
        adj++;
      }
      if (this.matchBelow(row, col, match)) {
        adj++;
      }
      if (this.matchRight(row, col, match)) {
        adj++;
      }
      if (this.matchLeft(row, col, match)) {
        adj++;
      }
      return adj >= 2;
    }
    return false;
  }

  /**
   * Whether the given piece is touching at least one other matching piece.
   *
   * @param row   the row of the piece.
   * @param col   the column of the piece.
   * @param match the piece which the given piece must be matched to.
   * @return whether the given piece is touching at least one other matching piece.
   */
  private boolean touching(int row, int col, Piece match) {
    return this.matchAbove(row, col, match)
            || this.matchBelow(row, col, match)
            || this.matchRight(row, col, match)
            || this.matchLeft(row, col, match);
  }


  @Override
  public int width() {
    if (gameState == GameState.NotStarted) {
      throw new IllegalStateException("Game has not started.");
    } else {
      return startBoard.length;
    }
  }

  @Override
  public int length() {
    if (gameState == GameState.NotStarted) {
      throw new IllegalStateException("Game has not started.");
    } else {
      return startBoard[0].length;
    }
  }


  @Override
  public Piece pieceAt(int row, int col) {
    if (gameState == GameState.NotStarted) {
      throw new IllegalStateException("Game has not started.");
    }
    if (row >= this.width() || col >= this.length() || row < 0 || col < 0) {
      throw new IllegalArgumentException("Index is out of bounds.");
    }

    return startBoard[row][col];
  }

  @Override
  public int score() {
    if (gameState == GameState.NotStarted) {
      throw new IllegalStateException("Game has not started.");
    }
    return score;
  }

  @Override
  public int remainingSwaps() {
    if (gameState == GameState.NotStarted) {
      throw new IllegalStateException("Game has not started.");
    }
    return swaps;
  }

  @Override
  public boolean gameOver() {
    if (gameState == GameState.NotStarted) {
      throw new IllegalStateException("Game has not started.");
    }
    return gameState == Ended;
  }

  /**
   * Checks the criteria for whether the game should be over according to.
   * Amount of swaps left, whether there is a matching block but no swaps,
   * and whether there are only two types of each color piece remaining on the board.
   */
  protected void checkOver() {
    boolean isOver = false;
    int red = 0;
    int blue = 0;
    int green = 0;
    int yellow = 0;
    int nulls = 0;

    for (int rowIndex = 0; rowIndex < this.width(); rowIndex++) {
      for (int colIndex = 0; colIndex < this.length(); colIndex++) {
        if (amountTouching(rowIndex, colIndex, Piece.RED)
                || amountTouching(rowIndex, colIndex, Piece.GREEN)
                || amountTouching(rowIndex, colIndex, Piece.BLUE)
                || amountTouching(rowIndex, colIndex, Piece.YELLOW)) {
          return;
        }
      }
    }
    for (int rowIndex = 0; rowIndex < this.width(); rowIndex++) {
      for (int colIndex = 0; colIndex < this.length(); colIndex++) {
        if (startBoard[rowIndex][colIndex] == Piece.RED) {
          red++;
        }
        if (startBoard[rowIndex][colIndex] == Piece.GREEN) {
          green++;
        }
        if (startBoard[rowIndex][colIndex] == Piece.BLUE) {
          blue++;
        }
        if (startBoard[rowIndex][colIndex] == Piece.YELLOW) {
          yellow++;
        }
        if (startBoard[rowIndex][colIndex] == null) {
          nulls++;
        }
      }
    }
    if (red < 3 && yellow < 3 && green < 3 && blue < 3) {
      isOver = true;
    }
    if (nulls == this.width() * this.length()) {
      gameState = Ended;
    }
    if (isOver || swaps <= 0) {
      gameState = Ended;
    }
  }


  @Override
  public void startGame(int rows, int cols, int swaps, boolean random) {
    if (gameState == GameState.Started) {
      throw new IllegalStateException("Game has already started.");
    }
    if (rows <= 0 || cols <= 0) {
      throw new IllegalArgumentException("Rows and columns are less than or equal to 0.");
    }
    if (swaps < 0) {
      throw new IllegalArgumentException("Swaps is negative.");
    }

    int iterator = 0;
    gameState = GameState.Started;
    startBoard = new Piece[rows][cols];
    Random rand = new Random();
    this.swaps = swaps;

    for (int rowIndex = 0; rowIndex < rows; rowIndex++) {
      Piece[] innerRow;
      innerRow = new Piece[cols];
      for (int colIndex = 0; colIndex < cols; colIndex++) {
        if (!random) {
          innerRow[colIndex] = this.createListOfPieces()[iterator];
          iterator++;
          if (iterator == 4) {
            iterator = 0;
          }
        } else {
          innerRow[colIndex] = this.createListOfPieces()[rand.nextInt(4)];
        }
      }
      this.startBoard[rowIndex] = innerRow;
    }
    this.checkOver();
  }

  @Override
  public void startGame(List<List<Piece>> board, int swaps) {
    startGameExceptions(board, swaps);

    gameState = GameState.Started;
    this.swaps = swaps;
    int numRows = board.size();
    int numCols = board.get(0).size();
    startBoard = new Piece[numRows][numCols];

    for (int rowIndex = 0; rowIndex < numRows; rowIndex++) {
      for (int colIndex = 0; colIndex < numCols; colIndex++) {
        startBoard[rowIndex][colIndex] = board.get(rowIndex).get(colIndex);
      }
    }
    this.checkOver();

  }

  /**
   * Checks valid boundaries for startGame with set board.
   *
   * @param board the board being played.
   * @param swaps amount of swaps.
   */
  private void startGameExceptions(List<List<Piece>> board, int swaps) {
    if (gameState == GameState.Started || gameState == Ended) {
      throw new IllegalStateException("Game has already started.");
    }
    if (board == null || board.isEmpty()) {
      throw new IllegalArgumentException("Board is invalid.");
    }
    for (List<Piece> row : board) {
      if (row == null || row.isEmpty()) {
        throw new IllegalArgumentException("Board is invalid.");
      }
    }
    int getSizeRow = board.get(0).size();
    for (List<Piece> row : board) {
      if (row.size() != getSizeRow) {
        throw new IllegalArgumentException("Board is invalid.");
      }
    }
    if (swaps < 0) {
      throw new IllegalArgumentException("Swaps is negative.");
    }
  }


  @Override
  public Piece[] createListOfPieces() {
    Piece[] listOfPiece = new Piece[4];

    listOfPiece[0] = Piece.RED;
    listOfPiece[1] = Piece.GREEN;
    listOfPiece[2] = Piece.BLUE;
    listOfPiece[3] = Piece.YELLOW;

    return listOfPiece;
  }



}

