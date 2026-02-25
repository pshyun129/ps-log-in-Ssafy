package hw.p260219;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class p14889 {

	static int N;
	static int[][] arr;
	static boolean[] visited;
	static int min;
	
	
	static int find() {
		int answer = 0;
		int[] start = new int[N/2];
		int[] link = new int[N/2];
		
		int idx1 = 0;
		int idx2 = 0;
		
		for(int i = 1; i <=N; i++) {
			if(visited[i] == true) {
				start[idx1++] = i;
			}else link[idx2++]=i;
		}
		
		int sum1 = 0;
		int sum2 = 0;
		
		for(int i = 0; i < N/2 - 1; i++) {
			for(int j = i+1; j < N/2; j++) {
				sum1 += arr[start[i]][start[j]] + arr[start[j]][start[i]];
				sum2 += arr[link[i]][link[j]] + arr[link[j]][link[i]];
			}
		}
		

		answer = Math.abs(sum1 - sum2);
		
		
		
		return answer;
	}
	
	
	
	
	static void dfs(int cnt, int pick) {
		if(pick == N/2) {
			int res = find();
			min = Math.min(min, res);
			return;
		}
		
		if(cnt > N) return;
		
		
		// 선택하는 경우?
		visited[cnt] = true;
		dfs(cnt+1, pick +1);
		
		
		//선택 안하는 경우?
		visited[cnt] = false;
		dfs(cnt+1, pick);
		
		
		
	}
	
	
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		N = Integer.parseInt(br.readLine());
		arr = new int[N+1][N+1];
		visited = new boolean[N+1];
		
		for(int i = 1; i <= N; i++) {
			st = new StringTokenizer(br.readLine());
			for(int j = 1; j <= N; j++) {
				arr[i][j] = Integer.parseInt(st.nextToken());
			}
		}
		min = Integer.MAX_VALUE;
		dfs(1, 0);
		System.out.print(min);
		
	}
}
