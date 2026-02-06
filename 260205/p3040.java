package hw.p260205;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class p3040 {
	static int[] arr;
	static boolean[] visited;
	static StringBuilder sb = new StringBuilder();
	static int[] result;
	
	static void dfs(int cnt, int start) {
		if(cnt== 7) {
			int sum = 0;
			for(int i = 0; i < 7; i++) {
				sum += result[i];
			}
			if(sum == 100) {
				for(int i = 0; i < 7; i++) {
					sb.append(result[i]).append("\n");
				}
			}
			return;
		}
		
		
		for(int i = start; i < 9; i ++) {

			
			result[cnt] = arr[i];
			dfs(cnt+1, i+1);
			
			
			
			
		}
		
		
	}
	
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		arr = new int[9];
		visited = new boolean[9];
		result = new int[7];
		
		for(int i = 0; i < 9; i++) {
			arr[i] = Integer.parseInt(br.readLine());
		}
		
		dfs(0, 0);
		
		System.out.print(sb);
		
		
	}
}
