import java.io.*;
import java.util.*;

public class Main {
    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int[] dp = new int[100001];
        Arrays.fill(dp, Integer.MAX_VALUE);

        dp[0] = 0;
        dp[1] = dp[2] = dp[5] = dp[7] = 1;
        for (int i = 3; i <= n; i++) {
            for (int j = 0; j <= i / 2; j++)
                dp[i] = Math.min(dp[i], dp[j] + dp[i - j]);
        }
        System.out.println(dp[n]);
    }
}