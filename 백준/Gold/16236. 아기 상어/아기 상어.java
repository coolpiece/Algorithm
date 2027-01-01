import java.io.*;
import java.util.*;

public class Main {
    public static final int[] dr = {-1, 0, 0, 1}, dc = {0, -1, 1, 0};
    public static int n;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        n = Integer.parseInt(br.readLine());
        int r = 0, c = 0, size = 2, fish = 0, eat = 0, time = 0;
        int[][] place = new int[n][n];
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < n; j++) {
                place[i][j] = Integer.parseInt(st.nextToken());
                if (place[i][j] == 9) {
                    place[i][j] = 0;
                    r = i;
                    c = j;
                } else if (place[i][j] > 0) fish++;
            }
        }

        if (fish == 0) { // 잡아먹을 물고기가 없는 경우.
            System.out.println(0);
            return;
        }

        while (true) {
            int[] eatFish = bfs(place, r, c, size);
            if (eatFish == null) break;

            r = eatFish[0];
            c = eatFish[1];
            time += eatFish[2];

            if (--fish == 0) break;
            place[r][c] = 0;
            if (++eat == size) {
                eat = 0;
                size++;
            }
        }
        System.out.println(time);
    }

    public static int[] bfs(int[][] place, int startR, int startC, int size) {
        PriorityQueue<int[]> q = new PriorityQueue<>((a, b) -> {
            if (a[2] == b[2]) {
                if (a[0] == b[0])
                    return Integer.compare(a[1], b[1]);
                return Integer.compare(a[0], b[0]);
            }
            return Integer.compare(a[2], b[2]);
        });
        boolean[][] visited = new boolean[n][n];
        visited[startR][startC] = true;
        q.offer(new int[]{startR, startC, 0});

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int r = cur[0], c = cur[1], dist = cur[2];
            if (place[r][c] > 0 && place[r][c] < size) { // 잡아 먹기.
                return new int[]{r, c, dist};
            }

            for (int i = 0; i < 4; i++) {
                int nr = r + dr[i], nc = c + dc[i];
                if (nr < 0 || nr >= n || nc < 0 || nc >= n || place[nr][nc] > size || visited[nr][nc]) continue;
                visited[nr][nc] = true;
                q.offer(new int[]{nr, nc, dist + 1});
            }
        }
        return null;
    }
}