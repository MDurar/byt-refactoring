package ex2;

import java.util.Properties;

public class Configuration {
	// Package-private (not public): only classes in ex2 (e.g. the existing test) can read them
	// directly; all other code uses the getters below.
	int interval;

	int duration;

	int departure;

	public void load(Properties props) throws ConfigurationException {
		interval = readPositiveInt(props, "interval", "monitor interval");

		duration = readPositiveInt(props, "duration", "duration");
		requireMultipleOfInterval(duration, "duration");

		departure = readPositiveInt(props, "departure", "departure offset");
		requireMultipleOfInterval(departure, "departure");
	}

	private int readPositiveInt(Properties props, String key, String missingMessage)
			throws ConfigurationException {
		String valueString = props.getProperty(key);
		if (valueString == null)
			throw new ConfigurationException(missingMessage);

		int value;
		try {
			value = Integer.parseInt(valueString.trim());
		} catch (NumberFormatException e) {
			throw new ConfigurationException(key + " is not a number", e);
		}

		if (value <= 0)
			throw new ConfigurationException(key + " > 0");
		return value;
	}

	private void requireMultipleOfInterval(int value, String key) throws ConfigurationException {
		if (value % interval != 0)
			throw new ConfigurationException(key + " % interval");
	}

	public int getInterval() {
		return interval;
	}

	public int getDuration() {
		return duration;
	}

	public int getDeparture() {
		return departure;
	}
}
