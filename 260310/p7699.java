package hw.p260310;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class p7699 {
	static int R, C;
	static char[][] arr;
	static boolean[] visited;
	static int[] dx = {-1, 1, 0, 0};
	static int[] dy = {0, 0, -1, 1};
	static int max;
	
	
	static void dfs(int x, int y, int cnt) {
		if(max == 26)return;
		max = Math.max(cnt, max);
		
//		boolean move = false;
		
		for(int d = 0; d < 4; d++) {
			int nx = x + dx[d];
			int ny = y + dy[d];
			
			if(nx < 0 || nx >= R || ny < 0 || ny >= C || visited[arr[nx][ny]-'A'])continue;
//			move = true;
			visited[arr[nx][ny] - 'A'] = true;
			dfs(nx, ny, cnt+1);
			visited[arr[nx][ny] - 'A'] = false;
			
			
		}
		
		
//		if(!move) {
//			max = Math.max(cnt, max);
//			return;
//		}
//		
		
		
	}
	
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		StringBuilder sb = new StringBuilder();
		
		int T = Integer.parseInt(br.readLine());
		for(int test_case = 1; test_case <= T; test_case++) {
			st = new StringTokenizer(br.readLine());
			R = Integer.parseInt(st.nextToken());
			C = Integer.parseInt(st.nextToken());
			
			arr = new char[R][C];
			
			for(int i = 0; i < R; i++) {
				String s = br.readLine();
				for(int j = 0; j < C; j++) {
					arr[i][j] = s.charAt(j);
				}
			}
			
			visited = new boolean[26];
			max = Integer.MIN_VALUE;
			visited[arr[0][0] - 'A']= true;
			
			dfs(0, 0, 1);
			
			sb.append("#").append(test_case).append(" ").append(max).append("\n");
			
		}
		System.out.print(sb);
		
	}
}
