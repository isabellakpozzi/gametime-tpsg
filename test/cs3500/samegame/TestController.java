package cs3500.samegame;

import org.junit.Before;
import org.junit.Test;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;

import cs3500.samegame.controller.SameGameController;
import cs3500.samegame.controller.SameGameTextController;
import cs3500.samegame.model.hw02.FourPieceSameGame;
import cs3500.samegame.model.hw02.Piece;
import cs3500.samegame.model.hw02.SameGameModel;
import cs3500.samegame.view.SameGameTextView;
import cs3500.samegame.view.SameGameView;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;


/**
 * Test class for testing game controller functionality.
 * Testing exceptions, functionality, and response to invalid inputs.
 */
public class TestController {

  private SameGameModel<Piece> gameModel = new FourPieceSameGame();

  private SameGameModel<Piece> nullModel = new FourPieceSameGame();
  private final SameGameView<Piece> view = new SameGameTextView<Piece>(gameModel);
  private SameGameController<Piece> c;


  private List<List<Piece>> nullBoard;


  @Before
  public void setUp() {
    List<Piece> nullPieces;
    nullPieces = new ArrayList<>();
    nullPieces.add(null);
    nullPieces.add(null);
    nullPieces.add(null);
    nullBoard = new ArrayList<>(List.of(nullPieces, nullPieces, nullPieces));
  }


  @Test
  public void testController() {
    gameModel = new FourPieceSameGame();
    Appendable out = new StringBuilder();
    c = new SameGameTextController<Piece>(new StringReader("s 1 1 1 2 m 2 1 q"),
            out);
    c.playGame(gameModel, 4, 4, 10, false);
    assertEquals("R G B Y\n" +
            "R G B Y\n" +
            "R G B Y\n" +
            "R G B Y\n" +
            "Remaining swaps: 10\n" +
            "Score: 0\n" +
            "G R B Y\n" +
            "R G B Y\n" +
            "R G B Y\n" +
            "R G B Y\n" +
            "Remaining swaps: 9\n" +
            "Score: 0\n" +
            "Removing match at 2, 1\n" +
            "G R B Y\n" +
            "X G B Y\n" +
            "X G B Y\n" +
            "X G B Y\n" +
            "Remaining swaps: 9\n" +
            "Score: 1\n" +
            "Game quit!\n" +
            "State of game when quit:\n" +
            "G R B Y\n" +
            "X G B Y\n" +
            "X G B Y\n" +
            "X G B Y\n" +
            "Remaining swaps: 9\n" +
            "Score: 1\n", out.toString());
  }

  @Test
  public void testQuit() {
    gameModel = new FourPieceSameGame();
    Appendable out = new StringBuilder();
    c = new SameGameTextController<Piece>(new StringReader("q"),
            out);
    c.playGame(gameModel, 4, 4, 10, false);
    assertEquals("R G B Y\n" +
            "R G B Y\n" +
            "R G B Y\n" +
            "R G B Y\n" +
            "Remaining swaps: 10\n" +
            "Score: 0\n" +
            "Game quit!\n" +
            "State of game when quit:\n" +
            "R G B Y\n" +
            "R G B Y\n" +
            "R G B Y\n" +
            "R G B Y\n" +
            "Remaining swaps: 10\n" +
            "Score: 0\n", out.toString());
  }

  @Test
  public void testInvalidCommand() {
    gameModel = new FourPieceSameGame();
    Appendable out = new StringBuilder();
    c = new SameGameTextController<Piece>(new StringReader("t m 1 1 q"),
            out);
    c.playGame(gameModel, 4, 4, 10, false);
    assertEquals("R G B Y\n" +
            "R G B Y\n" +
            "R G B Y\n" +
            "R G B Y\n" +
            "Remaining swaps: 10\n" +
            "Score: 0\n" +
            "R G B Y\n" +
            "R G B Y\n" +
            "R G B Y\n" +
            "R G B Y\n" +
            "Remaining swaps: 10\n" +
            "Score: 0\n" +
            "Removing match at 1, 1\n" +
            "X G B Y\n" +
            "X G B Y\n" +
            "X G B Y\n" +
            "X G B Y\n" +
            "Remaining swaps: 10\n" +
            "Score: 2\n" +
            "Game quit!\n" +
            "State of game when quit:\n" +
            "X G B Y\n" +
            "X G B Y\n" +
            "X G B Y\n" +
            "X G B Y\n" +
            "Remaining swaps: 10\n" +
            "Score: 2\n", out.toString());
  }

