import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String str;
        int cnt = 0;
        for (int i = 0; i < 8; i++) {
            str = br.readLine();
            for (int j = 0; j < 8; j += 2) {
                if (str.charAt(j) == 'F') cnt++;
            }
            i++;
            str = br.readLine();
            for (int j = 1; j < 8; j += 2) {
                if (str.charAt(j) == 'F') cnt++;
            }
        }
        System.out.println(cnt);
    }
}