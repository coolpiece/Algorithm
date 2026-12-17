import java.io.*;
import java.util.*;

public class Main {
    public static List<Integer>[] graph;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken()), m = Integer.parseInt(st.nextToken()), k = Integer.parseInt(st.nextToken()), x = Integer.parseInt(st.nextToken());
        graph = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken()), b = Integer.parseInt(st.nextToken());
            graph[a].add(b);
        }

        List<Integer> rst = bfs(n, k, x);
        Collections.sort(rst);

        StringBuilder output = new StringBuilder();
        for (int i : rst)
            output.append(i).append('\n');
        if (rst.isEmpty()) System.out.println(-1);
        else System.out.println(output);
    }

    public static List<Integer> bfs(int n, int k, int start) {
        Queue<Integer> q = new ArrayDeque<>();
        int[] visited = new int[n + 1];
        List<Integer> output = new ArrayList<>();

        q.offer(start);
        visited[start] = 0;

        while (!q.isEmpty()) {
            int cur = q.poll();
            for (int i : graph[cur]) {
                if (i == start || visited[i] != 0) continue;
                q.offer(i);
                visited[i] = visited[cur] + 1;
                if (visited[i] == k) output.add(i);
            }
        }
        return output;
    }
}