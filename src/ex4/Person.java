package ex4;

public class Person {
	private final String last;

	private final String first;

	private final String middle;

	public Person(String last, String first, String middle) {
		this.last = last;
		this.first = first;
		this.middle = middle;
	}

	public String getLast() {
		return last;
	}

	public String getFirst() {
		return first;
	}

	public String getMiddle() {
		return middle;
	}

	public boolean hasMiddle() {
		return middle != null;
	}

	/** "First Middle Last", e.g. "Jenny J Jones" */
	public String getFullName() {
		return first + " " + (hasMiddle() ? middle + " " : "") + last;
	}

	/** "Last, First Middle", e.g. "Jones, Jenny J" */
	public String getLastNameFirst() {
		return last + ", " + first + (hasMiddle() ? " " + middle : "");
	}
}
