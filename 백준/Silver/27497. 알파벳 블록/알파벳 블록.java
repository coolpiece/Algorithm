import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int n = Integer.parseInt(br.readLine());
        Deque<String> dq = new ArrayDeque<>();
        Stack<Integer> s = new Stack<>();
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            int cmd = Integer.parseInt(st.nextToken());
            String c;
            switch (cmd) {
                case 1:
                    c = st.nextToken();
                    dq.addLast(c);
                    s.push(1);
                    break;
                case 2:
                    c = st.nextToken();
                    dq.addFirst(c);
                    s.push(2);
                    break;
                case 3:
                    if (s.empty()) break;
                    int del = s.pop();
                    if (del == 1) dq.pollLast();
                    else dq.pollFirst();
                    break;
            }
        }
        if (dq.isEmpty())
            System.out.println(0);
        else System.out.println(String.join("", dq));
    }
}