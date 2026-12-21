import java.io.*;
import java.util.*;

public class Main {
    static final int[] dr = {-1, 1, 0, 0}, dc = {0, 0, 1, -1};
    static int n, m;
    static int[][] planet;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        planet = new int[n][m];
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < m; j++)
                planet[i][j] = Integer.parseInt(st.nextToken());
        }

        int cnt = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (planet[i][j] == 1) continue;
                bfs(i, j);
                cnt++;
            }
        }
        System.out.println(cnt);
    }

    public static void bfs(int r, int c) {
        Queue<int[]> q = new ArrayDeque<>();
        q.offer(new int[]{r, c});
        planet[r][c] = 1;

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            for (int i = 0; i < 4; i++) {
                int nr = (cur[0] + dr[i] + n) % n, nc = (cur[1] + dc[i] + m) % m;

                if (planet[nr][nc] == 0) {
                    q.offer(new int[]{nr, nc});
                    planet[nr][nc] = 1;
                }
            }
        }
    }
}