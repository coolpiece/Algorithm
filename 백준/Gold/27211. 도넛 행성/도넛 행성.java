import java.io.*;
import java.util.*;

public class Main {
    static int n, m, planet[][], dr[] = {-1, 1, 0, 0}, dc[] = {0, 0, 1, -1};
    static boolean[][] visited;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        planet = new int[n][m];
        visited = new boolean[n][m];
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < m; j++)
                planet[i][j] = Integer.parseInt(st.nextToken());
        }

        int cnt = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (visited[i][j] || planet[i][j] == 1) continue;
                bfs(i, j);
                cnt++;
            }
        }
        System.out.println(cnt);
    }

    public static void bfs(int r, int c) {
        Queue<int[]> q = new ArrayDeque<>();
        q.offer(new int[]{r, c});
        visited[r][c] = true;

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            for (int i = 0; i < 4; i++) {
                int nr = cur[0] + dr[i], nc = cur[1] + dc[i];
                if (nr < 0) nr += n;
                if (nr >= n) nr -= n;
                if (nc < 0) nc += m;
                if (nc >= m) nc -= m;
                if (visited[nr][nc] || planet[nr][nc] == 1) continue;
                q.offer(new int[]{nr, nc});
                visited[nr][nc] = true;
            }
        }
    }
}