  @Test
  public void testNegativeInput() {
    gameModel = new FourPieceSameGame();
    Appendable out = new StringBuilder();
    c = new SameGameTextController<Piece>(new StringReader("m -1 1 2 q"),
            out);
    c.playGame(gameModel, 4, 4, 10, false);
    assertEquals("R G B Y\n" +
            "R G B Y\n" +
            "R G B Y\n" +
            "R G B Y\n" +
            "Remaining swaps: 10\n" +
            "Score: 0\n" +
            "Removing match at 1, 2\n" +
            "R X B Y\n" +
            "R X B Y\n" +
            "R X B Y\n" +
            "R X B Y\n" +
            "Remaining swaps: 10\n" +
            "Score: 2\n" +
            "Game quit!\n" +
            "State of game when quit:\n" +
            "R X B Y\n" +
            "R X B Y\n" +
            "R X B Y\n" +
            "R X B Y\n" +
            "Remaining swaps: 10\n" +
            "Score: 2\n", out.toString());
  }

  @Test
  public void testMatchTwice() {
    gameModel = new FourPieceSameGame();
    Appendable out = new StringBuilder();
    c = new SameGameTextController<Piece>(new StringReader("m 1 2 m 1 1 q"),
            out);
    c.playGame(gameModel, 4, 4, 10, false);
    assertEquals("R G B Y\n" +
            "R G B Y\n" +
            "R G B Y\n" +
            "R G B Y\n" +
            "Remaining swaps: 10\n" +
            "Score: 0\n" +
            "Removing match at 1, 2\n" +
            "R X B Y\n" +
            "R X B Y\n" +
            "R X B Y\n" +
            "R X B Y\n" +
            "Remaining swaps: 10\n" +
            "Score: 2\n" +
            "Removing match at 1, 1\n" +
            "X X B Y\n" +
            "X X B Y\n" +
            "X X B Y\n" +
            "X X B Y\n" +
            "Remaining swaps: 10\n" +
            "Score: 4\n" +
            "Game quit!\n" +
            "State of game when quit:\n" +
            "X X B Y\n" +
            "X X B Y\n" +
            "X X B Y\n" +
            "X X B Y\n" +
            "Remaining swaps: 10\n" +
            "Score: 4\n", out.toString());
  }

  @Test
  public void testSwapTwice() {
    gameModel = new FourPieceSameGame();
    Appendable out = new StringBuilder();
    c = new SameGameTextController<Piece>(new StringReader("s 1 2 1 1 s 3 1 3 2 q"),
            out);
    c.playGame(gameModel, 4, 4, 10, false);
    assertEquals("R G B Y\n" +
            "R G B Y\n" +
            "R G B Y\n" +
            "R G B Y\n" +
            "\n" +
            "Remaining swaps: 10\n" +
            "Score: 0\n" +
            "G R B Y\n" +
            "R G B Y\n" +
            "R G B Y\n" +
            "R G B Y\n" +
            "\n" +
            "Remaining swaps: 9\n" +
            "Score: 0\n" +
            "G R B Y\n" +
            "R G B Y\n" +
            "G R B Y\n" +
            "R G B Y\n" +
            "\n" +
            "Remaining swaps: 8\n" +
            "Score: 0\n" +
            "Game quit!\n" +
            "State of game when quit:\n" +
            "G R B Y\n" +
            "R G B Y\n" +
            "G R B Y\n" +
            "R G B Y\n" +
            "Remaining swaps: 8\n" +
            "Score: 0\n", out.toString());
  }

