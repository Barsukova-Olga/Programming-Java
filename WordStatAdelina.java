import java.io.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class WordStatAdelina {
    public static void main(String[] args) {
    try {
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

}
}
