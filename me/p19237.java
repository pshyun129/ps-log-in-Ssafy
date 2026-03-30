package hw.me;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class p19237 {
	static int N, M, K;
	static List<Integer>[] sharkMoveState;
	static Map[][] arr;
	static Shark[] shark;
	static int[] dx = {-1, 1, 0, 0};
	static int[] dy = {0, 0, -1, 1};
	
	static class Map{
		int sharkNum;	// 냄새를 만든 상어의 번호
		int smell;		// 남은 냄새 카운트
		List<Integer> isThere;
		
		
		public Map(int sharkNum, int smell, List<Integer> isThere) {
			super();
			this.sharkNum = sharkNum;
			this.smell = smell;
			this.isThere = isThere;
		}
		
		
		
		
	}
	
	
	
	static class Shark{
		int shark;		// 상어 번호
		int direction;	// 상어가 현재 바라보고 있는 방향
		int[][] pri;
		
		public Shark(int shark, int direction, int[][] pri) {
			super();
			this.shark = shark;
			this.direction = direction;
			this.pri = pri;
		}
		
		
		
		
		
		
	}
	
	static void smellDown() {
		for(int i = 0; i < N; i++) {
			for(int j = 0; j < N; j++) {
				
				if(arr[i][j].smell != 0) {
					arr[i][j].smell -= 1;
					if(arr[i][j].smell == 0) {
						arr[i][j].sharkNum = 0;
					}
				}
				
			}
		}
	}
	
	
	static void moveShark() {
		
		List<Integer>[][] list2 = new ArrayList[N][N];
		
		for(int i = 0; i < N; i++) {
			for(int j = 0; j < N; j++) {
				list2[i][j] = new ArrayList<>();
			}
		}
		
		
		for(int i = 0; i < N; i++) {
			for(int j = 0; j < N; j++) {
				
				if(arr[i][j].isThere.size()>0) {
					
					int a = arr[i][j].isThere.get(0);
					
					arr[i][j].isThere.remove(0);
					
					boolean move = false;
					
					for(int d = 0; d < 4; d++) {
						int nx = i + dx[shark[a].pri[shark[a].direction][d]];
						int ny = j + dy[shark[a].pri[shark[a].direction][d]];
						
						if(nx < 0 || nx >= N || ny < 0 || ny >= N) continue;
						
						if(arr[nx][ny].sharkNum == 0) {
							list2[nx][ny].add(a);
							shark[a].direction = shark[a].pri[shark[a].direction][d];
//							arr[nx][ny].sharkNum = a;
//							arr[nx][ny].smell = K;
							move = true;
							break;
						}
						
					}
					
					
					if(!move) {
						for(int d = 0; d < 4; d++) {
							int nx = i + dx[shark[a].pri[shark[a].direction][d]];
							int ny = j + dy[shark[a].pri[shark[a].direction][d]];
							
							if(nx < 0 || nx >= N || ny < 0 || ny >= N) continue;
							
							if(arr[nx][ny].sharkNum == a) {
								list2[nx][ny].add(a);
								shark[a].direction = shark[a].pri[shark[a].direction][d];
//								arr[nx][ny].sharkNum = a;
//								arr[nx][ny].smell = K;
								move = true;
								break;
							}
							
						}	
					}
				}		
			}
		}
		

		for(int i = 0; i < N; i++) {
			for(int j = 0; j < N; j++) {

				arr[i][j].isThere = list2[i][j];
				
			}
		}
		
		
	}
	
	
	static void check() {
		for(int i = 0; i < N; i++) {
			for(int j = 0; j < N; j++) {
				
				if(arr[i][j].isThere.size()>0) {
					
					int b = 1000000;
					
					for(int k = 0; k < arr[i][j].isThere.size(); k++) {
						b = Math.min(b, arr[i][j].isThere.get(k));
					}
					
					List<Integer> list = new ArrayList<>();
					
					list.add(b);
					
					arr[i][j].isThere = list;
					arr[i][j].sharkNum = b;
					arr[i][j].smell = K;
					
				}

				
			}
		}
		
	}
	
	static boolean count() {
		int count = 0;
		
		for(int i = 0; i < N; i++) {
			for(int j = 0; j < N; j++) {
				if(arr[i][j].isThere.size() > 0) {
					count++;
					if(count > 1) {
						return false;
					}
				}
				
				
			}
		}
		
		return true;
	}
	
	static int simul() {
		int time = 0;
		
		if(count()) return 0;
		
		while(time < 1000) {
			time++;
			
			// 상어 이동 
			moveShark();
			
			// 남은 냄새 1칸씩 내림
			smellDown();
			

			
			// 겹쳐있는 상어가 있는지 검사, 가장 작은 상어만 남김
			check();
			
			// 판에 상어가 1마리만 남았다면
			if(count()) return time;
			
			
			
			
		}
		return -1;
		
	}
	
	
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		N = Integer.parseInt(st.nextToken());	// 격자의 크기
		M = Integer.parseInt(st.nextToken());	// 상어의 개수
		K = Integer.parseInt(st.nextToken());	// 냄새가 사라지는 이동 수
		
		arr = new Map[N][N];
		
		
		// 맵 만들기
		for(int i = 0; i < N; i++) {
			st = new StringTokenizer(br.readLine());
			for(int j = 0; j < N; j++) {
				int a = Integer.parseInt(st.nextToken());
				
				if(a == 0) {
					List<Integer> list = new ArrayList<>();
					arr[i][j] = new Map(0, 0, list);
					
					
				}else {
					List<Integer> list = new ArrayList<>();
					list.add(a);
					arr[i][j] = new Map(a, K, list);
				}
				
			}
		}
		
		shark = new Shark[M+1];
		
		int[] arr2 = new int[M+1];
		
		st = new StringTokenizer(br.readLine());
		
		for(int i = 1; i <= M; i++) {
			arr2[i] = Integer.parseInt(st.nextToken())-1;
		}
		
		for(int i = 1; i <= M; i++) {
			int[][] arr3 = new int[4][4];
			
			for(int j = 0; j < 4; j++) {
				
				st = new StringTokenizer(br.readLine());
				for(int k = 0; k < 4; k++) {
					arr3[j][k] = Integer.parseInt(st.nextToken())-1;
				}
				
				
				
			}
			shark[i] = new Shark(i, arr2[i], arr3);
		}
		
		
		System.out.println(simul());
		
		
	}
}
