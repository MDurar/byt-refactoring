package ex1;

import org.junit.Test;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/** Additional tests written during refactoring. The original MatcherTest is unchanged. */
public class MatcherExtraTest {

	@Test
	public void testMatchDoesNotChangeInput() {
		int[] actual = new int[] { 12, 55, 25, 110 };
		new Matcher().match(new int[] { 10, 50, 30, 98 }, actual, 100, 5);
		assertArrayEquals(new int[] { 12, 55, 25, 110 }, actual);
	}

	@Test
	public void testBoundaryOfDelta() {
		Matcher matcher = new Matcher();
		assertTrue(matcher.match(new int[] { 10 }, new int[] { 15 }, 100, 5));
		assertFalse(matcher.match(new int[] { 10 }, new int[] { 16 }, 100, 5));
	}
}
