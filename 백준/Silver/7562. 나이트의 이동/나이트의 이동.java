import java.io.*;
import java.util.*;

public class Main {
    public static int[] dr = {-2, -2, -1, -1, 1, 1, 2, 2}, dc = {1, -1, 2, -2, 2, -2, 1, -1};

    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        int T = Integer.parseInt(br.readLine());
        for (int t = 0; t < T; t++) {
            int l = Integer.parseInt(br.readLine());
            st = new StringTokenizer(br.readLine());
            int startR = Integer.parseInt(st.nextToken()), startC = Integer.parseInt(st.nextToken());
            st = new StringTokenizer(br.readLine());
            int endR = Integer.parseInt(st.nextToken()), endC = Integer.parseInt(st.nextToken());

            System.out.println(bfs(l, startR, startC, endR, endC));
        }
    }

    public static int bfs(int l, int startR, int startC, int endR, int endC) {
        if (startR == endR && startC == endC) return 0;

        Queue<int[]> q = new ArrayDeque<>();
        int[][] visited = new int[l + 1][l + 1];
        q.offer(new int[]{startR, startC});
        visited[startR][startC] = 0;

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            for (int i = 0; i < 8; i++) {
                int nr = cur[0] + dr[i], nc = cur[1] + dc[i];
                if (nr < 0 || nr >= l || nc < 0 || nc >= l) continue;
                if (visited[nr][nc] != 0) continue;
                q.offer(new int[]{nr, nc});
                visited[nr][nc] = visited[cur[0]][cur[1]] + 1;

                if (nr == endR && nc == endC) return visited[nr][nc];
            }
        }
        return -1;
    }
}