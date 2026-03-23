package hw.p260219;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class p1697 {
	static int N, K;
	
	static class Point{
		int x;
		int move;
		public Point(int x, int move) {
			super();
			this.x = x;
			this.move = move;
		}
		
		
	}
	
	static int bfs() {
		
		Queue<Point> q = new ArrayDeque<>();
		
		int[] dist = new int[100001];
		
		q.offer(new Point(N, 0));
		dist[N] = 1;
		
		while(!q.isEmpty()) {
			Point a = q.poll();
			
			if(a.x == K) return a.move;
			
			
			int b = 0;
			if(a.x > 0 && dist[a.x-1] == 0) {
				dist[a.x-1] = 1;
				q.offer(new Point(a.x-1, a.move+1));
			}
			
			if(a.x + 1 <= 100000&& dist[a.x+1] == 0) {
				dist[a.x+1] = 1;

				q.offer(new Point(a.x+1, a.move+1));
			}
			
			if(a.x*2 <= 100000&& dist[a.x*2] == 0) {
				dist[a.x*2] = 1;

				q.offer(new Point(a.x*2, a.move+1));
			}	
		}
		
		
		return -1;
		
	}
	
	
	public static void main(String[] args) throws IOException{
	
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		N = Integer.parseInt(st.nextToken());
		K = Integer.parseInt(st.nextToken());
		
		
		System.out.println(bfs());
		
		
	}

}
