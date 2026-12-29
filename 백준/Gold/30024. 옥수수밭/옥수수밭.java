import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        final int[] dr = {-1, 1, 0, 0}, dc = {0, 0, -1, 1};
        int n = Integer.parseInt(st.nextToken()), m = Integer.parseInt(st.nextToken());
        int[][] con = new int[n][m];
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < m; j++) {
                con[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        int k = Integer.parseInt(br.readLine());

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));
        for (int i = 0; i < n; i++) {
            if (con[i][0] != 0) {
                pq.offer(new int[]{con[i][0], i, 0});
                con[i][0] = 0;
            }
            if (con[i][m - 1] != 0) {
                pq.offer(new int[]{con[i][m - 1], i, m - 1});
                con[i][m - 1] = 0;
            }
        }
        for (int i = 1; i < m - 1; i++) {
            if (con[0][i] != 0) {
                pq.offer(new int[]{con[0][i], 0, i});
                con[0][i] = 0;
            }
            if (con[n - 1][i] != 0) {
                pq.offer(new int[]{con[n - 1][i], n - 1, i});
                con[n - 1][i] = 0;
            }
        }

        StringBuilder output = new StringBuilder();
        for (int cnt = 0; cnt < k; cnt++) {
            int[] cur = pq.poll();
            int r = cur[1], c = cur[2];
            output.append(r + 1).append(" ").append(c + 1).append("\n");
            for (int i = 0; i < 4; i++) {
                int nr = r + dr[i], nc = c + dc[i];
                if (nr < 0 || nr >= n || nc < 0 || nc >= m || con[nr][nc] == 0) continue;
                pq.offer(new int[]{con[nr][nc], nr, nc});
                con[nr][nc] = 0;
            }
        }
        System.out.println(output);
    }
}