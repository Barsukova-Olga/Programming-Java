import java.io.IOException;
import java.util.*;

public class ReverseOct {
    public static void main(String[] args) throws Exception {
        Map<String, int[]> map = new HashMap<>();
        try (FastScanner fast = new FastScanner(System.in)) {
            List<List<Long>> ints = new ArrayList<>();
            String s;
            while ((s = fast.nextLineNoThrow()) != null) {
                ints.add(new ArrayList<>());
                try (FastScanner fast_2 = new FastScanner(s)) {
                    while (true) {
                        try {
                            ints.get(ints.size() - 1).add(fast_2.nextLong(8));
                        } catch (NoSuchElementException ignore) {
                            break;

                        }
                    }
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
            for (int i = ints.size() - 1; i >= 0; i--) {
                for (int j = ints.get(i).size() - 1; j >= 0; j--) {
                    System.out.print(Long.toString(ints.get(i).get(j), 8) + " ");
                }
//            if (i != 0) {
                System.out.println();
//            }
            }
        }
        //sc.close();
    }


}
