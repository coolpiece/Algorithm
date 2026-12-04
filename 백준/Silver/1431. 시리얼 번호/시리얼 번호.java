import java.io.*;
import java.util.*;

public class Main {
	public static void main(String args[]) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		int N = Integer.parseInt(br.readLine());
		List<String> list = new ArrayList<>();
		for(int i=0; i<N; i++)
			list.add(br.readLine());

		list.sort((a, b) -> {
			if(a.length() != b.length())
				return a.length() - b.length();
			else {
				int sum1 = 0, sum2 = 0;
				for(char c : a.toCharArray())
					if(Character.isDigit(c)) sum1 += c - '0';
				for(char c : b.toCharArray())
					if(Character.isDigit(c)) sum2 += c - '0';

				if(sum1 != sum2)
					return sum1 - sum2;
				return a.compareTo(b);
			}
		});

		for(String s : list)
			System.out.println(s);
	}
}