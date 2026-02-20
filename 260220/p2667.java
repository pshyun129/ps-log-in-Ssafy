package hw.p260220;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

import java.util.Collections;
import java.util.List;


public class p2667 {

	static int N, count;
	static int[][] arr;
	static int[][] visited;
	static int[] dx = {-1, 1, 0, 0};	// 상 하 좌 우
	static int[] dy = {0, 0, -1, 1};
	
	
	static void dfs(int i, int j) {
		// 4방위 탐색 후 방문 가능한 곳이 있다면 방문
		for(int d = 0; d < 4; d++) {
			int nx = i + dx[d];
			int ny = j + dy[d];
			
			if(nx < 0 || nx >= N || ny < 0 || ny >= N || visited[nx][ny] == 0) continue;
			
			visited[nx][ny] = 0;
			count++;
			dfs(nx, ny);
			
		}

	}
	
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		
		N = Integer.parseInt(br.readLine());
		
		arr = new int[N][N];
		visited = new int[N][N];	// 0 : 방문 불가, 1 : 방문 가능
		
		for(int i = 0; i < N;i++) {
			String s = br.readLine();
			for(int j = 0; j < N; j++) {
				arr[i][j] = s.charAt(j) -'0';
				visited[i][j] = s.charAt(j) -'0';
			}	
		}
		
		List<Integer> list = new ArrayList<>();		// 단지에 속한 집의 수를 담을 리스트
		
		
		for(int i = 0; i < N; i++) {
			for(int j = 0; j < N; j++) {
				if(visited[i][j] == 0)continue;	// 방문할 수 있는 곳만 해서
				count = 1;						// 시작 칸을 반영해주고
				visited[i][j] = 0;				// 시작 칸을 방문처리 해준다
				dfs(i, j);						// dfs로 돌려보고
				list.add(count);				// 결과를 리스트에 담는다
				
			}
		}
		
		Collections.sort(list);
		
		System.out.println(list.size());
		for(int i = 0; i < list.size(); i++) {
			System.out.println(list.get(i));
		}
		
		
	}
}
