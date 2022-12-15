package expression;

import java.util.Objects;

public class Variable implements Operand{

    private final String str;

    public Variable (final String str) {
        this.str = str;
    }
    @Override
    public int evaluate(int x, int y, int z) {
        switch (str){
            case "x":
                return x;
            case "y":
                return y;
            case "z":
                return z;
            default:
                return 0;
        }
    }

    @Override
    public int evaluate(int x) {
        return x;
    }

    public String toString() {
        return str;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Variable variable = (Variable) o;
        return Objects.equals(str, variable.str);
    }

    @Override
    public int hashCode() {
        return Objects.hash(str);
    }
}
