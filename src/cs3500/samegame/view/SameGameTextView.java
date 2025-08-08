package cs3500.samegame.view;

import java.io.IOException;

import cs3500.samegame.model.hw02.SameGameModel;

/**
 * TextView displays the model in visible format.
 *
 * @param <T> the Piece component in the model being displayed.
 */
public class SameGameTextView<T> implements SameGameView<T> {
  private final SameGameModel<T> model;
  Appendable out;

  public SameGameTextView(SameGameModel<T> model, Appendable out) {
    this.model = model;
    this.out = out;
  }

  /**
   * The View of the model.
   * Takes in a model.
   *
   * @param model the model to be viewed.
   */
  public SameGameTextView(SameGameModel<T> model) {
    this.model = model;
    this.out = new StringBuilder();
  }


  /**
   * The method which views the model as a String representation
   * of the board using R for red, G for green, B for blue, and Y for yellow.
   *
   * @return the String representation of the board.
   */
  public String toString() {
    String boardString;
    boardString = "";

    for (int rowIndex = 0; rowIndex < model.width(); rowIndex++) {
      for (int colIndex = 0; colIndex < model.length(); colIndex++) {
        if (model.pieceAt(rowIndex, colIndex) == null) {
          boardString = boardString + "X" + " ";
        } else {
          boardString = boardString
                  + model.pieceAt(rowIndex, colIndex).toString() + " ";
        }
      }
      boardString = boardString.strip() + "\n";
    }
    return boardString.strip();
  }

  @Override
  public void render() throws IOException {
    if (out == null) {
      throw new IOException("Appendable is null.");
    }
    out.append(this.toString());
  }
}
