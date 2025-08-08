package cs3500.samegame;

import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import cs3500.samegame.model.hw02.FourPieceSameGame;
import cs3500.samegame.model.hw02.Piece;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

/**
 * Testing the methods within GameModel to test functionality.
 * Tests functionality, exceptions.
 */
public class TestModel {

  private FourPieceSameGame g1 = new FourPieceSameGame();
  private FourPieceSameGame g2 = new FourPieceSameGame();
  private FourPieceSameGame g3 = new FourPieceSameGame();
  private FourPieceSameGame nr1 = new FourPieceSameGame();
  private List<List<Piece>> invalidBoard;
  private List<List<Piece>> board;
  private List<List<Piece>> testBoard;
  private List<List<Piece>> testBoard1;

  private FourPieceSameGame nullG = new FourPieceSameGame();
  private final FourPieceSameGame gameOverGame = new FourPieceSameGame();

  @Before
  public void setUp() {
    List<Piece> nullPieces;
    List<Piece> nullLine;
    List<Piece> line2;
    g1 = new FourPieceSameGame();
    g2 = new FourPieceSameGame();
    g3 = new FourPieceSameGame();
    nr1 = new FourPieceSameGame();
    nullG = new FourPieceSameGame();
    g1.startGame(4, 4, 10, false);
    nullLine = new ArrayList<>();
    nullLine.add(null);
    nullLine.add(null);
    nullLine.add(null);
    nullLine.add(null);

    line2 = new ArrayList<>();
    line2.add(Piece.RED);
    line2.add(null);
    line2.add(Piece.YELLOW);
    line2.add(Piece.BLUE);


    board = new ArrayList<>(List.of(
            new ArrayList<>(List.of(Piece.RED, Piece.GREEN, Piece.GREEN)),
            new ArrayList<>(List.of(Piece.RED, Piece.BLUE, Piece.BLUE)),
            new ArrayList<>(List.of(Piece.RED, Piece.YELLOW, Piece.RED))));

    testBoard = new ArrayList<>(List.of(
            nullLine, line2,
            new ArrayList<>(List.of(Piece.GREEN, Piece.BLUE, Piece.BLUE, Piece.GREEN))));

    testBoard1 = new ArrayList<>(List.of(
            nullLine, line2,
            new ArrayList<>(List.of(Piece.GREEN, Piece.BLUE, Piece.BLUE, Piece.BLUE))));

    invalidBoard = new ArrayList<>(List.of(
            new ArrayList<>(List.of(Piece.RED, Piece.GREEN)),
            new ArrayList<>(List.of(Piece.RED, Piece.BLUE, Piece.GREEN)),
            new ArrayList<>(List.of(Piece.RED, Piece.YELLOW, Piece.RED))));


    nullPieces = new ArrayList<>();
    nullPieces.add(null);
    nullPieces.add(null);
    nullPieces.add(null);
    List<List<Piece>> nullBoard = new ArrayList<>(List.of(nullPieces, nullPieces, nullPieces));
    nullG.startGame(nullBoard, 2);
    gameOverGame.startGame(2, 2, 2, false);


  }

  @Test
  public void testPieceAt() {
    assertThrows("Game has not started.", IllegalStateException.class, () ->
            nr1.pieceAt(0, 0));
    assertThrows("Index out of bounds.", IllegalArgumentException.class, () ->
            g1.pieceAt(5, 0));
    assertThrows("Index out of bounds.", IllegalArgumentException.class, () ->
            g1.pieceAt(-1, 0));
    assertThrows("Index out of bounds.", IllegalArgumentException.class, () ->
            g1.pieceAt(0, -1));
    assertEquals(Piece.RED, g1.pieceAt(0, 0));
    assertEquals(Piece.GREEN, g1.pieceAt(0, 1));
    assertEquals(Piece.BLUE, g1.pieceAt(0, 2));
    assertEquals(Piece.YELLOW, g1.pieceAt(0, 3));
  }

