package cs3500.samegame;

import org.junit.Test;

import cs3500.samegame.model.hw02.Piece;

import static org.junit.Assert.assertEquals;

/**
 * Testing the public Piece method functionality.
 */
public class TestPiece {


  @Test
  public void testPieceString() {
    assertEquals("R", Piece.RED.toString());
    assertEquals("Y", Piece.YELLOW.toString());
    assertEquals("G", Piece.GREEN.toString());
    assertEquals("B", Piece.BLUE.toString());
  }

}
