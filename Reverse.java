import java.io.IOException;
import java.util.Arrays;

public class Reverse {
    public static void main(String[] args) throws IOException {
        FastScanner fast = new FastScanner(System.in);
        int[][] ints = new int[0][];
        String s;
        while ((s = fast.nextLineNoThrow()) != null) {
            ints = Arrays.copyOf(ints, ints.length + 1);
            try (FastScanner fast_2 = new FastScanner(s)) {
                ints[ints.length - 1] = new int[0];
                long in;
                while ((in = fast_2.nextIntNoThrow(10)) != (long) Integer.MIN_VALUE - 1) {
                    ints[ints.length - 1] = Arrays.copyOf(ints[ints.length - 1], ints[ints.length - 1].length + 1);
                    int last = ints[ints.length - 1].length - 1;
                    ints[ints.length - 1][last] = (int) in;
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        } for (int i = ints.length - 1; i >= 0; i--) {
            for (int j = ints[i].length - 1; j >= 0; j--) {
                System.out.print(ints[i][j] + " ");
            }
//            if (i != 0) {
            System.out.println();
//            }
        }
        //sc.close();
    }


}