  @Test
  public void testStartGameWithInputs() {
    assertThrows("rows and cols must be greater than 0",
            IllegalArgumentException.class, () ->
                    nr1.startGame(0, 0, 1, true));
    assertThrows("rows and cols must be greater than 0",
            IllegalArgumentException.class, () ->
                    nr1.startGame(1, 0, 1, true));
    assertThrows("rows and cols must be greater than 0",
            IllegalArgumentException.class, () ->
                    nr1.startGame(0, 1, 1, true));
    assertThrows("Swaps is negative.",
            IllegalArgumentException.class, () ->
                    nr1.startGame(0, 0, -1, true));
    assertThrows("Game has already started.",
            IllegalStateException.class, () ->
                    g1.startGame(0, 0, 1, true));
    nr1.startGame(2,3,10,false);
    assertEquals(2, nr1.width());
    assertEquals(3, nr1.length());
    assertEquals(10, nr1.remainingSwaps());
    assertEquals(Piece.RED, nr1.pieceAt(0, 0));
    assertEquals(Piece.GREEN, nr1.pieceAt(0, 1));
    assertEquals(Piece.BLUE, nr1.pieceAt(0, 2));
    assertEquals(Piece.YELLOW, nr1.pieceAt(1, 0));
    assertEquals(Piece.RED, nr1.pieceAt(1, 1));
    assertEquals(Piece.GREEN, nr1.pieceAt(1, 2));
  }

  @Test
  public void testStartGameWithBoard() {
    assertThrows("Game has already started.",
            IllegalStateException.class, () ->
                    g1.startGame(this.board, 1));
    assertThrows("Swaps cannot be negative.",
            IllegalArgumentException.class, () ->
                    g2.startGame(this.board, -1));
    assertThrows("Invalid board.",
            IllegalArgumentException.class, () ->
                    g2.startGame(null, 1));
    assertThrows("Invalid board.",
            IllegalArgumentException.class, () ->
                    g2.startGame(new ArrayList<>(), 1));
    assertThrows("Invalid board.",
            IllegalArgumentException.class, () ->
                    g2.startGame(new ArrayList<>(), 1));
    assertThrows("Invalid board.",
            IllegalArgumentException.class, () ->
                    g2.startGame(this.invalidBoard, 1));
    g2.startGame(this.board, 10);
    assertEquals(Piece.RED, g2.pieceAt(0, 0));
    assertEquals(Piece.GREEN, g2.pieceAt(0, 1));
    assertEquals(Piece.GREEN, g2.pieceAt(0, 2));
    assertEquals(Piece.RED, g2.pieceAt(1, 0));
    assertEquals(Piece.BLUE, g2.pieceAt(1, 1));
    assertEquals(Piece.RED, g2.pieceAt(2, 0));
    assertEquals(Piece.YELLOW, g2.pieceAt(2, 1));
    assertEquals(Piece.RED, g2.pieceAt(2, 2));
    assertEquals(3, g2.width());
    assertEquals(3, g2.length());

  }

  @Test
  public void testPieceSwap() {
    assertThrows("Game has not started.", IllegalStateException.class, () ->
            nr1.swap(0, 0, 0, 1));
    assertThrows("Index is out of bounds.", IllegalArgumentException.class, () ->
            g1.swap(-1, 0, 0, 0));
    assertThrows("Index is out of bounds.", IllegalArgumentException.class, () ->
            g1.swap(1, -1, 0, 0));
    assertThrows("Index is out of bounds.", IllegalArgumentException.class, () ->
            g1.swap(0, 0, -1, 0));
    assertThrows("Index is out of bounds.", IllegalArgumentException.class, () ->
            g1.swap(1, 0, 0, -1));
    assertThrows("Index is out of bounds.", IllegalArgumentException.class, () ->
            g1.swap(0, 0, 4, 0));
    assertThrows("Index is out of bounds.", IllegalArgumentException.class, () ->
            g1.swap(4, 0, 0, 0));
    assertThrows("Cannot swap a piece to itself.", IllegalStateException.class, () ->
            g1.swap(0, 0, 0, 0));
    assertThrows("Game is over.", IllegalStateException.class, () ->
            nullG.swap(0, 0, 0, 1));
    assertEquals(Piece.GREEN, g1.pieceAt(0, 1));
    assertEquals(Piece.RED, g1.pieceAt(0, 0));
    g1.swap(0, 0, 0, 1);
    assertEquals(Piece.RED, g1.pieceAt(0, 1));
    assertEquals(Piece.GREEN, g1.pieceAt(0, 0));
    assertEquals(9, g1.remainingSwaps());

  }

