package hw.p260220;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class p1987 {
	static int R, C;
	static int[][] arr;
	static int max;
	static boolean [] check;

	static int[] dx = {-1, 1, 0, 0};
	static int[] dy = {0, 0, -1, 1};
	
	
	
	static void dfs(int x, int y, boolean move, int cnt) {	//cnt는 1부터 시작해야함 자기 자신도 포함이라
		// 종료 조건
		if(!move) {
			
			max = Math.max(cnt, max);
			
			return;
		}
		
		
		
		boolean ck = false;
		// 4방위 탐색 후 갈 수 있는 방향이 있다면 재귀 호출
		for(int d = 0; d < 4; d++) {
			int nx = x + dx[d];
			int ny = y + dy[d];
			
			if(nx < 0 || nx >= R || ny < 0 || ny >= C || check[arr[nx][ny]]) continue;
			check[arr[nx][ny]] = true;
			
			dfs(nx, ny, true, cnt+1);
			ck = true;
			check[arr[nx][ny]] = false;	
		}
		// 갈수 있는 방향이 없다면 마지막 종료용 제귀 호출
		if(!ck) dfs(x, y, false, cnt);
		
		
		
	}
	
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		R = Integer.parseInt(st.nextToken());
		C = Integer.parseInt(st.nextToken());
		
		check = new boolean[26];
		
		arr = new int[R][C];
		
		for(int i = 0; i < R; i++) {
			String s = br.readLine();
			for(int j = 0; j < C; j++) {
				arr[i][j] = s.charAt(j) - 'A';
			}
		}
		
		check[arr[0][0]] = true;
		max = Integer.MIN_VALUE;
		
		dfs(0, 0, true, 1);
		
		
		System.out.println(max);
		
		
		
		
		
	}

}
