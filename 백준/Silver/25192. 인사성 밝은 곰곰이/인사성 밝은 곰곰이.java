import java.io.*;
import java.util.*;

public class Main {
	public static void main(String args[]) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int N = Integer.parseInt(br.readLine()), cnt = 0;

		Set<String> set = new HashSet<>();
		for(int i=0; i<N; i++) {
			String chat = br.readLine();
			if(chat.equals("ENTER")) {
				set.clear();
				continue;
			}

			if(!set.contains(chat)) { // 채팅을 입력한 적이 없으면 곰곰티콘 사용.
				cnt++;
				set.add(chat);
			}
		}
		System.out.println(cnt);
	}
}