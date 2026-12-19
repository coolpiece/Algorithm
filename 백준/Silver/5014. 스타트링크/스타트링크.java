import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int f = Integer.parseInt(st.nextToken()), s = Integer.parseInt(st.nextToken()), g = Integer.parseInt(st.nextToken()), u = Integer.parseInt(st.nextToken()), d = Integer.parseInt(st.nextToken());
        if (s == g) { // 출발층과 도착층이 같음.
            System.out.println(0);
            return;
        }

        Queue<int[]> q = new ArrayDeque<>();
        boolean[] visited = new boolean[f + 1];
        int[] button = {u, -d};
        q.offer(new int[]{s, 0});
        visited[s] = true;

        while (!q.isEmpty()) {
            int[] cur = q.poll();

            for (int i = 0; i < 2; i++) {
                int next = cur[0] + button[i], cnt = cur[1] + 1;
                if (next < 1 || next > f || visited[next]) continue;
                if (next == g) { // 도착.
                    System.out.println(cnt);
                    return;
                }

                q.offer(new int[]{next, cnt});
                visited[next] = true;
            }
        }
        System.out.println("use the stairs");
    }
}