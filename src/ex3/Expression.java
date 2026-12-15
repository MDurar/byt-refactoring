package ex3;

import java.util.function.IntSupplier;

public class Expression {

	/** How this expression is calculated: either a constant or an operator applied to two sub-expressions. */
	private final IntSupplier evaluation;

	public Expression(int constant) {
		this.evaluation = () -> constant;
	}

	public Expression(char op, Expression left, Expression right) {
		this(Operator.fromSymbol(op), left, right);
	}

	public Expression(Operator operator, Expression left, Expression right) {
		this.evaluation = () -> operator.apply(left.evaluate(), right.evaluate());
	}

	public int evaluate() {
		return evaluation.getAsInt();
	}
}
