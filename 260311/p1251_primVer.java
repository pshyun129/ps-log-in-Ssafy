package hw.p260311;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class p1251_primVer {
	static int N;
	static int[] arrx,arry;
	static List<Island>[] list;
	static double E;
	
	
	static class Island implements Comparable<Island>{
		int to;
		long dist;
		public Island(int to, long dist) {
			super();
			this.to = to;
			this.dist = dist;
		}
		@Override
		public int compareTo(Island o) {
			return Long.compare(this.dist, o.dist);
		}
		
		
		
	}
	
	
	static void makeList() {
		
		list = new ArrayList[N+1];
		
		for(int i = 1; i <= N; i++) {
			list[i] = new ArrayList<>();
		}
		
		
		
		for(int i = 1; i <= N-1; i++) {
			for(int j = i+1; j <= N; j++) {
				long a = (arrx[i] - arrx[j]);
				long b = arry[i] - arry[j];
				
				list[i].add(new Island(j, (a*a)+(b*b)));
				list[j].add(new Island(i, (a*a)+(b*b)));
			}
		}
	}
	
	
	
	static long prim() {
		
		PriorityQueue<Island> pq = new PriorityQueue<>();
		boolean[] visited = new boolean[N+1];
		
		double total = 0.0;
		int cnt = 0;
		
		pq.offer(new Island(1, 0));
		while(!pq.isEmpty()) {
			
			Island i = pq.poll();
			
			if (visited[i.to]) continue;
			visited[i.to] = true;
			total += E*(double)(i.dist);
			cnt++;
			
			if(cnt == N)break;
			
			for(Island a : list[i.to]) {
				if(!visited[a.to]) pq.offer(new Island(a.to, a.dist));
				
				
				
			}
			
		}
		
		
		return Math.round(total);
	}
	
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		StringBuilder sb = new StringBuilder();
		int T = Integer.parseInt(br.readLine());
		
		for(int test_case = 1; test_case <= T; test_case++) {
			N = Integer.parseInt(br.readLine());
			
			
			arrx= new int[N+1];
			arry = new int[N+1];
			
			st = new StringTokenizer(br.readLine());
			for(int i = 1; i <= N; i++) {
				arrx[i] = Integer.parseInt(st.nextToken());
			}
			
			st = new StringTokenizer(br.readLine());
			for(int i = 1; i <= N; i++) {
				arry[i] = Integer.parseInt(st.nextToken());
			}
			
			E = Double.parseDouble(br.readLine());
			
			makeList();
			
			long result = prim();
			
			sb.append("#").append(test_case).append(" ").append(result).append("\n");
			
		}
		
		System.out.print(sb);
		
		
	}
}
