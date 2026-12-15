package ex3;

/** Each operator knows its own symbol and how to calculate its result. */
public enum Operator {
	ADD('+') {
		@Override
		public int apply(int left, int right) {
			return left + right;
		}
	},
	SUBTRACT('-') {
		@Override
		public int apply(int left, int right) {
			return left - right;
		}
	},
	MULTIPLY('*') {
		@Override
		public int apply(int left, int right) {
			return left * right;
		}
	},
	DIVIDE('/') {
		@Override
		public int apply(int left, int right) {
			return left / right;
		}
	};

	private final char symbol;

	Operator(char symbol) {
		this.symbol = symbol;
	}

	public abstract int apply(int left, int right);

	public static Operator fromSymbol(char symbol) {
		for (Operator operator : values())
			if (operator.symbol == symbol)
				return operator;
		throw new IllegalArgumentException("Unknown operator: " + symbol);
	}
}
