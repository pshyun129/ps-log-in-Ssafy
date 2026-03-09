package hw.p260309;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import java.util.ArrayList;
import java.util.List;

import java.util.StringTokenizer;

public class p13023 {

	static int N, M;
	static List<Integer>[] list;
	static boolean find;
	static boolean[] visited;
	
	
	static int findAnswer() {
		find = false;
		if(M < 4)return 0;
		
		for(int i = 0; i < N; i++) {
			visited = new boolean[N];
			visited[i] = true;
			dfs(0, i);
			if(find) return 1;
		}
		
		return 0;
		
	}
	

	// 깊이 4 이상인 관계가 있다면 종료
	static void dfs(int cnt, int idx) {
		
		if(find) return;
		
		if(cnt == 4) {
			find = true;
			return;
		}
		
		
		for(int i : list[idx]) {
			if(visited[i]) continue;
			visited[i] = true;
			dfs(cnt+1, i);		
			visited[i] = false;
		}
	}
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		N = Integer.parseInt(st.nextToken());	// 사람수
		M = Integer.parseInt(st.nextToken());	// 친구 관계 수
		
		list = new ArrayList[N];
		
		// 그래프 선언
		for(int i = 0; i < N; i++) {
			list[i] = new ArrayList<>();
		}
		
		
		// 그래프 만들기
		for(int i = 0; i < M; i++) {
			st = new StringTokenizer(br.readLine());
			int a = Integer.parseInt(st.nextToken());
			int b = Integer.parseInt(st.nextToken());
			
			list[a].add(b);
			list[b].add(a);
			
			
		}
		
		
		System.out.print(findAnswer());
		
		
		
		
	}
}
