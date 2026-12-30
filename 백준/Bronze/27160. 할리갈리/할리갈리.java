import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int n = Integer.parseInt(br.readLine());
        Map<String, Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            map.merge(st.nextToken(), Integer.parseInt(st.nextToken()), Integer::sum);
        }
        System.out.println(map.containsValue(5) ? "YES" : "NO");
    }
}