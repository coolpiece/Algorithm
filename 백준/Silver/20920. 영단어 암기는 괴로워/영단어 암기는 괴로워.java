import java.io.*;
import java.util.*;

public class Main {
    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken()), m = Integer.parseInt(st.nextToken());

        Map<String, Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            String word = br.readLine();
            if (word.length() < m) continue;
            map.put(word, map.getOrDefault(word, 0) + 1);
        }
        List<String> list = new ArrayList<>(map.keySet());
        list.sort((a, b) -> {
            if (map.get(a) != map.get(b)) // 자주 나오는 단어 먼저.
                return map.get(b) - map.get(a);
            if (a.length() != b.length()) // 길이 순.
                return b.length() - a.length();
            return a.compareTo(b); // 사전 순.
        });

        StringBuilder output = new StringBuilder();
        for (String str : list)
            output.append(str).append('\n');
        System.out.println(output);
    }
}