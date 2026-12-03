import java.io.*;
import java.util.*;

public class Main {
	public static void main(String args[]) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());

		int N = Integer.parseInt(st.nextToken()), kim = Integer.parseInt(st.nextToken()), lim = Integer.parseInt(st.nextToken()), round = 0;
		while(kim != lim) {
			kim = (kim + 1) / 2;
			lim = (lim + 1) / 2;
			round++;
		}
		System.out.println(round);
	}
}