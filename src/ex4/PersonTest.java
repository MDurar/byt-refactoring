package ex4;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

/** Additional tests for the methods moved into Person. The original PersonClientsTest is unchanged. */
public class PersonTest {

	@Test
	public void testFullName() {
		assertEquals("Bob Smith", new Person("Smith", "Bob", null).getFullName());
		assertEquals("Jenny J Jones", new Person("Jones", "Jenny", "J").getFullName());
	}

	@Test
	public void testLastNameFirst() {
		assertEquals("Smith, Bob", new Person("Smith", "Bob", null).getLastNameFirst());
		assertEquals("Jones, Jenny J", new Person("Jones", "Jenny", "J").getLastNameFirst());
	}
}
