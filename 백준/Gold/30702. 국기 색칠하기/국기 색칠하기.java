import java.io.*;
import java.util.*;

public class Main {
    static int n, m;
    static String[] flagA, flagB;
    static boolean[][] visited;
    static int[] dr = {-1, 1, 0, 0}, dc = {0, 0, -1, 1};

    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        visited = new boolean[n][m];
        flagA = new String[n];
        flagB = new String[n];

        for (int i = 0; i < n; i++)
            flagA[i] = br.readLine();
        for (int i = 0; i < n; i++)
            flagB[i] = br.readLine();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (!visited[i][j]) {
                    if (!bfs(i, j)) { // 불가능한 경우.
                        System.out.println("NO");
                        return;
                    }
                }
            }
        }
        System.out.println("YES");
    }

    static boolean bfs(int r, int c) {
        char a = flagA[r].charAt(c), b = flagB[r].charAt(c);
        Queue<int[]> q = new ArrayDeque<>();
        q.offer(new int[]{r, c});
        visited[r][c] = true;

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            for (int i = 0; i < 4; i++) {
                int nr = cur[0] + dr[i], nc = cur[1] + dc[i];
                if (nr < 0 || nr >= n || nc < 0 || nc >= m) continue;
                if (visited[nr][nc] || flagA[nr].charAt(nc) != a) continue;
                if (flagB[nr].charAt(nc) != b) // A와 B의 형태가 다르면 불가능. 종료.
                    return false;

                q.offer(new int[]{nr, nc});
                visited[nr][nc] = true;

            }
        }
        return true;
    }
}