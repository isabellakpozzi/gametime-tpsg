package cs3500.samegame.model.hw02;

/**
 * The data representation of a Piece on the game board.
 * Represented as an enum - a Piece can either be RED, GREEN, BlUE or YELLOW.
 */
public enum Piece {
  RED("R"),
  GREEN("G"),
  BLUE("B"),
  YELLOW("Y");

  private final String piece;


  /**
   * Represents the Piece color as the starting letter of its color.
   * RED as "R", GREEN as "G", BLUE as "B", and YELLOW as "Y".
   *
   * @return the String representation of the Piece.
   */
  public String toString() {
    return piece;
  }

  Piece(String piece) {
    this.piece = piece;
  }




}



