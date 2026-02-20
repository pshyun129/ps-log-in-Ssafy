package hw.p260220;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.StringTokenizer;

public class p1267 {

	static int V, E;
	static List<Integer>[] list;
	static int[] inDegree;
	static List<Integer> result;
	
	
	static void bfs() {
		Queue<Integer> q = new ArrayDeque<>();
		
		// 진입 차수 0인것들 offer
		for(int i = 1; i <= V; i++) {
			if(inDegree[i] == 0) {
				q.offer(i);
			}
		}
		
		
		// 위상정렬
		while(!q.isEmpty()) {
			
			int a = q.poll();
			
			result.add(a);
			
			for(int i : list[a] ) {
				inDegree[i]--;
				if(inDegree[i] == 0) {
					q.offer(i);
				}

			}
		}
		
	}
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		
		for(int test_case = 1; test_case <= 10; test_case++) {
			st = new StringTokenizer(br.readLine());
			V = Integer.parseInt(st.nextToken());	// 정점의 개수
			E = Integer.parseInt(st.nextToken());	// 간선의 개수
			
			
			list = new ArrayList[V+1];
			inDegree = new int[V+1];
			inDegree[0] = -1;
			
			result = new ArrayList<>();
			
			for(int i = 1; i <= V; i++) {
				list[i] = new ArrayList<>();
			}
			
			
			st = new StringTokenizer(br.readLine());
			for(int i = 0; i < E; i++) {
				int a = Integer.parseInt(st.nextToken());
				int b = Integer.parseInt(st.nextToken());
				
				list[a].add(b);
				
				inDegree[b]++;
				
			}
			

			
			
			bfs();
			
			StringBuilder sb = new StringBuilder();
			sb.append("#").append(test_case).append(" ");
			for(int i =0; i < result.size(); i++) {
				sb.append(result.get(i)). append(" ");
			}
			sb.append("\n");
			
			System.out.print(sb);
			
		}
		
		
	}
}
