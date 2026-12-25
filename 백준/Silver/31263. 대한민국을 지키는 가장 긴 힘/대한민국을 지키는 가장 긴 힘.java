import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine()), cnt = 1;
        String s = br.readLine();
        int cur = s.charAt(0) - '0';
        if (n > 1) cur = Integer.parseInt(s.substring(0, 2));

        for (int i = 2; i < n; i++) {
            int num = s.charAt(i) - '0';
            if (cur * 10 + num <= 641) {
                cur = cur * 10 + num;
                continue;
            }
            cnt++;
            if (num == 0)
                cur = s.charAt(i - 1) == '0' ? (s.charAt(i - 2) - '0') * 100 : (s.charAt(i - 1) - '0') * 10;
            else
                cur = num;
        }
        System.out.println(cnt);
    }
}