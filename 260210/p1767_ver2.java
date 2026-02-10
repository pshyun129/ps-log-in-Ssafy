package hw.p260210;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;



public class p1767_ver2{
	static int N;
	static boolean[][] visited;
	static int[] x;
	static int[] y;
	static boolean[] ac;
	static int max;
	static int min;
	static int[] dx = {-1, 1, 0, 0};
	static int[] dy = {0, 0, -1, 1};

	
	static void dfs(int cnt, int lineSum, int choose) {
		if(cnt == x.length) {
			
			if(choose > max) {
				max = choose;
				min = lineSum;
			}else if(choose == max) {
				if(lineSum < min) {
					min = lineSum;
				}
			}
			
			return;
		}
		

		
		
		
		if (ac[cnt]) {
			dfs(cnt+1, lineSum, choose);
		}else {
			dfs(cnt+1, lineSum, choose);
			

			offer : for(int d = 0; d < 4; d++) {	//상 하 좌 우
				// 중복 검사
				int k = 1;
				while (true) {
					int nx = x[cnt] + dx[d]*k;
					int ny = y[cnt] + dy[d]*k;
					
					if(nx < 0 || nx >= N || ny < 0 || ny >= N) {
						break;
					}
					
					if(visited[nx][ny] == true) {
						continue offer;
					}
					k++;
					
				}
				
				//반영
				int count = 0;
				k = 1;
				while (true) {
					int nx = x[cnt] + dx[d]*k;
					int ny = y[cnt] + dy[d]*k;
					
					if(nx < 0 || nx >= N || ny < 0 || ny >= N) {
						break;
					}
					
					visited[nx][ny] = true;
					k++;
					count++;
				}
				
				dfs(cnt+1, lineSum+count, choose+1);
				
				k = 1;
				while (true) {
					int nx = x[cnt] + dx[d]*k;
					int ny = y[cnt] + dy[d]*k;
					
					if(nx < 0 || nx >= N || ny < 0 || ny >= N) {
						break;
					}
					
					visited[nx][ny] = false;
					k++;
				}
			}
				
				
		}
	}
		
		
		
		
		
		
	
	
	
	
	public static void main(String[] args) throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		
		int T = Integer.parseInt(br.readLine());
		
		for(int tc = 1; tc <= T; tc++) {
			N = Integer.parseInt(br.readLine());
			
			visited = new boolean[N][N];
			x = new int[12];
			y = new int[12];
			ac = new boolean[12];
			
			
			int idx = 0;
			for(int i = 0; i < N; i++) {
				st = new StringTokenizer(br.readLine());
				for(int j = 0; j < N; j++) {
					int a = Integer.parseInt(st.nextToken());
					if(a == 1) {
						if(i == 0 || j == 0 || i == N-1|| j == N-1) {
							x[idx] = i;
							y[idx] = j;
							ac[idx] = true;
							visited[i][j] = true;
							idx++;
						}else {
							x[idx] = i;
							y[idx] = j;
							ac[idx] = false;
							visited[i][j] = true;
							idx++;
						}
					}
					
				}
			}
			x = Arrays.copyOf(x, idx);
			y = Arrays.copyOf(y, idx);
			ac = Arrays.copyOf(ac, idx);
			min = Integer.MAX_VALUE;
			max = 0;
			dfs(0, 0, 0);

			
			System.out.printf("#%d %d\n",tc, min);

			
		}
	}
}
