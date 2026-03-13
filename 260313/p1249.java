package hw.p260313;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.PriorityQueue;

import day0312.dijkstra_adjList;

public class p1249 {
	static int N;
	static int[][] arr;
	static int[] dx = {-1, 1, 0, 0};
	static int[] dy = {0, 0, -1, 1};
	
	
	static class Point implements Comparable<Point> {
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
		
		int[][] dist = new int[N][N];
		
		for(int i = 0; i < N; i++) {
			for(int j = 0; j < N; j++) {
				dist[i][j] = Integer.MAX_VALUE;
			}
		}
		
		PriorityQueue<Point> pq = new PriorityQueue<>();
		
		pq.offer(new Point(0, 0, 0));
		
		dist[0][0] = 0;
		
		while(!pq.isEmpty()) {
			
			Point p = pq.poll();
			
			if(p.sum > dist[p.x][p.y]) continue;
			
			if(p.x == N-1 && p.y == N - 1) return p.sum;
			
			for(int d = 0; d < 4; d++) {
				int nx = p.x + dx[d];
				int ny = p.y + dy[d];
				
				if(nx < 0 || nx >= N || ny < 0 || ny >= N) continue;
				
				int ndist = dist[p.x][p.y] + arr[nx][ny];
				
				if(dist[nx][ny] > ndist) {
					dist[nx][ny] = ndist;
					pq.offer(new Point(nx, ny, ndist));
				}
				
				
			}
			
			
			
		}
		return -1;
	}
	
	
	// visited 사용 버전
	static int dijkstra2() {
		
		boolean[][] visited = new boolean[N][N];
		
		int[][] dist = new int[N][N];
		
		for(int i = 0; i < N; i++) {
			for(int j = 0; j < N; j++) {
				dist[i][j] = Integer.MAX_VALUE;
			}
		}
		
		PriorityQueue<Point> pq = new PriorityQueue<>();
		
		pq.offer(new Point(0, 0, 0));
		
		dist[0][0] = 0;
//		visited[0][0] = true;
		
		while(!pq.isEmpty()) {
			
			Point p = pq.poll();
			
			if(visited[p.x][p.y]) continue;
			
			if(p.x == N-1 && p.y == N - 1) return p.sum;
			
			visited[p.x][p.y] = true;
			
			
			for(int d = 0; d < 4; d++) {
				int nx = p.x + dx[d];
				int ny = p.y + dy[d];
				
				if(nx < 0 || nx >= N || ny < 0 || ny >= N) continue;
				if(visited[nx][ny]) continue;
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
		StringBuilder sb = new StringBuilder();
		int T = Integer.parseInt(br.readLine());
		
		for(int test_case = 1; test_case <= T; test_case++) {
			N = Integer.parseInt(br.readLine());
			
			arr = new int[N][N];
			
			for(int i = 0; i < N; i++) {
				String s = br.readLine();
				for(int j = 0; j < N; j++) {
					arr[i][j] = Integer.parseInt(s.charAt(j) + "");
				}
				
			}
			
			
			
			
			
			
			sb.append("#").append(test_case).append(" ").append(dijkstra2()).append("\n");
			
		}
		
		System.out.println(sb);
		
	}
}
