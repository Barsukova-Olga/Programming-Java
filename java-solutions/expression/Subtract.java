package expression;

public class Subtract extends Binary {

    public Subtract(Operand left, Operand right){
        super("-", left, right);
    }
    @Override
    public int calc(int a, int b) {
        return a-b;
    }
}
