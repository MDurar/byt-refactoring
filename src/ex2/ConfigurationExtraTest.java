package ex2;

import org.junit.Test;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.Properties;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/** Additional tests written during refactoring. The original ConfigurationTest is unchanged. */
public class ConfigurationExtraTest {

	@Test
	public void testGetters() throws Exception {
		Configuration config = new Configuration();
		config.load(loadInput("interval = 10\nduration = 100\ndeparture = 200\n"));

		assertEquals(10, config.getInterval());
		assertEquals(100, config.getDuration());
		assertEquals(200, config.getDeparture());
	}

	@Test
	public void testMissingValues() throws IOException {
		assertFails("duration = 100\ndeparture = 200\n");
		assertFails("interval = 10\ndeparture = 200\n");
		assertFails("interval = 10\nduration = 100\n");
	}

	@Test
	public void testNonNumericValueGivesConfigurationException() throws IOException {
		// Before refactoring this threw an unchecked NumberFormatException.
		assertFails("interval = ten\nduration = 100\ndeparture = 200\n");
	}

	private void assertFails(String data) throws IOException {
		boolean failed = false;
		try {
			new Configuration().load(loadInput(data));
		} catch (ConfigurationException e) {
			failed = true;
		}
		assertTrue(failed);
	}

	private Properties loadInput(String data) throws IOException {
		Properties input = new Properties();
		try (Reader reader = new StringReader(data)) {
			input.load(reader);
		}
		return input;
	}
}
