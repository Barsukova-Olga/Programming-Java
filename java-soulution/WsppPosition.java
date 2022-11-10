import java.io.*;
import java.util.*;

public class WsppPosition {
    public static void main(String[] args) {
        Map<String, WordEntry> stat = new LinkedHashMap<>();
        int row = 1;
        try (FastScanner sc = new FastScanner(new FileInputStream(args[0]))) {
            String line;
            while ((line = sc.nextLineNoThrow()) != null) {
                int col = 1;
                try (FastScanner sc2 = new FastScanner(line)) {
                    String next;
                    while ((next = sc2.nextNoThrowWspp()) != null) {
                        if (stat.containsKey(next.toLowerCase())) {
                            stat.get(next.toLowerCase()).add(row, col);
                        } else {
                            stat.put(next.toLowerCase(), new WordEntry(row, col));
                        }
                        col++;
                    }
                } catch (IOException ignore) {
                    int i = 0;
                }
                row++;
            }

        } catch (IOException e) {
            System.err.println("Cannot close scanner");
            System.exit(1);
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(args[1]))) {
            for (var entry : stat.entrySet()) {
                String word = entry.getKey();
                List<Position> positions = entry.getValue().getPositions();

                writer.write(word + " " + positions.size());
                for (var pos : positions) {
                    writer.write(" " + pos.row() + ":" + pos.col());
                }
                writer.newLine();
            }
        } catch (IOException ignore) {

        }
    }

    private record Position(int row, int col) { // :NOTE: 2 инта в объекте - много памяти
    }

    private static class WordEntry {
        private final List<Position> positions;

        public WordEntry(int row, int col) {
            positions = new ArrayList<>();
            positions.add(new Position(row, col));
        }

        public void add(int row, int col) {
            positions.add(new Position(row, col));
        }

        public List<Position> getPositions() {
            return positions;
        }

    }
}


