import java.io.*;
import java.util.*;

record Position(int row, int col) {
}
public class Wspp {
    public static void main(String[] args) {
        Map<String, List<Integer>> stat = new LinkedHashMap<>();
        int cnt = 0;
        try (FastScanner sc = new FastScanner(new FileInputStream(args[0]))) {
            String line;
            while ((line = sc.nextLineNoThrow()) != null) {
                try (FastScanner sc2 = new FastScanner(line)) {
                    String next;
                    while ((next = sc2.nextNoThrowWspp()) != null) {
                        if (stat.containsKey(next.toLowerCase())) {
                            stat.get(next.toLowerCase()).add(cnt);
                        } else {
                            List<Integer> singleton = new ArrayList<>();
                            singleton.add(cnt);
                            stat.put(next.toLowerCase(), singleton);
                        }
                        cnt++;
                    }
                } catch (IOException e) {
                    int i = 0;
                }
            }
        } catch (IOException e) {
            System.err.println("Cannot close scanner");
            System.exit(1);
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(args[1]))) {
            for (var entry: stat.entrySet()) {
                String word = entry.getKey();
                List<Integer> positions = entry.getValue();

                writer.write(word + " " + positions.size());
                for (var pos : positions) {
                    writer.write(" " + (pos+1));
                }
                writer.newLine();
            }
        } catch (IOException ignore) {

        }
    }
}


