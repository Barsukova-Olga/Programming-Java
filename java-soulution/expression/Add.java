package expression;

public class Add extends Binary{

    public Add(Operand left, Operand right) {
        super("+", left, right);
    }
    @Override
    public int calc(int a, int b) {
        return a+b;
    }


}
