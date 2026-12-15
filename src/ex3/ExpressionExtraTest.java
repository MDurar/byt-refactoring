package ex3;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/** Additional tests written during refactoring. The original ExpressionTest is unchanged. */
public class ExpressionExtraTest {

	@Test
	public void testOperatorEnumConstructor() {
		Expression e = new Expression(Operator.MULTIPLY, new Expression(6), new Expression(7));
		assertEquals(42, e.evaluate());
	}

	@Test
	public void testUnknownOperatorIsRejectedWhenCreated() {
		boolean failed = false;
		try {
			new Expression('%', new Expression(1), new Expression(2));
		} catch (IllegalArgumentException e) {
			failed = true;
		}
		assertTrue(failed);
	}
}