  @Test
  public void testSwapExceptions() {
    gameModel = new FourPieceSameGame();
    Appendable out = new StringBuilder();
    c = new SameGameTextController<Piece>(new StringReader("s 1 2 t 1 1 1 2 q"),
            out);
    c.playGame(gameModel, 4, 4, 10, false);
    assertEquals("R G B Y\n" +
            "R G B Y\n" +
            "R G B Y\n" +
            "R G B Y\n" +
            "Remaining swaps: 10\n" +
            "Score: 0\n" +
            "Invalid command. Try again. java.lang.NumberFormatException: " +
            "For input string: \"t\"\n" +
            "G R B Y\n" +
            "R G B Y\n" +
            "R G B Y\n" +
            "R G B Y\n" +
            "Remaining swaps: 9\n" +
            "Score: 0\n" +
            "G R B Y\n" +
            "R G B Y\n" +
            "R G B Y\n" +
            "R G B Y\n" +
            "Remaining swaps: 9\n" +
            "Score: 0\n" +
            "G R B Y\n" +
            "R G B Y\n" +
            "R G B Y\n" +
            "R G B Y\n" +
            "Remaining swaps: 9\n" +
            "Score: 0\n" +
            "Game quit!\n" +
            "State of game when quit:\n" +
            "G R B Y\n" +
            "R G B Y\n" +
            "R G B Y\n" +
            "R G B Y\n" +
            "Remaining swaps: 9\n" +
            "Score: 0\n", out.toString());
  }

  @Test
  public void testQuitMidGame() {
    gameModel = new FourPieceSameGame();
    Appendable out = new StringBuilder();
    c = new SameGameTextController<Piece>(new StringReader("s 1 q 2"),
            out);
    c.playGame(gameModel, 4, 4, 10, false);
    assertEquals("R G B Y\n" +
            "R G B Y\n" +
            "R G B Y\n" +
            "R G B Y\n" +
            "Remaining swaps: 10\n" +
            "Score: 0\n" +
            "Game quit!\n" +
            "State of game when quit:\n" +
            "R G B Y\n" +
            "R G B Y\n" +
            "R G B Y\n" +
            "R G B Y\n" +
            "Remaining swaps: 10\n" +
            "Score: 0\n", out.toString());
  }

  @Test
  public void testNonIntegerGarbage() {
    Appendable out = new StringBuilder();
    SameGameModel<Piece> mock = new FourPieceSameGame();
    Readable in = new StringReader("m 2 -2 25 q");
    SameGameController<Piece> c = new SameGameTextController<>(in, out);
    c.playGame(mock, 4, 4, 10, false);
    assertTrue(out.toString().contains("Invalid"));
    assertTrue(out.toString().contains("Game quit"));
  }

  @Test
  public void testEndGameWithNullBoard() {
    SameGameModel<Piece> emptyBoard = new FourPieceSameGame();
    Appendable out = new StringBuilder();
    c = new SameGameTextController<Piece>(new StringReader("m 1 1"),
            out);
    c.playGame(emptyBoard, nullBoard, 2);
    assertTrue(out.toString().contains("Game over."));

  }

  @Test
  public void testRemoveMatchInvalidMove() {
    gameModel = new FourPieceSameGame();
    Appendable out = new StringBuilder();
    c = new SameGameTextController<Piece>(new StringReader("s 1 1 1 2 m 1 2 q"),
            out);
    c.playGame(gameModel, 4, 4, 10, false);
    assertTrue(out.toString().contains("Invalid move. Try again."));

  }

  @Test
  public void testReadableFailure() {
    gameModel = new FourPieceSameGame();
    Appendable out = new StringBuilder();
    c = new SameGameTextController<Piece>(new StringReader(""),
            out);
    assertThrows("No more input.", IllegalStateException.class, () ->
            c.playGame(gameModel, 4, 4, 10, false));
  }

  @Test
  public void testNullModel() {
    nullModel = new FourPieceSameGame();
    Appendable out = new StringBuilder();
    c = new SameGameTextController<Piece>(new StringReader(""),
            out);
    assertThrows("Model cannot be null.\n", IllegalStateException.class, () ->
            c.playGame(nullModel, 4, 4, 10, false));
  }

  @Test
  public void testStartingInvalidGame() {
    SameGameModel<Piece> m = new FourPieceSameGame();
    Appendable out = new StringBuilder();
    c = new SameGameTextController<Piece>(new StringReader(""),
            out);
    assertThrows("Couldn't start game.\n", IllegalStateException.class, () ->
            c.playGame(m, 0, 0, 10, false));
  }

  @Test(expected = IllegalStateException.class)
  public void testFailingAppendable() {
    SameGameModel<Piece> m = new FourPieceSameGame();
    StringReader input = new StringReader("2 2 1 1 3 3 1 2 1 3 2 3 2 1 3 1 3 2");
    Appendable gameLog = new FailingAppendable();
    SameGameController<Piece> c = new SameGameTextController<Piece>(input, gameLog);
    c.playGame(m, 4, 4, 10, false);
  }


}
