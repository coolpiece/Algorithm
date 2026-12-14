import java.io.*;
import java.util.*;

public class Main {
    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken()), k = Integer.parseInt(st.nextToken());
        String input = br.readLine();
        char[] game = input.toCharArray();
        boolean[] dp = new boolean[n];
        if (game[0] == '_') dp[0] = true;

        for (int i = 1; i < n; i++) {
            if (game[i] == '_') {
                if (i - k >= 0 && dp[i - k] && game[i - k] == '_') { // 점프해서 도달할 수 있는 경우.
                    dp[i] = true;
                } else if (dp[i - 1]) // 걸어서 도달할 수 있는 경우.
                    dp[i] = true;
            }
        }
        if (dp[n - 1]) System.out.println("YES");
        else System.out.println("NO");
    }
}