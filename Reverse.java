import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Reverse {
    public static void main(String[] args) throws IOException {
        FastScanner fast = new FastScanner(System.in);
        List<List<Integer>> ints = new ArrayList<>();
        String s;
        while ((s = fast.nextLineNoThrow()) != null) {
            ints.add(new ArrayList<>());
            try (FastScanner fast_2 = new FastScanner(s)) {
                long in;
                while ((in = fast_2.nextIntNoThrow(10)) != (long) Integer.MIN_VALUE - 1) {
                    ints.get(ints.size() - 1).add((int) in);
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        } for (int i = ints.size() - 1; i >= 0; i--) {
            for (int j = ints.get(i).size() - 1; j >= 0; j--) {
                System.out.print(ints.get(i).get(j) + " ");
            }
//            if (i != 0) {
            System.out.println();
//            }
        }
        //sc.close();
    }


}


