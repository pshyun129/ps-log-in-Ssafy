package hw.p260313;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class p4485 {
	static int N;
	static int[][] arr;
	static int[] dx = {-1, 1, 0, 0};
	static int[] dy = {0, 0, -1, 1};
	
	
	
	
	static class Point implements Comparable<Point>{
		int x;
		int y;
		int sum;
		public Point(int x, int y, int sum) {
			super();
			this.x = x;
			this.y = y;
			this.sum = sum;
		}
		@Override
		public int compareTo(Point o) {
			return Integer.compare(this.sum, o.sum);
		}
		
	}
	
	
	static int dijkstra() {
		
		PriorityQueue<Point> pq = new PriorityQueue<>();
		
		int[][] dist = new int[N][N];
		
		for(int i = 0; i < N; i++) {
			for(int j = 0; j < N; j++) {
				dist[i][j] = Integer.MAX_VALUE;
			}
		}
		
		
		pq.offer(new Point(0, 0, arr[0][0]));
		
		dist[0][0] = arr[0][0];
		
		while(!pq.isEmpty()) {
			
			Point p = pq.poll();
			
			// 더 안좋은 경우이면 넘김
			if(p.sum > dist[p.x][p.y]) continue;
			
			// 종료 위치에 도달하면 종료
			if(p.x == N-1 && p.y == N-1) return p.sum;
			
			
			for(int d = 0; d < 4; d++) {
				int nx = p.x + dx[d];
				int ny = p.y + dy[d];
				
				if(nx < 0 || nx >= N || ny < 0 || ny >= N)continue;
				
//				int ndist = dist[p.x][p.y] + arr[nx][ny];
				int ndist = p.sum + arr[nx][ny];

				
				if(dist[nx][ny] > ndist) {
					dist[nx][ny] = ndist;
					pq.offer(new Point(nx, ny, ndist));
				}
			}
		}
		return -1;
	}
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		StringBuilder sb = new StringBuilder();
		
		int tc = 0;
		while(true) {
			tc++;
			N = Integer.parseInt(br.readLine());
			
			if(N == 0)break;
			
			arr = new int[N][N];
			
			for(int i = 0; i < N; i++) {
				st = new StringTokenizer(br.readLine());
				for(int j = 0; j < N; j++) {
					arr[i][j] = Integer.parseInt(st.nextToken());
				}
			}
			
			
			sb.append("Problem ").append(tc).append(": ").append(dijkstra()).append("\n");
			
			
			
		}
		System.out.println(sb);
		
	}
}
