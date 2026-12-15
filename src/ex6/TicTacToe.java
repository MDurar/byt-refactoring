package ex6;

public class TicTacToe {
	public static final char EMPTY = '-';
	public static final int NO_MOVE = -1;
	private static final int BOARD_SIZE = 9;

	private static final int[][] WINNING_LINES = {
			{ 0, 1, 2 }, { 3, 4, 5 }, { 6, 7, 8 }, // rows
			{ 0, 3, 6 }, { 1, 4, 7 }, { 2, 5, 8 }, // columns
			{ 0, 4, 8 }, { 2, 4, 6 }               // diagonals
	};

	private final StringBuilder board;

	public TicTacToe(String s) {
		board = new StringBuilder(s);
	}

	public TicTacToe(String s, int position, char player) {
		this(s);
		board.setCharAt(position, player);
	}

	public int suggestMove(char player) {
		int winningMove = findWinningMove(player);
		if (winningMove != NO_MOVE)
			return winningMove;
		return findFirstEmptySquare();
	}

	public TicTacToe makeMove(int position, char player) {
		return new TicTacToe(board.toString(), position, player);
	}

	public char winner() {
		for (int[] line : WINNING_LINES) {
			char owner = lineOwner(line);
			if (owner != EMPTY)
				return owner;
		}
		return EMPTY;
	}

	private int findWinningMove(char player) {
		for (int i = 0; i < BOARD_SIZE; i++)
			if (isEmpty(i) && makeMove(i, player).winner() == player)
				return i;
		return NO_MOVE;
	}

	private int findFirstEmptySquare() {
		for (int i = 0; i < BOARD_SIZE; i++)
			if (isEmpty(i))
				return i;
		return NO_MOVE;
	}

	/** Returns the player who holds all three squares of the line, or EMPTY. */
	private char lineOwner(int[] line) {
		char first = board.charAt(line[0]);
		if (first != EMPTY && board.charAt(line[1]) == first && board.charAt(line[2]) == first)
			return first;
		return EMPTY;
	}

	private boolean isEmpty(int position) {
		return board.charAt(position) == EMPTY;
	}
}
