package hw.p260205;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class p1175 {
	static int N;
	static int M;
	static int[] result;
	static StringBuilder sb = new StringBuilder();
	
	
	static void dfs(int cnt) {
		
		if(cnt == N) {
			int sum = 0;
			for(int i = 0; i < N; i++) {
				sum += result[i];
			}
			if(sum == M) {
				for(int i = 0; i < N; i++) {
					sb.append(result[i]).append(" ");
				}
				sb.append("\n");
			}
			return;
		}
		
		
		for(int i = 1; i <= 6; i++) {
			result[cnt] = i;
			dfs(cnt+1);
			
			
		}
		
	}
	
	
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());
		
		result = new int[N];
		dfs(0);
		
		System.out.print(sb);
		
	}

}
