package hw.p260311;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class p8382 {
	static Point start1, start2, end1, end2;
	static int[][][] dist;
	static int[] dx = { 0, 0, -1, 1};	// 좌 우, 상 하
	static int[] dy = {-1, 1, 0, 0};
	
	
	static class Point{
		int row;
		int col;
		int direction;		// 직전 방향 => 0이면 가로이동, 2이면 세로 이동
		public Point(int row, int col, int direction) {
			super();
			this.row = row;
			this.col = col;
			this.direction = direction;
		}

	}
	
	
	static int bfs() {
		
		Queue<Point> q = new ArrayDeque<>();
		
		// 2개 넣고 시작
		q.offer(start1);
		q.offer(start2);
		int a = 0;
		
		while(!q.isEmpty()) {
			
			
			Point a1 = q.poll();
			
			
			// 둘 중 하나가 목적지에 도착하면 종료
			if(a1.row == end1.row && a1.col == end1.col) {
				a = a1.direction;
				break;
			}
				
			
			// 직전 방향과 반대 방향으로 idx설정
			int idx = (a1.direction == 0) ? 2 : 0;
			
			for(int i = 0; i < 2; i++) {
				// 직전 방향과 반대방향 2개의 방향 탐색
				int nx = a1.row + dx[idx+i];
				int ny = a1.col + dy[idx+i];
				
				// 배열 범위 밖으로 나가면 continue;
				if(nx < 0 || nx >= 201 || ny < 0 || ny >= 201)continue;
				
				// 방문체크
				if(dist[nx][ny][idx] != 0)continue;
				
				// dist 반영, 직전 방향 dist배열꺼에 1 더해줘야함
				dist[nx][ny][idx] = dist[a1.row][a1.col][a1.direction] + 1;
				q.offer(new Point(nx, ny, idx));
			}
		}
		
		
		
		return a;
		
	}
	
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		StringBuilder sb = new StringBuilder();
		
		int T = Integer.parseInt(br.readLine());
		
		for(int test_case = 1; test_case <= T; test_case++) {
			st = new StringTokenizer(br.readLine());
			
			// 0과 2를 사용, 2방향 탐색과 통일하기 위해
			dist = new int[201][201][3];
			
			int a = Integer.parseInt(st.nextToken()) + 100;
			int b = Integer.parseInt(st.nextToken()) + 100;
			start1 = new Point(a, b, 0);
			start2 = new Point(a, b, 2);
			
			int c = Integer.parseInt(st.nextToken()) + 100;
			int d = Integer.parseInt(st.nextToken()) + 100;
			end1 = new Point(c, d, 0);


			int result = bfs();
			
			sb.append("#").append(test_case).append(" ").append(dist[end1.row][end1.col][result]).append("\n");
			
			
		}
		System.out.print(sb);
	}
	
	
}
