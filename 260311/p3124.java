package hw.p260311;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class p3124 {
	static int V, E;
	static List<Node>[] list;
	
	
	static class Node implements Comparable<Node>{
		int to;
		int weight;
		public Node(int to, int weight) {
			super();
			this.to = to;
			this.weight = weight;
		}
		@Override
		public int compareTo(Node o) {
			return Integer.compare(this.weight, o.weight);
		}
	}
	
	
	
	static int prim() {
		
		PriorityQueue<Node> pq = new PriorityQueue<>();
		boolean[] visited = new boolean[V+1];
		pq.offer(new Node(1, 0));
		int total = 0;
		int cnt = 0;
		
		while(!pq.isEmpty()) {
			
			Node a = pq.poll();
			
			if(visited[a.to])continue;
			visited[a.to] = true;
			total += a.weight;
			
			if(cnt == V)break;
			
			for(Node nxt : list[a.to]) {
				if(!visited[nxt.to]) pq.offer(new Node(nxt.to, nxt.weight));
			}
			
		}
		
		return total;
		
	}
	
	
	
	public static void main(String[] args) throws IOException{

		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		StringBuilder sb = new StringBuilder();
		int T = Integer.parseInt(br.readLine());
		
		for(int test_case = 1; test_case <= T; test_case++) {
			st = new StringTokenizer(br.readLine());
			V = Integer.parseInt(st.nextToken());	// 정점의 개수
			E = Integer.parseInt(st.nextToken());	// 간선의 개수
			
			
			list = new ArrayList[V+1];
			
			for(int i = 1; i <=V; i++) {
				list[i] = new ArrayList<>();
			}
			
			for(int i = 0; i < E; i++) {
				st = new StringTokenizer(br.readLine());
				int a = Integer.parseInt(st.nextToken());
				int b = Integer.parseInt(st.nextToken());
				int weight = Integer.parseInt(st.nextToken());
				
				list[a].add(new Node(b,weight));
				list[b].add(new Node(a, weight));
			}
			
			int result = prim();
			
			sb.append("#").append(test_case).append(" ").append(result).append("\n");
			
			
			
			
		}
		
		System.out.println(sb);
		
	}

}
