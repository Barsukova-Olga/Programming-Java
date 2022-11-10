/*public class SumLong {
    public static void main(String[] args) {
        long sum = 0;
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
                        sum += Long.parseLong(s.substring(ptr, i));
                        ptr = -1;
                    }
                }
            }
            if (ptr != -1) {
                sum += Long.parseLong(s.substring(ptr));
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


    }
    public int[] split(String s) {
        int ptr = -1;
        int cnt = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (!Character.isWhitespace(c)) {
                if (ptr == -1) {
                    ptr = i;
                }
            } else {
                if (ptr != -1) {
                    cnt++;
                    ptr = -1;
                }
            }
        }
        if (ptr != -1) {
            cnt++;
        }
        int res[] = new int[cnt];
    }
} */