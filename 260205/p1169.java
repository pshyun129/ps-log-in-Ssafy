package hw.p260205;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class p1169 {
	static int N;
	static int type;
	static StringBuilder sb = new StringBuilder();
	static int[] result;
	static boolean[] visited;
	
	static void type1(int cnt) {
		
		if(cnt == N) {
			for(int i = 0; i < N; i++) {
				sb.append(result[i]).append(" ");
			}
			sb.append("\n");
			return;
		}
		
		for(int i = 1; i <= 6; i++) {
			
			result[cnt]  = i;
			type1(cnt+1);
			
		}
		
	}
	
	

	
	static void type2(int cnt, int start) {
		if(cnt == N) {
			for(int i = 0; i < N; i++) {
				sb.append(result[i]).append(" ");
			}
			sb.append("\n");
			return;
		}
		
		for(int i = start; i <= 6; i++) {
		
			result[cnt]  = i;
			
			type2(cnt+1, i);
			
		}
		
	}
	
	static void type3(int cnt) {
		if(cnt == N) {
			for(int i = 0; i < N; i++) {
				sb.append(result[i]).append(" ");
			}
			sb.append("\n");
			return;
		}
		
		for(int i = 1; i <= 6; i++) {
			if(visited[i]) continue;
			visited[i] = true;
			
			result[cnt]  = i;
			
			type3(cnt+1);
			visited[i] = false;
		}
		
		
		
	}
	
	
	
	
	public static void main(String[] args) throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		N = Integer.parseInt(st.nextToken());
		type = Integer.parseInt(st.nextToken());
		result = new int[N];
		
		
		switch(type) {
			case 1 :
				type1(0);
	
				break;
			case 3 :
				visited = new boolean[7];
				type3(0);
				break;
			case 2 :
				type2(0, 1);
				break;
		}
		
		System.out.print(sb);
				
				
				
	}
}
