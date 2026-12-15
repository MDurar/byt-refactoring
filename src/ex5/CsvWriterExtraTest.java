package ex5;

import org.junit.Test;

import java.io.StringWriter;

import static org.junit.Assert.assertEquals;

/**
 * Additional tests written during refactoring. The original CsvWriterTest is unchanged;
 * it only printed to the console, these tests check the output.
 */
public class CsvWriterExtraTest {

	private static final String[][] LINES = new String[][] {
			new String[] {},
			new String[] { "only one field" },
			new String[] { "two", "fields" },
			new String[] { "", "contents", "several words included" },
			new String[] { ",", "embedded , commas, included", "trailing comma," },
			new String[] { "\"", "embedded \" quotes", "multiple \"\"\" quotes\"\"" },
			new String[] { "mixed commas, and \"quotes\"", "simple field" } };

	private static final String[] EXPECTED = new String[] {
			"",
			"only one field",
			"two,fields",
			",contents,several words included",
			"\",\",\"embedded , commas, included\",\"trailing comma,\"",
			"\"\"\"\",\"embedded \"\" quotes\",\"multiple \"\"\"\"\"\" quotes\"\"\"\"\"",
			"\"mixed commas, and \"\"quotes\"\"\",simple field" };

	@Test
	public void testWriterOutput() {
		StringWriter output = new StringWriter();
		new CsvWriter(output).write(LINES);

		String expected = String.join(System.lineSeparator(), EXPECTED) + System.lineSeparator();
		assertEquals(expected, output.toString());
	}

	@Test
	public void testFormatter() {
		CsvFormatter formatter = new CsvFormatter();
		for (int i = 0; i < LINES.length; i++)
			assertEquals(EXPECTED[i], formatter.formatLine(LINES[i]));
	}
}
