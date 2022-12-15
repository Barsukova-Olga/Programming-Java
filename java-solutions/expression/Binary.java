package expression;

import java.util.Objects;

public abstract class Binary implements Operand{
    //три аргумента

    private final String operator;
    private final Operand left;
    private final Operand right;

    public Binary(String s, Operand left, Operand right) {
        this.operator = s;
        this.left = left;
        this.right = right;
    }

    public abstract int calc(int a, int b);

    @Override
    public int evaluate(int x) {
        return calc(left.evaluate(x), right.evaluate(x));
    }

   public String toString() {
       return String.format("(%s %s %s)", left.toString(), operator, right.toString());
   }

    @Override
    public int evaluate(int x, int y, int z) {
        return calc(left.evaluate(x,y,z), right.evaluate(x,y,z));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Binary binary = (Binary) o;
        return Objects.equals(operator, binary.operator) && Objects.equals(left, binary.left) && Objects.equals(right, binary.right);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.getClass(), operator, left, right);
    }
}
