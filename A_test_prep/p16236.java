package hw.forA;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Queue;
import java.util.StringTokenizer;

/*
 * 더이상 먹을 수 있는 물고기가 공간에 없다면 종료
 * 가장 가까운 물고기 부터 먹음
 * 처음 아기 상어의 크기는 2 자신의 크기만큼의 물고기를 먹으면 크기가 3이 된다.
 * 
 * 현재 크기보다 작은 물고기의 위치를 찾아야 하는데
 * 아기 상어 위치에서 갈수 있는 곳을 탐색해보고 자기보다 작은 물고기가 나오면 그거 먹으러감
 * 
 * 
 * 
 */


public class p16236 {
	static int N; 
	static int[][] arr;
	static Point babyShark;
	static boolean check;
	static int[] dx = {-1, 1, 0, 0};
	static int[] dy = {0, 0, -1, 1};
	
	
	static class Point implements Comparable<Point>{
		int x;
		int y;
		int size;
		int eat;
		
		public Point(int x, int y, int size, int eat) {
			super();
			this.x = x;
			this.y = y;
			this.size = size;
			this.eat = eat;
		}
		
		public Point(int x, int y) {
			super();
			this.x = x;
			this.y = y;
		}

		public Point(int x, int y, int size) {
			super();
			this.x = x;
			this.y = y;
			this.size = size;
		}

		@Override
		public int compareTo(Point o) {
			
			if(this.size == o.size) {
				if(this.x == o.x) {
					return Integer.compare(this.y, o.y);
					
				}
				
				
				return Integer.compare(this.x, o.x);
			}
			
			
			return Integer.compare(this.size, o.size);
		}
		
		
		
		
		
	}
	
	
	
	
	
	static void move(Point p) {
		// 식사 후 상태를 반영
		arr[p.x][p.y] = 0;
		babyShark.x = p.x;
		babyShark.y = p.y;
		
		// 사이즈 반영
		babyShark.eat += 1;
		if(babyShark.eat == babyShark.size) {
			babyShark.eat = 0;
			babyShark.size += 1;
		}
		
	}
	
	
	
	
	
	static Point bfs() {
		
		Queue<Point> q = new ArrayDeque<>();
		
		List<Point> list = new ArrayList<>();
		
		
		boolean[][] visited = new boolean[N][N];
		
		q.offer(new Point(babyShark.x, babyShark.y, 0));
		visited[babyShark.x][babyShark.y] = true;
		
		
		while(!q.isEmpty()) {
			
			Point p = q.poll();
			
			// 만약 현재 위치가 물고기이고, 물고기의 크기가 상어의 크기보다 작다면
			if (arr[p.x][p.y] > 0 && arr[p.x][p.y] < babyShark.size) {
				check = true;
				list.add(p);
			}
			
			
			for(int d = 0; d < 4; d++) {
				int nx = p.x + dx[d];
				int ny = p.y + dy[d];
				
				// 배열 범위 밖이거나 방문한 곳이면 넘김
				if(nx < 0 || nx >= N || ny < 0 || ny >= N || visited[nx][ny]) continue;
				
				// 가려는 칸이 상어의 크기보다 크면 넘김
				if(arr[nx][ny] > babyShark.size) continue;
				
				visited[nx][ny] = true;
				
				q.offer(new Point(nx, ny, p.size+1));
				
			}
		}
		
		if(list.size() == 0) {
			return null;
		}else {
			
			Collections.sort(list);
			return list.get(0);
		}
	}
	
	
	
	static int getAnswer(){
		int dist = 0;
		
		
		while(true) {
			// bfs로 가장 가까우면서 현재 상어의 크기보다 작은 물고기를 찾는다
			check = false;
			Point p = bfs();
			
			if(!check) break;
			
			
			// 거리만큼 이동하고 그 위치를 0으로 바꾼다.
			dist += p.size;	// size 를 dist 로 사용
			
			move(p);
			
		}
		
		
		return dist;
	}
	
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		
		N = Integer.parseInt(br.readLine());
		
		arr = new int[N][N];
		
		for(int i = 0; i < N; i++) {
			st = new StringTokenizer(br.readLine());
			for(int j = 0; j < N; j++) {
				int a = Integer.parseInt(st.nextToken());
				if(a == 9) {
					babyShark = new Point(i, j, 2, 0);
				}else arr[i][j] = a;
				
			}
		}
		System.out.println(getAnswer());
		
		
	}
}
