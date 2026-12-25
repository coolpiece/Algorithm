import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int n = Integer.parseInt(br.readLine());
        int[] jump = new int[n], dp = new int[n];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++)
            jump[i] = Integer.parseInt(st.nextToken());

        dp[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            if (i + jump[i] + 1 >= n)
                dp[i] = 1;
            else if (jump[i] > 0) dp[i] = dp[i + jump[i] + 1] + 1;
            else dp[i] = dp[i + 1] + 1;
        }

        StringBuilder output = new StringBuilder();
        for (int i : dp)
            output.append(i).append(" ");
        System.out.println(output);
    }
}