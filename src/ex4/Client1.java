package ex4;

import java.io.IOException;
import java.io.Writer;

public class Client1 {

	public static void printPerson(Writer out, Person person) throws IOException {
		out.write(person.getFullName());
	}

}
