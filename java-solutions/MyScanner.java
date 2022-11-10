// Working program using BufferedReader

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.NoSuchElementException;
import java.util.StringTokenizer;

public class MyScanner {
    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(
                    new InputStreamReader(System.in));


            StringTokenizer st = new StringTokenizer(br.readLine());

            for (; ; ) {
                int n = Integer.parseInt(st.nextToken());
                System.out.println(n);
            }

        } catch (
                IOException e) {
            System.err.println(e.getMessage());

        } catch (NoSuchElementException i) {
            System.err.println(i.getMessage());
        }
    }
}

