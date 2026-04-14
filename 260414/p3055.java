package hw.p260414;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class p3055 {
	static int R, C;
	static char[][] arr;
	static Queue<Point> rhtma, water;
	static Point qlqj;
	static int[] dx = {-1, 1, 0, 0};
	static int[] dy = {0, 0, -1, 1};
	
	static class Point{
		int x; 
		int y;
		public Point(int x, int y) {
			super();
			this.x = x;
			this.y = y;
		}
		
		
	}
	
	
	
	static int getAns() {
		int time = 0;
		
		
		while(!rhtma.isEmpty()) {
			time++;
			
			
			// 물 이동
			int wSize = water.size();
			for(int i = 0; i < wSize; i++) {
				Point a = water.poll();
				
				for(int d = 0; d < 4; d++) {
					int nx = a.x + dx[d];
					int ny = a.y + dy[d];
					
					if(nx < 0 || nx >= R || ny < 0 || ny >= C || arr[nx][ny] == 'D' || arr[nx][ny] == '*' || arr[nx][ny] == 'X')continue;
					arr[nx][ny] = '*';
					water.offer(new Point(nx, ny));
				}
			}
			
			
			// 고슴도치 이동
			
			int rSize = rhtma.size();
			for(int i = 0; i < rSize; i++) {
				Point a = rhtma.poll();
				
				for(int d = 0; d < 4; d++) {
					int nx = a.x + dx[d];
					int ny = a.y + dy[d];
					
					if(nx < 0 || nx >= R || ny < 0 || ny >= C || arr[nx][ny] == '*' || arr[nx][ny] == 'X' || arr[nx][ny] == 'S')continue;
					if(arr[nx][ny] == 'D') return time;
					arr[nx][ny] = 'S';
					rhtma.offer(new Point(nx, ny));
				}	
			}	
//			System.out.println("=================");
//			
//			for(int i = 0; i < R; i++) {
//				for(int j = 0; j < C; j++) {
//					System.out.print(arr[i][j] + " ");
//				}
//				System.out.println();
//			}
		}
		
		

		
		
		return -1;
	}
	
	public static void main(String[] args) throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		R = Integer.parseInt(st.nextToken());
		C = Integer.parseInt(st.nextToken());
		
		rhtma = new ArrayDeque<>();
		water = new ArrayDeque<>();
		arr = new char[R][C];
		
		
		for(int i = 0; i < R; i++) {
			String s = br.readLine();
			for(int j = 0; j < C; j++) {
				arr[i][j] = s.charAt(j);
				if(arr[i][j] == 'D') {
					qlqj = new Point(i, j);
					
				}else if(arr[i][j] == 'S') {
					rhtma.add(new Point(i, j));
				}else if(arr[i][j] == '*') {
					water.offer(new Point(i, j));
				}
			}
		}
		
		int result = getAns();
		
		if(result == -1) {
			System.out.println("KAKTUS");
		}else {
			System.out.println(result);
		}
		
	}
}
