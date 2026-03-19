package hw.p260312;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class p1600 {
	static int K, W, H;
	static int[][] arr;
	static int[] dx = {-1, 1, 0, 0};
	static int[] dy = {0, 0, -1, 1};
	static int[] dx2 = {-2, -2, 2, 2, -1, 1, -1, 1};
	static int[] dy2 = {-1, 1, -1, 1, -2, -2, 2, 2};
	
	
	static class Point implements Comparable<Point>{
		int x; 
		int y;
		int sum;
		int canJump;
		int before;
		public Point(int x, int y, int sum, int canJump, int before) {
			super();
			this.x = x;
			this.y = y;
			this.sum = sum;
			this.canJump = canJump;
			this.before = before;
		}
		
		
		@Override
		public int compareTo(Point o) {
			return Integer.compare(this.sum, o.sum);
		}
		
		
		
	}
	
	
	
	static int getMin() {
		
		PriorityQueue<Point> pq = new PriorityQueue<>();
		int[][][] dist = new int[H][W][K+1];
		
		for(int i = 0; i < H; i++) {
			for(int j = 0; j < W; j++) {
				for(int k = 0; k < K+1; k++) {
					dist[i][j][k] = Integer.MAX_VALUE;
				}
				
			}
		}
		
		
		pq.offer(new Point(0, 0, 0, K, 0));
		dist[0][0][K] = 0;
	
		
		while(!pq.isEmpty()) {
			
			Point p = pq.poll();
			
			
			
			if(dist[p.x][p.y][p.canJump] < p.sum) continue;
			
			if(p.x ==H-1 && p.y == W -1) return p.sum;
			
			if(p.canJump > 0) {
				for(int d = 0; d < 8; d++) {
					int nx2 = p.x + dx2[d];
					int ny2 = p.y + dy2[d];
					// 배열 밖이거나 방문했던 곳이면 continue
					if(nx2 < 0 || nx2 >= H || ny2 < 0 || ny2 >= W ) continue;
					
					// 도착 위치가 장애물이면 continue
					if(arr[nx2][ny2] == 1) continue;
//					int ndist = dist[p.x][p.y][p.before] + 1;
					int ndist = p.sum + 1;
					
					if(dist[nx2][ny2][p.canJump -1] > ndist) {
						dist[nx2][ny2][p.canJump -1] = ndist;
						pq.offer(new Point(nx2, ny2, ndist, p.canJump - 1, 1));
					}
				}
			}
			
			for(int d = 0; d < 4; d++) {
				int nx = p.x + dx[d];
				int ny = p.y + dy[d];
				
				if(nx < 0 || nx >= H || ny < 0 || ny >= W ) continue;
				
				// 도착 위치가 장애물이면 continue
				if(arr[nx][ny] == 1) continue;
//				int ndist = dist[p.x][p.y][p.before] + 1;
				int ndist = p.sum + 1;
				
				if(dist[nx][ny][p.canJump] > ndist) {
					dist[nx][ny][p.canJump] = ndist;
					pq.offer(new Point(nx, ny, ndist, p.canJump, 0));
				}
				
			}
			
			
			
		}
		
		
		
		
		return -1;
	}
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		
		K = Integer.parseInt(br.readLine());
		
		st = new StringTokenizer(br.readLine());
		
		W = Integer.parseInt(st.nextToken());	// 열
		H = Integer.parseInt(st.nextToken());	// 행
		
		arr = new int[H][W];
		
		for(int i = 0; i < H; i++) {
			st = new StringTokenizer(br.readLine());
			for(int j = 0; j < W; j++) {
				arr[i][j] = Integer.parseInt(st.nextToken());
			}
		}
		
		System.out.println(getMin());
		
		
		
		
		
	}
}
