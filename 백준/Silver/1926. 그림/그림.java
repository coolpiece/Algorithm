import java.io.*;
import java.util.*;

public class Main {
    public static int[][] painting;
    public static boolean[][] visited;
    public static final int[] dr = {-1, 1, 0, 0}, dc = {0, 0, 1, -1};

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken()), m = Integer.parseInt(st.nextToken()), cnt = 0, rst = 0;
        painting = new int[n][m];
        visited = new boolean[n][m];
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < m; j++)
                painting[i][j] = Integer.parseInt(st.nextToken());
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (painting[i][j] == 0 || visited[i][j]) continue;
                cnt++;
                rst = Math.max(rst, bfs(n, m, i, j));

            }
        }
        System.out.println(cnt);
        System.out.println(rst);
    }

    public static int bfs(int n, int m, int r, int c) {
        Queue<int[]> q = new ArrayDeque<>();
        q.offer(new int[]{r, c});
        visited[r][c] = true;
        int size = 1;

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            for (int i = 0; i < 4; i++) {
                int nr = cur[0] + dr[i], nc = cur[1] + dc[i];

                if (nr < 0 || nr >= n || nc < 0 || nc >= m) continue;
                if (painting[nr][nc] == 0 || visited[nr][nc]) continue;

                q.offer(new int[]{nr, nc});
                visited[nr][nc] = true;
                size++;
            }
        }
        return size;
    }
}