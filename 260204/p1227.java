package hw.p260204;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class p1227 {
	
	static int[][] arr;
	static int[][] visited;
	
	
	
	public static class Point {
		int x;
		int y;
		
		public Point(int x, int y) {
			this.x = x;
			this.y = y;
		}
		
	}
	
	
	static boolean bfs(Point start, Point end) {
	
		Queue<Point> q = new ArrayDeque<>();
		q.offer(start);
		
		int[] dx = {-1, 1, 0, 0};
		int[] dy = {0, 0, -1, 1};
		
		visited[start.x][start.y] = 1;
		visited[end.x][end.y] = 0;
		
		while(!q.isEmpty()) {
			Point p = q.poll();
			if(p.x == end.x && p.y == end.y) {
				return true;
			}
			
			
			//상하좌우 탐색 후 0이면 visited배열에 방문 처리 해주고 큐에 offer
			for(int d = 0; d < 4; d++) {
				if(p.x +dx[d] <0 || p.x +dx[d] >=100 || p.y +dy[d] <0 || p.y +dy[d] >= 100) {
					continue;
				}
				if(arr[p.x + dx[d]][p.y + dy[d]] != 1 && visited[p.x + dx[d]][p.y + dy[d]] == 0) {
					visited[p.x + dx[d]][p.y + dy[d]] = 1;
					q.offer(new Point(p.x + dx[d], p.y + dy[d]));
				}
			}
			
		}
		
		return false;

		
	}
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		
		for(int test_case = 1; test_case <= 10; test_case++) {
			int T = Integer.parseInt(br.readLine());
			
			arr = new int[100][100];
			visited = new int[100][100];
			
			
			
			Point start = new Point(0, 0);
			Point end = new Point(0, 0);
			
			//배열 채우기
			for(int i = 0; i < 100; i++) {
				String s = br.readLine();
				for(int j = 0; j < 100; j++) {
					if(s.charAt(j) - '0' == 2) {
						start = new Point(i, j);
					}else if(s.charAt(j) - '0' == 3) {
						end = new Point(i, j);
					}
					arr[i][j] = s.charAt(j) - '0';
					visited[i][j] = s.charAt(j) - '0';
				}
			}

			boolean result = bfs(start, end);
			
			
			if(result) {
				System.out.printf("#%d 1\n", test_case);
			}

			if(!result) {
				System.out.printf("#%d 0\n", test_case);

			}
		}
	}

}
