import java.io.*;
import java.util.*;

public class Main {
    static int n;
    static int[] stone, dx = {-1, 1};
    static boolean[] visited;

    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        n = Integer.parseInt(br.readLine());
        st = new StringTokenizer(br.readLine());
        stone = new int[n];
        visited = new boolean[n];
        for (int i = 0; i < n; i++)
            stone[i] = Integer.parseInt(st.nextToken());
        int s = Integer.parseInt(br.readLine());
        System.out.println(bfs(s - 1));
    }

    static int bfs(int start) {
        Queue<Integer> q = new ArrayDeque<>();
        q.offer(start);
        visited[start] = true;
        int cnt = 1;

        while (!q.isEmpty()) {
            int cur = q.poll();
            for (int i = 0; i < 2; i++) {
                int next = cur + dx[i] * stone[cur];
                if (next < 0 || next >= n) continue;
                if (visited[next]) continue;
                q.offer(next);
                visited[next] = true;
                cnt++;
            }
        }
        return cnt;
    }
}