  @Test
  public void testLength() {
    assertThrows("Game has not started.", IllegalStateException.class, () ->
            nr1.length());
    assertEquals(4, g1.length());
    nr1.startGame(2, 3, 10, false);
    assertEquals(3, nr1.length());
  }

  @Test
  public void testWidth() {
    assertThrows("Game has not started.", IllegalStateException.class, () ->
            nr1.width());
    assertEquals(4, g1.length());
    nr1.startGame(2, 3, 10, false);
    assertEquals(2, nr1.width());

  }

  @Test
  public void testRemainingSwaps() {
    assertThrows("Game has not started.", IllegalStateException.class, () ->
            nr1.width());
    assertEquals(10, g1.remainingSwaps());
    g1.swap(2, 2, 2, 1);
    assertEquals(9, g1.remainingSwaps());
  }

  @Test
  public void testScore() {
    assertThrows("Game has not started.", IllegalStateException.class, () ->
            nr1.width());
    assertEquals(0, g1.score());
  }

  @Test
  public void testGameOver() {
    assertThrows("Game has not started.", IllegalStateException.class, () ->
            nr1.gameOver());
    assertTrue(nullG.gameOver());
    assertTrue(gameOverGame.gameOver());
  }

  @Test
  public void testRemovePiece() {
    assertThrows("Game has not started.", IllegalStateException.class, () ->
            nr1.removeMatch(0, 0));
    assertThrows("Game is over.", IllegalStateException.class, () ->
            nullG.removeMatch(0, 0));
    assertThrows("Index is out of bounds.", IllegalArgumentException.class, () ->
            g1.removeMatch(5, 0));
    assertThrows("Index is out of bounds.", IllegalArgumentException.class, () ->
            g1.removeMatch(-1, 0));
    assertThrows("Index is out of bounds.", IllegalArgumentException.class, () ->
            g1.removeMatch(0, 5));
    g2.startGame(board, 10);
    g2.removeMatch(0, 0);
    assertNull(g2.pieceAt(0, 0));
    assertNull(g2.pieceAt(1, 0));
    assertNull(g2.pieceAt(2, 0));

  }

  @Test
  public void testGameOverTest() {
    g3.startGame(testBoard, 0);
    assertTrue(g3.gameOver());
    nr1.startGame(testBoard1, 0);
    assertFalse(nr1.gameOver());
  }


  @Test
  public void testIllegalMatch() {
    g2.startGame(board, 10);
    assertThrows("Invalid match.", IllegalStateException.class, () ->
            g2.removeMatch(0, 1));
    assertThrows("Invalid match.", IllegalStateException.class, () ->
            g2.removeMatch(0, 2));
    assertThrows("Invalid match.", IllegalStateException.class, () ->
            g2.removeMatch(1, 1));
    assertThrows("Invalid match.", IllegalStateException.class, () ->
            g2.removeMatch(1, 2));
    assertThrows("Invalid match.", IllegalStateException.class, () ->
            g2.removeMatch(2, 1));
  }

  @Test
  public void testPlayFullGame() {
    nr1.startGame(4, 4, 10, false);
    nr1.swap(0, 0, 0, 1);
    nr1.swap(0, 1, 0, 0);
    nr1.removeMatch(0, 0);
    nr1.removeMatch(0, 1);
    nr1.removeMatch(0, 2);
    nr1.removeMatch(0, 3);
    assertTrue(nr1.gameOver());
  }



}
