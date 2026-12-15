package ex6;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

/** Additional tests written during refactoring. The original TicTacToeTest is unchanged. */
public class TicTacToeExtraTest {

	@Test
	public void testMakeMoveDoesNotChangeOriginalGame() {
		TicTacToe game = new TicTacToe("XX-------");
		TicTacToe next = game.makeMove(2, 'X');

		assertEquals('X', next.winner());
		assertEquals('-', game.winner());
	}

	@Test
	public void testWinningMoveIsPreferredOverFirstEmptySquare() {
		TicTacToe game = new TicTacToe("-------XX");
		assertEquals(6, game.suggestMove('X'));
		assertEquals(0, game.suggestMove('O'));
	}
}
