package hw.p260313;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.StringTokenizer;

public class p1953 {
	static int N, M, R, C, L;
	static int[][] arr;
	static int[][] visited;
	static int[] dx = {-1, 1, 0, 0};	// 상 하 좌 우
	static int[] dy = {0, 0, -1, 1};
	static List<Integer>[] list;
	
	static void makeRule() {
		list = new ArrayList[8];
		
		for(int i = 1; i < 8; i++) {
			list[i] = new ArrayList<>();
		}
		
		// 상하좌우
		list[1].add(0);
		list[1].add(1);
		list[1].add(2);
		list[1].add(3);
		
		// 상 하
		list[2].add(0);
		list[2].add(1);
		
		// 좌 우
		list[3].add(2);
		list[3].add(3);
		
		// 상 우
		list[4].add(0);
		list[4].add(3);
		
		// 하 우
		list[5].add(1);
		list[5].add(3);
		
		// 하 좌
		list[6].add(1);
		list[6].add(2);
		
		// 상 좌
		list[7].add(0);
		list[7].add(2);
		
	}
	
	static boolean check(int d, int nx, int ny) {
		int checker = 0;
		
		if(d == 1 || d == 3) {
			checker = d-1;
		}else checker = d+1;
		
		for(int i : list[arr[nx][ny]]) {
			if(i == checker)return true;
		}
		
		
		
		return false;
	}
	
	
	
	static int bfs() {
		
		Queue<int[]> q = new ArrayDeque<>();
		
		q.offer(new int[] {R,C});
		visited[R][C] = -1;
		int count = 1;
		
		while(L > 1 && !q.isEmpty()) {
			L--;
			
			int size = q.size();
			
			for(int i = 0; i < size; i++) {
				int[] point = q.poll();
				
				// 현재 위치의 이동 가능 방향 확인
				for(int d : list[arr[point[0]][point[1]]]) {
					int nx = point[0] + dx[d];
					int ny = point[1] + dy[d];
					
					// 범위를 넘어가거나 방문했던 곳 또는 파이프가 없는곳이라면
					if(nx < 0 || nx >= N || ny < 0 || ny >= M || visited[nx][ny] != 1) continue;
					
					// 이동 가능한 위치의 파이프가 현재 위치쪽으로 뻗어 있지 않다면
					if(!check(d, nx, ny)) continue;
					
					visited[nx][ny] = -1;
					count++;
					q.offer(new int[] {nx, ny});
					
					
					
				}

				
				
				
			}	
		}
		
		for(int i = 0; i < N; i++) {
			for(int j = 0; j < M; j++) {
				System.out.print(visited[i][j] + " ");
			}
			System.out.println();
		}
		
		return count;
	}
	
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		StringBuilder sb = new StringBuilder();
		
		int T = Integer.parseInt(br.readLine());
		
		makeRule();
		
		for(int test_case = 1; test_case <= T; test_case++) {
			
			st = new StringTokenizer(br.readLine());
			N = Integer.parseInt(st.nextToken());
			M = Integer.parseInt(st.nextToken());
			R = Integer.parseInt(st.nextToken());
			C = Integer.parseInt(st.nextToken());
			L = Integer.parseInt(st.nextToken());
			
			
			
			arr = new int[N][M];
			visited = new int[N][M];
			
			
			for(int i = 0; i < N; i++) {
				st = new StringTokenizer(br.readLine());
				for(int j = 0; j < M; j++) {
					arr[i][j] = Integer.parseInt(st.nextToken());
					if(arr[i][j] != 0) {
						visited[i][j] = 1;	// 1은 파이프가 있는곳, -1은 방문 체크
					}
				}
			}
			
			
			
			sb.append("#").append(test_case).append(" ").append(bfs()).append("\n");
			
		}
		System.out.println(sb);
	}
}
