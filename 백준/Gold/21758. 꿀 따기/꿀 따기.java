import java.io.*;
import java.util.*;

public class Main {
    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine()), max = Integer.MIN_VALUE;
        StringTokenizer st = new StringTokenizer(br.readLine());
        int[] honey = new int[n], rightSum = new int[n], leftSum = new int[n];
        for (int i = 0; i < n; i++) {
            honey[i] = Integer.parseInt(st.nextToken());
            if (i == 0) rightSum[i] = honey[i];
            else
                rightSum[i] = rightSum[i - 1] + honey[i];
        }
        for (int i = n - 1; i >= 0; i--) {
            if (i == n - 1) leftSum[i] = honey[i];
            else
                leftSum[i] = honey[i] + leftSum[i + 1];
        }

        // 벌통이 두 벌의 사이에 있는 경우.
        for (int i = 1; i < n - 1; i++)
            max = Math.max(max, rightSum[i] + leftSum[i] - honey[0] - honey[n - 1]);

        // 오른쪽 끝에 벌통이 있는 경우.
        for (int i = 1; i < n - 1; i++)
            max = Math.max(max, rightSum[n - 1] * 2 - rightSum[i] - honey[0] - honey[i]);

        // 왼쪽 끝에 벌통이 있는 경우.
        for (int i = n - 2; i > 0; i--)
            max = Math.max(max, leftSum[0] * 2 - leftSum[i] - honey[n - 1] - honey[i]);

        System.out.println(max);
    }
}