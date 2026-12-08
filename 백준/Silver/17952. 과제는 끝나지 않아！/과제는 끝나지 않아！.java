import java.io.*;
import java.util.*;

public class Main {
    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        StringTokenizer st;
        Stack<int[]> s = new Stack<>();
        int score = 0;

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            int homework = Integer.parseInt(st.nextToken());
            if (homework == 1) {
                int a = Integer.parseInt(st.nextToken()), t = Integer.parseInt(st.nextToken());
                s.push(new int[]{a, t});
            }
            if (!s.isEmpty() && --s.peek()[1] == 0)
                score += s.pop()[0];
        }
        System.out.println(score);
    }
}