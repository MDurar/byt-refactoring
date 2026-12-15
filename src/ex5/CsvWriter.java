package ex5;

import java.io.PrintWriter;
import java.io.Writer;

/** Knows only where the output goes; the CSV rules live in CsvFormatter. */
public class CsvWriter {
	private final PrintWriter out;
	private final CsvFormatter formatter = new CsvFormatter();

	public CsvWriter() {
		this(new PrintWriter(System.out));
	}

	public CsvWriter(Writer out) {
		this.out = (out instanceof PrintWriter) ? (PrintWriter) out : new PrintWriter(out);
	}

	public void write(String[][] lines) {
		for (String[] line : lines)
			out.println(formatter.formatLine(line));
		out.flush();
	}
}
