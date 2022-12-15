package expression;

public class Multiply extends Binary {

    public Multiply(Operand left, Operand right) {
        super("*", left, right);
    }

    @Override
    public int calc(int a, int b) {
        return a*b;
    }
}
