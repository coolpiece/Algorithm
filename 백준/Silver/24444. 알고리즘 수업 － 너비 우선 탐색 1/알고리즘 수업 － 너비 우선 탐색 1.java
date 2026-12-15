import java.io.*;
import java.util.*;

public class Main {

    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken()), m = Integer.parseInt(st.nextToken()), r = Integer.parseInt(st.nextToken());

        List<Integer>[] graph = buildGraph(n, m, br);
        int[] visited = bfs(n, r, graph);

        StringBuilder output = new StringBuilder();
        for (int i = 1; i <= n; i++)
            output.append(visited[i]).append('\n');
        System.out.println(output);
    }

    public static List<Integer>[] buildGraph(int n, int m, BufferedReader br) throws Exception {
        List<Integer>[] graph = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++)
            graph[i] = new ArrayList<>();

        for (int i = 0; i < m; i++) { // 간선 입력.
            StringTokenizer st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken()), v = Integer.parseInt(st.nextToken());
            graph[u].add(v);
            graph[v].add(u);
        }

        for (int i = 1; i <= n; i++) // 오름차순 정렬.
            Collections.sort(graph[i]);

        return graph;
    }

    public static int[] bfs(int n, int r, List<Integer>[] graph) {
        int[] visited = new int[n + 1];
        int cnt = 1;
        Queue<Integer> q = new ArrayDeque<>();
        q.offer(r);
        visited[r] = cnt++;

        while (!q.isEmpty()) { // 인접 정점 방문.
            int cur = q.poll();
            for (int i : graph[cur]) {
                if (visited[i] != 0) continue;
                q.offer(i);
                visited[i] = cnt++;
            }
        }
        return visited;
    }
}