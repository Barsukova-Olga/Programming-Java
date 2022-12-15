package expression;

public class Divide extends Binary{

    public Divide (Operand left, Operand right) {
        super("/", left, right);
    }

    @Override
    public int calc(int a, int b) {
        return a/b;
    }

}
