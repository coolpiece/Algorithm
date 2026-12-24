import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int n = Integer.parseInt(br.readLine());
        st = new StringTokenizer(br.readLine());
        int[] a = new int[n], b = new int[n];
        for (int i = 0; i < n; i++)
            a[i] = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++)
            b[i] = Integer.parseInt(st.nextToken());

        int sum = 0; // 아무것도 하지 않았을 때의 총합.
        for (int i = 0; i < n; i++)
            if (b[i] == 1) sum += a[i];

        int[] diff = new int[n]; // 뒤집었을 때의 변화량.
        for (int i = 0; i < n; i++) {
            if (b[i] == 0) diff[i] = a[i]; // 켜면 총합 증가.
            else diff[i] = -a[i]; // 끄면 총합 감소.
        }

        int curSum = diff[0], maxSum = diff[0]; // cur: 현재까지 뒤집었을 때의 최대 이득 변화량.
        for (int i = 1; i < n; i++) {
            curSum = Math.max(diff[i], curSum + diff[i]); // (뒤집기 시작, 앞에 이어서 뒤집기).
            maxSum = Math.max(maxSum, curSum);
        }
        System.out.println(sum + maxSum);
    }
}