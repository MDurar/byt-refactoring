package ex1;

public class Matcher {

	public boolean match(int[] expected, int[] actual, int clipLimit, int delta) {
		if (actual.length != expected.length)
			return false;

		for (int i = 0; i < actual.length; i++)
			if (!isWithinDelta(expected[i], clip(actual[i], clipLimit), delta))
				return false;

		return true;
	}

	private int clip(int value, int clipLimit) {
		return Math.min(value, clipLimit);
	}

	private boolean isWithinDelta(int expected, int actual, int delta) {
		return Math.abs(expected - actual) <= delta;
	}
}
