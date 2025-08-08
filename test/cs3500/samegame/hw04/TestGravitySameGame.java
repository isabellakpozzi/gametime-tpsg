package cs3500.samegame.hw04;

import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import cs3500.samegame.model.hw02.Piece;
import cs3500.samegame.model.hw04.GravitySameGame;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

/**
 * Tests for GravitySameGame variation.
 * Tests included for different types of removal, application of gravity,
 * checking whether game is over, testing for swap, testing exceptions.
 */
public class TestGravitySameGame {
  private GravitySameGame grav = new GravitySameGame();
  private GravitySameGame g2 = new GravitySameGame();
  private GravitySameGame notStarted = new GravitySameGame();

  List<List<Piece>> board;
  List<List<Piece>> board1;
  List<List<Piece>> board2;
  List<List<Piece>> irregular;
  List<List<Piece>> board3;
  List<List<Piece>> board4;






  @Before
  public void setUp() {
    grav.startGame(4, 4, 10, false);
    board = new ArrayList<>(List.of(
            new ArrayList<>(List.of(Piece.YELLOW, Piece.GREEN, Piece.GREEN)),
            new ArrayList<>(List.of(Piece.GREEN, Piece.BLUE, Piece.BLUE)),
            new ArrayList<>(List.of(Piece.RED, Piece.RED, Piece.RED))));
    board1 = new ArrayList<>(List.of(
            new ArrayList<>(List.of(Piece.YELLOW, Piece.GREEN, Piece.GREEN)),
            new ArrayList<>(List.of(Piece.RED, Piece.BLUE, Piece.BLUE)),
            new ArrayList<>(List.of(Piece.RED, Piece.RED, Piece.RED))));
    board2 = new ArrayList<>(List.of(
            new ArrayList<>(List.of(Piece.YELLOW, Piece.GREEN, Piece.GREEN)),
            new ArrayList<>(List.of(Piece.RED, Piece.BLUE, Piece.BLUE)),
            new ArrayList<>(List.of(Piece.RED, Piece.RED, Piece.RED))));
    board3 = new ArrayList<>(List.of(
            new ArrayList<>(List.of(Piece.YELLOW, Piece.GREEN, Piece.GREEN)),
            new ArrayList<>(List.of(Piece.RED, Piece.RED, Piece.RED)),
            new ArrayList<>(List.of(Piece.RED, Piece.RED, Piece.RED))));
    irregular = new ArrayList<>(List.of(
            new ArrayList<>(List.of(Piece.RED, Piece.GREEN, Piece.GREEN)),
            new ArrayList<>(List.of(Piece.GREEN, Piece.BLUE, Piece.BLUE)),
            new ArrayList<>(List.of(Piece.RED, Piece.RED, Piece.RED))));
    board4 = new ArrayList<>(List.of(
            new ArrayList<>(List.of(Piece.RED, Piece.YELLOW, Piece.GREEN)),
            new ArrayList<>(List.of(Piece.GREEN, Piece.BLUE, Piece.BLUE)),
            new ArrayList<>(List.of(Piece.RED, Piece.RED, Piece.RED))));
  }

  @Test
  public void testApplyGravityWithRowsColsStartGame() {
    grav.swap(0, 0, 0, 1);
    assertEquals(Piece.RED, grav.pieceAt(0, 1));
    grav.removeMatch(1, 0);
    assertNull(grav.pieceAt(1, 0));
    assertNull(grav.pieceAt(0, 0));
    assertEquals(Piece.GREEN, grav.pieceAt(3, 0));
    assertEquals(Piece.RED, grav.pieceAt(0, 1));
  }

  @Test
  public void testSwapWithGravity() {
    grav.swap(0, 0, 0, 1);
    assertEquals(Piece.RED, grav.pieceAt(0, 1));
    assertEquals(Piece.GREEN, grav.pieceAt(0, 0));
  }

  @Test
  public void testGravitySetBoardHorizontalRemoval() {
    g2.startGame(board, 10);
    g2.removeMatch(2, 0);
    assertEquals(Piece.GREEN, g2.pieceAt(2, 0));
    assertEquals(Piece.YELLOW, g2.pieceAt(1, 0));
    assertNull(g2.pieceAt(0, 0));
    assertNull(g2.pieceAt(0, 1));

  }


  @Test
  public void testGravitySetBoardVerticalRemoval() {
    g2.startGame(board1, 10);
    assertEquals(Piece.RED, g2.pieceAt(2, 0));
    g2.removeMatch(2, 0);
    assertEquals(Piece.YELLOW, g2.pieceAt(2, 0));
    assertNull(g2.pieceAt(0, 0));
    assertNull(g2.pieceAt(1, 0));
  }

  @Test
  public void testGameOverAfterMatch() {
    g2.startGame(board2, 10);
    g2.removeMatch(2, 0);
    assertTrue(g2.gameOver());
  }

  @Test
  public void testGameHasNotStarted() {
    assertThrows("Game has not started.",
            IllegalStateException.class, () ->
                    notStarted.swap(0, 0, 0, 1));
    assertThrows("Game has not started.",
            IllegalStateException.class, () ->
                    notStarted.removeMatch(0, 0));
  }

  @Test
  public void testInvalidMatches() {
    notStarted.startGame(board, 10);
    assertThrows("Invalid swap.",
            IllegalArgumentException.class, () ->
                    notStarted.swap(0, 0, 0, 10));
    assertThrows("Invalid match.",
            IllegalStateException.class, () ->
                    notStarted.removeMatch(0, 0));
  }

  @Test
  public void testGravityWithIrregularSpaces() {
    notStarted.startGame(irregular, 10);
    notStarted.removeMatch(2, 0);
    assertEquals(Piece.GREEN, notStarted.pieceAt(2, 0));
    assertEquals(Piece.RED, notStarted.pieceAt(1, 0));
  }

  @Test
  public void testAllPiecesFallTwice() {
    notStarted.startGame(board3, 10);
    notStarted.removeMatch(2, 0);
    assertEquals(Piece.YELLOW, notStarted.pieceAt(2, 0));
    assertEquals(Piece.GREEN, notStarted.pieceAt(2, 1));
    assertEquals(Piece.GREEN, notStarted.pieceAt(2, 2));
  }

  @Test
  public void testGameOverAfterSwap() {
    notStarted.startGame(board4, 10);
    notStarted.swap(0, 0, 1, 0);
    notStarted.removeMatch(2, 0);
    assertTrue(notStarted.gameOver());
  }

}
