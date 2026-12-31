import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken()), k = Integer.parseInt(st.nextToken());

        if (n == k) {
            System.out.println(0);
            System.out.println(1);
            return;
        }

        Queue<int[]> q = new ArrayDeque<>();
        boolean visited[] = new boolean[100001];
        int cnt = 0, minTime = 0;
        q.offer(new int[]{n, 0});

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int pos = cur[0], time = cur[1];

            if (minTime > 0 && time > minTime) break;
            visited[pos] = true;

            if (pos == k) {
                if (minTime == 0) minTime = time;
                if (time == minTime) cnt++;
            }

            int nexts[] = {pos - 1, pos + 1, pos * 2};
            for (int next : nexts) {
                if (next >= 0 && next <= 100000 && !visited[next])
                    q.offer(new int[]{next, time + 1});
            }
        }
        System.out.println(minTime);
        System.out.println(cnt);
    }
}