package cs3500.samegame.hw04;

import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import cs3500.samegame.model.hw02.Piece;
import cs3500.samegame.model.hw04.AutoMatchSameGame;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

/**
 * Tests for AutoMatchSameGame variation.
 * Tests are for removeMatch and swap, implementing the autoMatch method,
 * checking whether the game is over, exceptions thrown.
 */
public class TestAutoMatchSameGame {
  private AutoMatchSameGame auto = new AutoMatchSameGame();
  private AutoMatchSameGame notStarted = new AutoMatchSameGame();

  List<List<Piece>> board;
  List<List<Piece>> board1;
  List<List<Piece>> board2;




  @Before
  public void setUp() {
    auto.startGame(4, 4, 10, false);
    board = new ArrayList<>(List.of(
            new ArrayList<>(List.of(Piece.YELLOW, Piece.GREEN, Piece.GREEN)),
            new ArrayList<>(List.of(Piece.GREEN, Piece.BLUE, Piece.BLUE)),
            new ArrayList<>(List.of(Piece.RED, Piece.RED, Piece.RED))));
    board1 = new ArrayList<>(List.of(
            new ArrayList<>(List.of(Piece.RED, Piece.GREEN, Piece.GREEN)),
            new ArrayList<>(List.of(Piece.GREEN, Piece.YELLOW, Piece.BLUE)),
            new ArrayList<>(List.of(Piece.RED, Piece.RED, Piece.RED))));
    board2 = new ArrayList<>(List.of(
            new ArrayList<>(List.of(Piece.YELLOW, Piece.GREEN, Piece.GREEN)),
            new ArrayList<>(List.of(Piece.RED, Piece.BLUE, Piece.BLUE)),
            new ArrayList<>(List.of(Piece.RED, Piece.RED, Piece.RED))));
  }

  @Test
  public void testAutoMatchFourByFourDeterministic() {
    auto.removeMatch(0, 0);
    assertNull(auto.pieceAt(0, 0));
    assertNull(auto.pieceAt(0, 1));
    assertNull(auto.pieceAt(0, 2));
    assertNull(auto.pieceAt(0, 3));
  }

  @Test
  public void testSwapAutoMatch() {
    auto.swap(0, 0, 0, 1);
    assertEquals(Piece.GREEN, auto.pieceAt(0, 0));
    assertNull(auto.pieceAt(1, 0));
    assertNull(auto.pieceAt(2, 0));
    assertNull(auto.pieceAt(1, 1));
  }

  @Test
  public void testGameOverAutoMatch() {
    auto.removeMatch(0, 0);
    assertTrue(auto.gameOver());
  }

  @Test
  public void testAutoMatchAtStartOfGameDoesNotMatch() {
    assertEquals(Piece.RED, auto.pieceAt(0, 0));
    assertEquals(Piece.GREEN, auto.pieceAt(0, 1));
    assertEquals(Piece.BLUE, auto.pieceAt(0, 2));
    assertEquals(Piece.YELLOW, auto.pieceAt(0, 3));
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
  public void testAutoMatchHorizontal() {
    notStarted.startGame(board, 10);
    notStarted.removeMatch(2, 0);
    assertNull(notStarted.pieceAt(2, 0));
    assertNull(notStarted.pieceAt(2, 1));
    assertNull(notStarted.pieceAt(2, 2));
  }

  @Test
  public void testInvalidMatch() {
    notStarted.startGame(board, 10);
    assertThrows("Invalid match.",
            IllegalStateException.class, () ->
                    notStarted.removeMatch(0, 2));
  }

  @Test
  public void testGameOverAfterSwap() {
    notStarted.startGame(board1, 10);
    notStarted.swap(0, 0, 1, 0);
    assertTrue(notStarted.gameOver());
  }

  @Test
  public void testGameOverAfterMatch() {
    notStarted.startGame(board2, 10);
    notStarted.removeMatch(1, 0);
    assertTrue(notStarted.gameOver());
  }
}
