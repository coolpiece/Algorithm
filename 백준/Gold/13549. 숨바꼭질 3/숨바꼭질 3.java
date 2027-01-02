import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken()), k = Integer.parseInt(st.nextToken());

        if (n == k || n * 2 == k) {
            System.out.println(0);
            return;
        }

        Deque<int[]> q = new ArrayDeque<>();
        int visited[] = new int[100001];
        Arrays.fill(visited, Integer.MAX_VALUE);
        int minTime = 0;
        q.offer(new int[]{n, 0});
        visited[n] = 0;

        while (!q.isEmpty()) {
            int[] cur = q.pollFirst();
            int pos = cur[0], time = cur[1];
            if (time > visited[pos]) continue; // 이미 최소 시간이 갱신된 위치.

            if (pos == k) { // 도달.
                minTime = time;
                break;
            }

            int tel = pos * 2;
            if (tel <= 100000 && visited[tel] > time) {
                q.offerFirst(new int[]{tel, time});
                visited[tel] = time;
            }

            int nexts[] = {pos - 1, pos + 1};
            for (int next : nexts) {
                if (next >= 0 && next <= 100000 && visited[next] > time + 1) {
                    q.offerLast(new int[]{next, time + 1});
                    visited[next] = time + 1;
                }
            }
        }
        System.out.println(minTime);
    }
}