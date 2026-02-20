package hw.p260220;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.StringTokenizer;

public class p2623 {
	static int N, M;
	static List<Integer>[] list;
	static List<Integer> result;
	static int[] inDegree;
	static boolean check;
	
	
	static void bfs() {
		Queue<Integer> q = new ArrayDeque<>();
		
		// 진입 차수가 0인것들 큐에 offer
		for(int i = 1; i <= N; i++) {
			if(inDegree[i] == 0) {
				q.offer(i);
			}
		}
		
		
		
		while(!q.isEmpty()) {
			
			int a = q.poll();
			
			result.add(a);
			
			// 진입차수 내려주고 0이면 큐에 offer
			for(int i : list[a] ) {
				inDegree[i]--;
				if(inDegree[i] == 0) {
					q.offer(i);
				
				}
			}			
		}
		
		// 사이클이 있는지 검사
		for(int i = 1; i <= N; i++) {
			if(inDegree[i] != 0) {
				check = false;
				break;
			}
		}
		
	}
	
	
	

	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		N = Integer.parseInt(st.nextToken());	// 가수 
		M = Integer.parseInt(st.nextToken());	// 보조 pd 수
		
		list = new ArrayList[N+1];	// 가수 리스트
		
		inDegree = new int[N+1];	// 진입 차수 배열
		inDegree[0] = -1;
		
		result = new ArrayList<>();	// 결과 리스트
		
		for(int i = 1; i <= N; i++) {
			list[i] = new ArrayList<>();
		}
		
		// 순서 그래프화
		for(int i = 0; i < M; i++) {
			st = new StringTokenizer(br.readLine());
			int t = Integer.parseInt(st.nextToken()) - 1;
			int a = Integer.parseInt(st.nextToken());
			for(int j = 0; j < t; j++) {
				int b = Integer.parseInt(st.nextToken());
				list[a].add(b);
				inDegree[b]++;
				a = b;
			}
			
			
		}
		check = true;
		
		bfs();
		
		//그래프에 사이클이 있다면 0 출력 하고 return;
		if(!check) {	
			System.out.print(0);
			return;
		}
		
		StringBuilder sb = new StringBuilder();
		
		for(int i = 0; i < result.size(); i++) {
			sb.append(result.get(i)).append("\n");
		}
		
		System.out.print(sb);
		
		
	}
}
