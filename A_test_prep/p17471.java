package hw.forA;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.StringTokenizer;

public class p17471 {

	static int N;
	static List<Integer>[] list;
	static int[] human;
	static boolean[] visited;
	static int min;
	
	static void dfs(int cnt, int choise) {		// 1 시작
		if(cnt > N) {
			if(choise == 0 || choise == N) return;
			
			// 이어져있는지 확인 해보고
			if(bfs()) {
				// 최솟값을 구하고
				int thismin = getHuman();

				if(thismin == 0) {
					System.out.print(thismin);
					System.exit(0);
				}
				
				// 최솟값 갱신
				min = Math.min(min, thismin);
			}
			
			
			
			
			return;
		}
		
		// 선택하는 경우
		visited[cnt] = true;
		dfs(cnt+1, choise + 1);
		
		
		
		visited[cnt] = false;
		// 선택하지 않는 경우
		dfs(cnt+1, choise);
		
		
		
	}
	
	
	static int getHuman() {
		int answer = 0;
		int red = 0;
		int blue = 0;
		
		for(int i = 1; i <= N; i++) {
			if(visited[i]) {
				red += human[i];
			}else blue += human[i];
		}
		
		answer = Math.abs(red - blue);
		
		return answer;
	}
	
	
	
	static boolean bfs() {
//		int answer = 0;
//		List<Integer> red = new ArrayList<>();	// true
//		List<Integer> blue = new ArrayList<>();	// false
		
		
		boolean[] check = new boolean[N+1];
		Queue<Integer> red = new ArrayDeque<>();
		Queue<Integer> blue = new ArrayDeque<>();
		
		
		for(int i = 1; i <= N; i++) {
			if(visited[i]) {
				red.offer(i);
				check[i] = true;
				break;
			}
		}
		
		for(int i = 1; i <= N; i++) {
			if(!visited[i]) {
				blue.offer(i);
				check[i] = true;
				break;
			}
		}
		
		
		// 빨간팀이 이어져 있는가?
		while(!red.isEmpty()) {
			int a = red.poll();
			
			
			for(int i : list[a]) {
				if(check[i] == true) continue;
				if(!visited[i]) continue;
				check[i] = true;
				red.offer(i);
			}
		}
		
		// 파란팀이 이어져 있는가?
		while(!blue.isEmpty()) {
			int a = blue.poll();
			
			
			for(int i : list[a]) {
				if(check[i] == true) continue;
				if(visited[i])continue;
				check[i] = true;
				blue.offer(i);
			}
		}
		
		// 모든 곳을 방문했는가?
		for(int i = 1; i <= N; i++) {
			if(check[i] == false) {
				return false;
			}
		}
		
		return true;
	}
	
	
	
	
	
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		
		N = Integer.parseInt(br.readLine());
		human = new int[N+1];
		visited = new boolean[N+1];
		
		st = new StringTokenizer(br.readLine());
		for(int i = 1; i <= N; i++) {
			human[i] = Integer.parseInt(st.nextToken());
			
		}
		
		
		list = new ArrayList[N+1];
		
		for(int i = 1; i <= N; i++) {
			list[i] = new ArrayList<>();
		}
		
		
		for(int i = 1; i <= N; i++) {
			st = new StringTokenizer(br.readLine());
			int b = Integer.parseInt(st.nextToken());
			
			for(int j = 0; j < b; j++) {
				int a = Integer.parseInt(st.nextToken());
				list[a].add(i);
				list[i].add(a);
				
			}
			
			
		}
		
		min = 1000000;
		
		dfs(1, 0);
		
		if(min == 1000000) {
			System.out.print(-1);
		}else System.out.print(min);
		
		
		
		
	}
}
