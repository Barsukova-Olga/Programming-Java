import static java.lang.Character.isWhitespace;

public class SumFloat {
    public static void main(String[] args) {
        float sum = 0f;
        for (String s: args) {
            int ptr = -1;
            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);
                if (!Character.isWhitespace(c)) {
                    if (ptr == -1) {
                        ptr = i;
                    }
                } else {
                    if (ptr != -1) {
                        sum += Float.parseFloat(s.substring(ptr, i));
                        ptr = -1;
                    }
                }
            }
            if (ptr != -1) {
                sum += Float.parseFloat(s.substring(ptr));
            }
        }
        System.out.println(sum);
/*        int acc = 0;
        for (String s: args) {
            String[] sp = s.split("\\s+");
            for (String ss: sp) {
                if (!ss.isEmpty()) {
                    int i = Integer.parseInt(ss);
                    acc += i;
                }
            }
        }
        System.out.println(acc);

 */
    }
}