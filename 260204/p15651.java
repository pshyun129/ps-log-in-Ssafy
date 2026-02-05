package hw.p260204;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class p15651 {
	static int N;
	static int M;
	static int[] number;
	static String s;
	static StringBuilder sb = new StringBuilder();
	
	
	
	static void dfs(int cnt) {
		if(cnt == M) {
			s = "";
			for(int i = 0; i < M; i++) {
				s = s + number[i]+" ";
			}
			sb.append(s).append("\n");
			return;
		}
		
		for(int i = 1; i <= N; i++) {
			number[cnt] = i;
			dfs(cnt+1);
		}
		
		
		
	}
	
	
	
	public static void main(String[] args) throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());
		
		number = new int[M];
		
		dfs(0);
		
		System.out.print(sb);
		
	}
}