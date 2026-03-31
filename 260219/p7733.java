package hw.p260219;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class p7733 {
	static int N;
	static int[][] arr;
	static int max;
	static int maxNum;
	static int[] dx = {-1, 1, 0, 0};
	static int[] dy = {0, 0, -1, 1};

	
	static void eatCheese(int a) {
		
		for(int i = 0; i < N; i++) {
			for(int j = 0; j < N; j++) {
				if(arr[i][j] == a) {
					arr[i][j] = -1;
				}
			}
		}
	}
	

	static void bfs(boolean[][] visited, int i, int j) {
		
		
		Queue<int[]> q = new ArrayDeque<>();
		
		q.offer(new int[] {i, j});
		visited[i][j] = true;
		
		while(!q.isEmpty()) {
			
			int[] a = q.poll();
			
			for(int d = 0; d < 4; d++) {
				int nx = a[0] + dx[d];
				int ny = a[1] + dy[d];
				
				
				if(nx < 0 || nx >= N || ny < 0 || ny >= N || arr[nx][ny] == -1 || visited[nx][ny]) continue;
				
				visited[nx][ny] = true;
				q.offer(new int[] {nx, ny});
			}
		}
	}
	
	
	static void getG() {
		
		boolean[][] visited = new boolean[N][N];
		int count = 0;
		
		for(int i = 0; i < N; i++) {
			for(int j = 0; j < N; j++) {
				if(arr[i][j] != -1 && !visited[i][j]) {
					bfs(visited, i, j);
					count++;
				}
				
			}
		}
		
		max = Math.max(count, max);
		
	}
	
	
	static void getAns() {

		
		
		for(int i = 0; i <= maxNum; i++) {
			// i 번 치즈를 -1로 바꾼다
			eatCheese(i);
			
			// 그룹의 개수를 세고 max 에 최신화
			getG();
			
			
			
			
		}
	}
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		StringBuilder sb = new StringBuilder();
		
		int T = Integer.parseInt(br.readLine());
		
		for(int test_case = 1; test_case <= T; test_case++) {
			N = Integer.parseInt(br.readLine());
			
			arr = new int[N][N];
			
			maxNum = 0;
			for(int i = 0; i < N; i++) {
				st = new StringTokenizer(br.readLine());
				for(int j = 0; j < N; j++) {
					arr[i][j] = Integer.parseInt(st.nextToken());
					maxNum = Math.max(maxNum, arr[i][j]);
				}
			}
			
			
			max = Integer.MIN_VALUE;
			
			getAns();
			
			
			sb.append("#").append(test_case).append(" ").append(max).append("\n");
		}
		System.out.print(sb);
		
		
	}
	
}
