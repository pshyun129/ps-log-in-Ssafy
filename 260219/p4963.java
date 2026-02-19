package hw.p260219;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class p4963 {
	static int W, H;
	static int[][] arr;
	static boolean[][] visited;
	static int[] dx = {-1, 1, 0, 0, -1, -1, 1, 1};
	static int[] dy = {0, 0, -1, 1, -1, 1, -1, 1};
	

	
	
	
	static void bfs(int x, int y) {

		
		Queue<Integer> q = new ArrayDeque<>();
		
		q.offer(x);
		q.offer(y);
		
		visited[x][y] = true;
		
		while(!q.isEmpty()) {
			
			int a = q.poll();
			int b = q.poll();
			
			
			// 8방위 탐색 해보고 걸어갈 수 있는 땅이 있으면 offer
			for(int d = 0; d < 8; d++) {
				int nx = a + dx[d];
				int ny = b + dy[d];
				if(nx < 0 || nx >= H || ny < 0 || ny >= W || visited[nx][ny] == true) continue;
				visited[nx][ny] = true;
				q.offer(nx);
				q.offer(ny);
				
			}
			
		}
		
	}
	
	
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		
		while(true) {
			st = new StringTokenizer(br.readLine());
			W = Integer.parseInt(st.nextToken());	// 너비(열)
			H = Integer.parseInt(st.nextToken());	// 높이(행)
			
			if(W == 0 && H == 0) {
				return;
			}
			
			arr = new int[H][W];
			visited = new boolean[H][W];
			
			for(int i = 0; i < H; i++) {
				st= new StringTokenizer(br.readLine());
				for(int j = 0; j < W; j++) {
					arr[i][j] = Integer.parseInt(st.nextToken());
					if(arr[i][j] == 0) {
						visited[i][j] = true;
					}
				}
			}
			
			
			// visited false 면 bfs
			int cnt = 0;
			for(int i = 0; i < H; i++) {
				for(int j = 0; j < W; j++) {
					if(visited[i][j]) continue;
					bfs(i, j);
					cnt++;
				}
			}
			
			System.out.println(cnt);
			
			
			
		}
		
		
		
	}
}
