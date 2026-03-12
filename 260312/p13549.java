package hw.p260312;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.StringTokenizer;

public class p13549 {
	static int N, K;
	
	
	
	static class Point implements Comparable<Point>{
		int x;
		int sum;
		public Point(int x, int sum) {
			super();
			this.x = x;
			this.sum = sum;
		}
		@Override
		public int compareTo(Point o) {
			// TODO Auto-generated method stub
			return Integer.compare(this.sum, o.sum);
		}
		
		
	}
	
	
	
	static int bfs() {

//		Queue<Point> q = new ArrayDeque<>();
		PriorityQueue<Point> pq = new PriorityQueue<>();
		pq.offer(new Point(N, 0));
		
		int[] visited = new int[100001];
		
		for(int i = 0; i < 100001; i++) {
			visited[i] = Integer.MAX_VALUE;
		}
		
		
		
		while(!pq.isEmpty()) {
			
			Point a = pq.poll();
			
			if(visited[a.x] < a.sum) continue;
			
			if(a.x == K) return a.sum;
		
			
			if(a.x + 1 >= 0 && a.x + 1 <= 100000) {
				if(visited[a.x + 1] > a.sum + 1) {
					visited[a.x + 1] = a.sum + 1 ;
					pq.offer(new Point(a.x + 1, a.sum + 1));
				}
	
			}
			
			if(a.x - 1 >= 0 && a.x - 1 <= 100000) {
				if(visited[a.x - 1] > a.sum + 1) {
					visited[a.x - 1] = a.sum + 1;
					pq.offer(new Point(a.x - 1, a.sum + 1));
				}
	
			}
			
			if(2*a.x > 0 && 2*a.x <= 100000) {
				if(visited[2*a.x] > a.sum) {
					visited[2*a.x] = a.sum;
					pq.offer(new Point(2*a.x, a.sum));
				}
	
			}
			
		}
		
		
		
		
//		while(!q.isEmpty()) {
//			Point a = q.poll();
//			
//			if(a.x == K) { 
//				turn = Math.min(turn,a.turn);
//				continue;
//			}
//			
//			if(a.x + 1 >= 0 && a.x + 1 <= 100000) {
//				if(!visited[a.x + 1]) {
//					visited[a.x + 1] = true;
//					q.offer(new Point(a.x + 1, a.turn + 1));
//				}
//
//			}
//			
//			if(a.x - 1 >= 0 && a.x - 1 <= 100000) {
//				if(!visited[a.x - 1]) {
//					visited[a.x - 1] = true;
//					q.offer(new Point(a.x - 1, a.turn + 1));
//				}
//
//			}
//			
//			if(2*a.x > 0 && 2*a.x <= 100000) {
//				if(!visited[2*a.x]) {
//					visited[2*a.x] = true;
//					q.offer(new Point(2*a.x, a.turn));
//				}
//
//			}
//			
//		}
		
		
		return -1;
	}
	
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		N = Integer.parseInt(st.nextToken());
		K = Integer.parseInt(st.nextToken());
		
		System.out.print(bfs());
		
		
		
	}
	
}
