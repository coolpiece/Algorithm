import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        long x = Integer.parseInt(st.nextToken()), y = Integer.parseInt(st.nextToken()), z = y * 100 / x;
        if (z >= 99) System.out.println(-1);
        else {
//            수식으로 계산.
//            long a = x * (z + 1) - 100 * y, b = 99 - z;
//            System.out.println((a + b - 1) / b);

//            이분 탐색.
            long left = 1, right = x, ans = -1;
            while (left <= right) {
                long mid = (left + right) / 2;
                long rate = (y + mid) * 100 / (x + mid);
                if (rate > z) { // 더 적은 횟수로 승률을 높일 수 있는지 확인.
                    ans = mid;
                    right = mid - 1;
                } else { // 승률이 올라가지 않음. 게임을 더 많이 해야함.
                    left = mid + 1;
                }
            }
            System.out.println(ans);
        }
    }
}