import java.io.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class WordStatInput {
    public static void main(String[] args) {
        Map<String, Integer> stat = new LinkedHashMap<>();
        int cnt = 0;
        try (FastScanner sc = new FastScanner(new FileInputStream(args[0]))) {
            String line;
            while ((line = sc.nextLineNoThrow()) != null) {
                try (FastScanner sc2 = new FastScanner(line)) {
                    String next;
                    while ((next = sc2.nextNoThrowWspp()) != null) {
                        stat.put(next.toLowerCase(), stat.getOrDefault(next.toLowerCase(), 0) + 1);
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
            for (String word : stat.keySet()) {
                writer.append(word + " " + stat.get(word) + '\n');
            }
        } catch (IOException ignore) {

        }
        /*try {
            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(args[1]), "UTF8"));
            BufferedReader reader  = new BufferedReader(new InputStreamReader(new FileInputStream(args[0]), "UTF8"));
            LinkedHashMap<String,Integer> map = new LinkedHashMap<>();
            String str = reader.readLine();
            while (str != null) {
                int l = -1;
                int r = -1;
                for (int i = 0; i < str.length(); i++) {
                    if ((Character.isLetter(str.charAt(i))) | (str.charAt(i) == '\'') | Character.DASH_PUNCTUATION == Character.getType(str.charAt(i))){
                        if (l == -1){
                            l = i;
                        }
                    } else {
                        if (l != -1){
                            r = i;
                            String word = str.substring(l, r);
                            String wordlow = word.toLowerCase();
                            map.put(wordlow, map.getOrDefault(wordlow, 0)+1);

                            l = -1;
                        }
                    }
                }
                if (l != -1){
                    String word = str.substring(l, str.length());
                    String wordlow = word.toLowerCase();
                    map.put(wordlow, map.getOrDefault(wordlow, 0)+1);
                }
                str = reader.readLine();
            }
            reader.close();

            for (String word : map.keySet()){
                writer.append(word + " " + map.get(word) + '\n');
            }
            writer.close();

        } catch (IOException e) {
            e.printStackTrace();
        }

    }*/

    }
}