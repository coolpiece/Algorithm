import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken()), m = Integer.parseInt(st.nextToken());
        List<Integer>[] graph = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) graph[i] = new ArrayList<>();

        for (int i = 0; i < m; i++) { // 연결 도로.
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken()), b = Integer.parseInt(st.nextToken());
            graph[a].add(b);
            graph[b].add(a);
        }

        int[] dis = bfs(n, graph); // 1번 -> i번 최단 거리 측정. dis[i]: 최단 거리가 i인 경로의 수.
        long rst = 1;
        for (int i : dis)
            rst = (rst * i) % 1000000007;
        System.out.println((rst + 1000000006) % 1000000007);
    }

    public static int[] bfs(int n, List<Integer>[] graph) {
        Queue<int[]> q = new ArrayDeque<>();
        boolean[] visited = new boolean[n + 1];
        int[] dis = new int[n + 1];
        Arrays.fill(dis, 1);
        dis[0]++;
        q.offer(new int[]{1, 0});
        visited[1] = true;

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            for (int i : graph[cur[0]]) {
                if (visited[i]) continue;
                int distance = cur[1] + 1;
                dis[distance]++;
                q.offer(new int[]{i, distance});
                visited[i] = true;
            }
        }
        return dis;
    }
}