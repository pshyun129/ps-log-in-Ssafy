package hw.p260220;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.StringTokenizer;

public class p2252 {
	static int N, M;
	static int[] inDegree;
	static List<Integer>[] list;
	static List<Integer> result;
	
	
	static void bfs() {
		
		Queue<Integer> q = new ArrayDeque<>();
//		boolean[] visited = new boolean[N+1];
		
		
		for(int i = 1; i <= N; i++) {
			if(inDegree[i] == 0) {
				q.offer(i);
//				visited[i] = true;
			}
		}
		
		while(!q.isEmpty()) {
			
			int a = q.poll();
			
			result.add(a);
			
			// 진입 차수 줄이기
			for(int i : list[a] ) {
				inDegree[i]--;
				if(inDegree[i] == 0) {
					q.offer(i);
				}
			}
			
//			for(int i = 1; i <= N; i++) {
//				if(inDegree[i] == 0 && !visited[i]) {
//					q.offer(i);
//					visited[i] = true;
//				}
//			}
			
			
		}
		
		
	}
	
	
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());
		
		inDegree = new int[N+1];
		inDegree[0] = -1;
		
		list = new ArrayList[N+1];
		result = new ArrayList<>();
		
		
		for(int i = 1; i <= N; i++) {
			list[i] = new ArrayList<>();
			
		}
		
		for(int i = 0; i < M; i++) {
			st = new StringTokenizer(br.readLine());
			
			int a = Integer.parseInt(st.nextToken());
			int b = Integer.parseInt(st.nextToken());
			
			list[a].add(b);
			inDegree[b]++;
			
		}
		
//		for(int i =1; i < N+1; i++) {
//			for(int j = 0; j < list[i].size(); j++) {
//				System.out.print(list[i].get(j) + " ");
//			}
//			System.out.println();
//		}
//		
//		for(int i = 0; i < N+1; i++) {
//			System.out.print(inDegree[i] + " ");
//		}
//		System.out.println();
		
		bfs();
		
		StringBuilder sb = new StringBuilder();
		for(int i = 0; i < result.size(); i++) {
			sb.append(result.get(i)).append(" ");
		}
		System.out.print(sb);
		
	}
}
