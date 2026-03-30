package hw.p260220;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

/*
 * 한 턴에 치즈가 공기와 접촉한 칸은 녹아버린다
 * 다만 공기와 접촉되어 있지 않은 구멍은 공기 판정이 아님
 * 그럼 그냥 가장자리에서 bfs 돌리면 되는거 아닌가?
 * 돌리다가 치즈를 만나면 종료
 * 치즈가 남아있지 않다면 중지
 * 
 */





public class p2636 {
	static int N, M;
	static int[][] arr;
	static int time, count;
	static int[] dx = {-1, 1, 0, 0};
	static int[] dy = {0, 0, -1, 1};
	
	
	static boolean check() {
		for(int i = 0; i < N; i++) {
			for(int j = 0; j < M; j++) {
				if(arr[i][j] == 1) {
					return true;
				}
			}
		}
		return false;
	}
	
	
	static void bfs() {
		boolean[][] visited = new boolean[N][M];
		
		Queue<int[]> q = new ArrayDeque<>();
		q.offer(new int[] {0,0});
		visited[0][0] = true;
		
		
		while(!q.isEmpty()) {
			int[] a = q.poll();
			
			
			for(int d = 0; d < 4; d++) {
				int nx = a[0] + dx[d];
				int ny = a[1] + dy[d];
				
				if(nx < 0 || nx >= N || ny < 0 || ny >= M || visited[nx][ny]) continue;
				
				if(arr[nx][ny] == 0) {
					visited[nx][ny] = true;
					q.offer(new int[] {nx, ny});
					
				}else {
					visited[nx][ny] = true;
					arr[nx][ny] = 0;
				}
			}
		}
	}
	
	
	static int getCheezeCnt() {
		int cnt = 0;
		
		for(int i = 0; i < N; i++) {
			for(int j = 0; j < M; j++) {
				if(arr[i][j] == 1) {
					cnt++;
				}
			}
		}
		
		
		return cnt;
	}
	
	static void simul() {
		time = 0;
		count = 0;
		
		// 
		while(true) {

			// 치즈의 개수를 세서 count 업데이트
			count = getCheezeCnt();	
			
			// 가장자리에서 bfs를 함 -> 치즈의 가장자리 판별 후 0으로 변경
			bfs();
			
			// 만약 치즈가 남아있지 않다면 break
			if(!check())break;
			
			time++;
		}
	}
	
	
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		N = Integer.parseInt(st.nextToken());	// 행
		M = Integer.parseInt(st.nextToken());	// 열
		
		arr = new int[N][M];
		
		for(int i = 0; i < N; i++) {
			st = new StringTokenizer(br.readLine());
			
			for(int j = 0; j < M; j++) {
				arr[i][j] = Integer.parseInt(st.nextToken());
				
			}
		}
		
		simul();
		
		System.out.println(time+1);
		System.out.println(count);
		
		
		
	}
}
