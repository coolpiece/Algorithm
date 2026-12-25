import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine()), cnt = 1;
        String s = br.readLine();
        int[] dp = new int[n];
        dp[0] = s.charAt(0) - '0';
        if (n > 1) dp[1] = Integer.parseInt(s.substring(0, 2));

        for (int i = 2; i < n; i++) {
            int num = s.charAt(i) - '0';
            if (dp[i - 1] * 10 + num <= 641) {
                dp[i] = dp[i - 1] * 10 + num;
                continue;
            }
            cnt++;
            if (num == 0) {
                if (s.charAt(i - 1) == '0')
                    dp[i] = (s.charAt(i - 2) - '0') * 100;
                else
                    dp[i] = (s.charAt(i - 1) - '0') * 10;
            } else dp[i] = num;
        }
        System.out.println(cnt);
    }
}