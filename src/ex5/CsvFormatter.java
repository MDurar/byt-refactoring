package ex5;

/** Knows the CSV rules: how fields are separated, when they are quoted and how quotes are escaped. */
public class CsvFormatter {
	private static final String SEPARATOR = ",";
	private static final String QUOTE = "\"";
	private static final String ESCAPED_QUOTE = QUOTE + QUOTE;

	public String formatLine(String[] fields) {
		StringBuilder line = new StringBuilder();
		for (int i = 0; i < fields.length; i++) {
			if (i > 0)
				line.append(SEPARATOR);
			line.append(formatField(fields[i]));
		}
		return line.toString();
	}

	public String formatField(String field) {
		return needsQuotes(field) ? quote(field) : field;
	}

	private boolean needsQuotes(String field) {
		return field.contains(SEPARATOR) || field.contains(QUOTE);
	}

	private String quote(String field) {
		return QUOTE + field.replace(QUOTE, ESCAPED_QUOTE) + QUOTE;
	}
}
