import java.io.*;
import java.util.*;

public class Wspp {
    public static void main(String[] args) {
        Map<String, List<Integer>> stat = new LinkedHashMap<>(); // :NOTE: список вместо массива - очень много памяти
        int cnt = 0;
        try (FastScanner sc = new FastScanner(new FileInputStream(args[0]))) {
            String line;
            while ((line = sc.nextLineNoThrow()) != null) {
                try (FastScanner sc2 = new FastScanner(line)) { // :NOTE: 2 прохода - долго и дорого
                    String next;
                    while ((next = sc2.nextNoThrowWspp()) != null) {
                        String lowerCase = next.toLowerCase();
                        if (stat.containsKey(lowerCase)) {
                            stat.get(lowerCase).add(cnt); // :NOTE: 2 похода в мапу вместо одного
                        } else {
                            List<Integer> singleton = new ArrayList<>();
                            singleton.add(cnt);
                            stat.put(lowerCase, singleton);
                        }
                        cnt++;
                    }
                } catch (IOException e) {
                    int i = 0; // :NOTE: обработать ошибки
                }
            }
        } catch (IOException e) {
            System.err.println("Cannot close scanner: " + e.getMessage());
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
            // :NOTE: обработать ошибки
        }
    }
}


