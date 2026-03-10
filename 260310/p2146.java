package hw.p260310;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.StringTokenizer;

public class p2146 {
	static int N;
	static int[][] arr;
	static int[] dx = {-1, 1, 0, 0};
	static int[] dy = {0, 0, -1, 1};
	static int min;
	static List<int[]>[] list;
	static int island;

	// 섬별로 번호를 부여해줌 + 섬의 개수 구하기
	static int changeArr() {
		
		int cnt = 1;
		for(int i = 0; i < N; i++) {
			for(int j = 0; j < N; j++) {
				if(arr[i][j] == -1) {
					
					Queue<int[]> q = new ArrayDeque<>();
					
					q.offer(new int[] {i, j});
					arr[i][j] = cnt;
					
					while(!q.isEmpty()) {
						
						int[] point = q.poll();
						
						for(int d = 0; d < 4; d++) {
							int nx = point[0] + dx[d];
							int ny = point[1] + dy[d];
							
							if(nx < 0 || nx >= N || ny < 0 || ny >= N || arr[nx][ny] != -1)continue;
							arr[nx][ny] = cnt;
							q.offer(new int[] {nx, ny});
						}
					}
					
					cnt++;
				}
				
				
			}
		}
		
//		for(int i = 0; i < N; i++) {
//			for(int j = 0; j < N; j++) {
//				System.out.print(arr[i][j] + " ");
//			}
//			System.out.println();
//		}
		
		
		return cnt;
	}
	
	
	
	// 섬의 가장자리 좌표를 list[섬번호]에 저장
	static void makeList() {
		for(int i = 0; i < N; i++) {
			for(int j = 0; j < N; j++) {
				if(arr[i][j] != 0) {
					for(int d = 0; d < 4; d++) {
						int nx = i + dx[d];
						int ny = j + dy[d];
						if(nx < 0 || nx >= N || ny < 0 || ny >= N)continue;
						if(arr[nx][ny] == 0) {
							list[arr[i][j]].add(new int[] {i, j});
							break;
						}
					}
				}
			}
		}
	}
	
	// 2개의 섬을 선택 후 가장자리의 거리차를 구함, 최솟값 갱신
	// 모든 섬의 가장자리 최솟값을 찾은 후 최종 최솟값 갱신
	static void getMin() {
		
		for(int i = 1; i < island; i++) {
			for(int j = i+1; j <= island; j++) {
				
				
				for(int k = 0; k < list[i].size(); k++) {
					for(int l = 0; l < list[j].size(); l++) {
						int[] point1 = list[i].get(k);
						int[] point2 = list[j].get(l);
						
						int dist = Math.abs(point1[0] - point2[0]) + Math.abs(point1[1] - point2[1]) - 1;
						
						min = Math.min(min, dist);
						
					}
				}
			}
		}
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
				if(a == 1) {
					arr[i][j] = -1;
				}else arr[i][j] = a;
		
				
			}
		}
		
		island = changeArr();
		
		list = new ArrayList[island+1];
		
		for(int i = 1; i <= island; i++) {
			list[i] = new ArrayList<>();
		}
		
		makeList();
		
		min = Integer.MAX_VALUE;
		
		getMin();
		
		System.out.print(min);
		
	}

}
