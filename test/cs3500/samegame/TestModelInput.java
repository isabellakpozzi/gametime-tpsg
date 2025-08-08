package cs3500.samegame;

import org.junit.Test;

import java.io.StringReader;

import cs3500.samegame.controller.SameGameController;
import cs3500.samegame.controller.SameGameTextController;
import cs3500.samegame.model.hw02.Piece;
import cs3500.samegame.model.hw02.SameGameModel;

import static org.junit.Assert.assertEquals;


/**
 * Testing game model user input through mock class.
 * Test swap, removeMatch, and playGame inputs.
 */
public class TestModelInput {


  @Test
  public void testPlayGameInputWithRowCol() {
    StringBuilder log = new StringBuilder();
    SameGameModel<Piece> mock = new MockFourPieceSameGame(log);
    Readable userInput = new StringReader("");
    Appendable stringBuilder = new StringBuilder();
    SameGameController<Piece> c = new SameGameTextController<>(userInput, stringBuilder);
    c.playGame(mock, 4, 4, 10, false);
    assertEquals("rows: 4\n" +
            "cols: 4\n" +
            "swaps: 10\n" +
            "random? false\n", log.toString());
  }


  @Test
  public void testRemoveMatchInput() {
    StringBuilder log = new StringBuilder();
    SameGameModel<Piece> mock = new MockFourPieceSameGame(log);
    Readable userInput = new StringReader("m 1 1 q");
    Appendable stringBuilder = new StringBuilder();
    SameGameController<Piece> c = new SameGameTextController<>(userInput, stringBuilder);
    c.playGame(mock, 4, 4, 10, false);
    assertEquals("rows: 4\n" +
            "cols: 4\n" +
            "swaps: 10\n" +
            "random? false\n" +
            "row: 0\n" +
            "col: 0\n", log.toString());
  }

  @Test
  public void testSwapInput() {
    StringBuilder log = new StringBuilder();
    SameGameModel<Piece> mock = new MockFourPieceSameGame(log);
    Readable userInput = new StringReader("s 1 1 1 2 q");
    Appendable stringBuilder = new StringBuilder();
    SameGameController<Piece> c = new SameGameTextController<>(userInput, stringBuilder);
    c.playGame(mock, 4, 4, 10, false);
    assertEquals("rows: 4\n" +
            "cols: 4\n" +
            "swaps: 10\n" +
            "random? false\n" +
            "fromRow: 0\n" +
            "fromCol: 0\n" +
            "toRow: 0\n" +
            "toCol: 1\n", log.toString());
  }


}
