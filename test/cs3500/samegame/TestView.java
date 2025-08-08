package cs3500.samegame;

import org.junit.Before;
import org.junit.Test;


import cs3500.samegame.model.hw02.FourPieceSameGame;
import cs3500.samegame.model.hw02.Piece;
import cs3500.samegame.view.SameGameTextView;

import static org.junit.Assert.assertEquals;

/**
 * Testing the View public method functionality.
 */
public class TestView {

  FourPieceSameGame g1 = new FourPieceSameGame();



  @Before
  public void setUp() {
    g1.startGame(4, 4, 10, false);

  }

  SameGameTextView<Piece> view = new SameGameTextView<>(g1);

  @Test
  public void testViewToString() {
    assertEquals("R G B Y\nR G B Y\nR G B Y\nR G B Y", view.toString());

  }

}
