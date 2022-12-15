package expression;

import java.util.Objects;

public class Const implements Operand{
    private final int consta;

    public Const( final int consta) {
        this.consta = consta;
    }
    @Override
    public int evaluate(int x) {
        return consta;
    }

    @Override
    public int evaluate(int x, int y, int z) {
        return consta;
    }

    public String toString() {
        return Integer.toString(consta);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Const aConst = (Const) o;
        return consta == aConst.consta;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.getClass(), consta);
    }
}
