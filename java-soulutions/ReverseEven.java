import java.io.IOException;
import java.util.Arrays;
import java.util.Scanner;

public class ReverseEven {
    public static void main(String[] args) throws IOException {
        int[][] ints = new int[0][];
        FastScanner fast = new FastScanner(System.in);
        while (fast.hasNextLine()) {
            ints = Arrays.copyOf(ints, ints.length +1);
            String s = fast.nextLine();
            FastScanner fast2 = new FastScanner(s);
            ints[ints.length - 1] = new int[0];
            while (fast2.hasNextInt()) {
                int in = fast2.nextInt();
                ints[ints.length - 1] = Arrays.copyOf(ints[ints.length - 1], ints[ints.length - 1].length + 1);
                int last = ints[ints.length - 1].length - 1;
                ints[ints.length - 1][last] = in;
            }
        }
        for (int i = ints.length - 1; i >= 0; i--) {
            if (ints[i].length == 0) {
                System.out.println();
            }
            for (int j = ints[i].length - 1; j >= 0; j--) {
                if ((ints[i][j] % 2) == 0) {
                    System.out.print(ints[i][j] + " ");
                } if (j == 0) {
//            if (i != 0) {
                    System.out.println();
//            }
                }
                //sc.close();
            }
        }
    }
}





