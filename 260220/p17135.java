package hw.p260220;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class p17135 {
	static int N, M, D;
	static int[][] arr, arr2;
	static int[] arrow;
	static int answer;
	
	
	
	static boolean checkMap() {	// 맵에 적군이 있다면 true;
		for(int i = 0; i < N; i++) {
			for(int j = 0; j < M; j++) {
				if(arr[i][j] == 1)return true;
			}
		}
		
		return false;
	}
	
	
	static int findDeadPeople() {
		List<int[]> list = new ArrayList<>();
		
		int count = 0;
		for(int i = 0; i < 3; i++) {
			list.add(shot(i));
		}
		
		for(int i = 0; i < 3; i++) {
			int[] a = list.get(i);
			if(a[0] != -1 && arr[a[0]][a[1]] != 0) {
				arr[a[0]][a[1]] = 0;
				count++;
			}
		}
		
		
		
		return count;
	}
	
	static int[] shot(int i) {
		int x = -1;
		int y = -1;
		int dist = 100000;
		for(int j = 0; j < N; j++) {
			for(int k = 0; k < M; k++) {
				int nowDist = Math.abs(j - N) + Math.abs(k - arrow[i]);
				
				if(nowDist <= D && arr[j][k] == 1) {
					if(nowDist < dist) {
						x = j;
						y = k;
						dist = nowDist;
					}else if(nowDist == dist) {
						if(k < y) {
							x = j;
							y = k;
						}
					}
				}
			}
		}
		
		if(dist == 100000) {
			return new int[] {x, y};
		}else {
			return new int[] {x, y};
		}
		
	}
	
	static void gogogo() {
		// 맵에 있는 병사들 한칸씩 성쪽으로 이동
		for(int i = N-1; i >= 0; i--) {
			
			for(int j = 0; j < M; j++) {
				if(arr[i][j] == 1) {
					arr[i+1][j] = 1;
					arr[i][j] = 0;
				}
			}
		}
		
		// 성에 도착한 병사들 삭제
		for(int i = 0; i < M; i++) {
			arr[N][i] = 0;
		}
		
	}
	
	
	static int simul() {
		int killed = 0;
		arr = new int[N+1][M];
		
		copyArr(arr2, arr);
		
		// 적군이 맵에 남아있다면 
		while(checkMap()) {
			
			// 궁수가 죽일 수 있는 적군을 쏨
			int a = findDeadPeople();
			killed += a;
			// 적군이 한칸씩 앞으로 전진
			gogogo();
			
			
		}

		
		
		
		
		return killed;
	}
	
	
	
	static void dfs(int cnt, int idx) {
		// 종료 조건
		if(cnt == 3) {
//			System.out.println("여까지 오긴함");
			// arrow가 궁수위치
			// 궁수위치 기준으로 시뮬레이션 돌려봄
			// 최댓값 갱신
			answer = Math.max(answer, simul());
			
			return;
		}
		
		
		
		for(int i = idx; i < M; i++) {
			arrow[cnt] = i;
			dfs(cnt+1, i+1);
			arrow[cnt] = 0;
			
			
		}
		
		
	}
	
	static void copyArr(int[][] a, int[][] b) {		// a 의 값을 b 에 복사
		for(int i = 0; i < N; i++) {
			for(int j = 0; j < M; j++) {
				b[i][j] = a[i][j];
				
				
			}
		}
		
		
	}
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());
		D = Integer.parseInt(st.nextToken());
		
		arr2 = new int[N+1][M];
		
		for(int i = 0; i < N; i++) {
			st = new StringTokenizer(br.readLine());
			for(int j = 0; j < M; j++) {
				arr2[i][j] = Integer.parseInt(st.nextToken());
			}
		}
		
		answer = Integer.MIN_VALUE;
		arrow = new int[3];
		dfs(0, 0);
		
		System.out.println(answer);
		
	}

}
