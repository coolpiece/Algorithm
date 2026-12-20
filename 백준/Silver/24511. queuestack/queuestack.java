import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int n = Integer.parseInt(br.readLine());
        int[] ds = new int[n];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++)
            ds[i] = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        Deque<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            int input = Integer.parseInt(st.nextToken());
            if (ds[i] == 0) q.offer(input);
        }

        int m = Integer.parseInt(br.readLine());
        st = new StringTokenizer(br.readLine());
        StringBuilder output = new StringBuilder();
        for (int i = 0; i < m; i++) {
            int c = Integer.parseInt(st.nextToken());
            q.addFirst(c);
            output.append(q.pollLast()).append(' ');
        }
        System.out.println(output);
    }
}