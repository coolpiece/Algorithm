import java.io.*;
import java.util.*;

public class Main {
    public static long a, b;

    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        a = Long.parseLong(st.nextToken());
        b = Long.parseLong(st.nextToken());

        System.out.println(bfs());
    }

    static long bfs() {
        Set<Long> visited = new HashSet<>();
        Queue<long[]> q = new ArrayDeque<>();
        q.offer(new long[]{a, 1});
        visited.add(a);

        while (!q.isEmpty()) {
            long[] cur = q.poll();
            long x = cur[0] * 2, y = cur[0] * 10 + 1;
            if (x == b || y == b) return cur[1] + 1;
            if (!visited.contains(x) && x < b) {
                q.offer(new long[]{x, cur[1] + 1});
                visited.add(x);
            }
            if (!visited.contains(y) && y < b) {
                q.offer(new long[]{y, cur[1] + 1});
                visited.add(y);
            }
        }
        return -1;
    }
}