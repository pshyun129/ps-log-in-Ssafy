package hw.p260205;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class p2115 {
	static int N; 
	static int M;
	static int C;
	static int[][] arr;
	static int[] result;
	static int max;
//	static int p1max;
//	static int p2max;
	static int fmax;
	
	
	
	
	static void dfs(int cnt, int start, int god, int sum, int score) {	//dfs횟수 카운터, 시작위치, 끝 위치 , 행`
		
		//합이 C보다 크면 리턴
		if(sum > C) {
			return;
		}
		
		if (cnt == M) {
			if (max < score) {
				max = score;
			}
			return;
		}
		
		
		//숫자를 선택한 경우
		dfs(cnt+1, start+1, god, sum+arr[god][start],score + (arr[god][start] * arr[god][start]) );
		
		//숫자를 선택하지 않은 경우
		dfs(cnt+1, start+1, god, sum, score);
		
	}
	
	
	static void findMaxPoint() {

		for(int i = 0; i < N; i++) {
			for(int j = 0; j < N; j++) {	//player1 위치
				if(j+M-1 >= N) continue;
				max = 0;
				//p1 dfs
				dfs(0,  j, i, 0, 0);
				int p1 = max;
				
				for(int k = i; k < N; k++) {
					for(int h = (k == i)? j+M : 0; h < N; h++) {		//player2 위치
						
						if(h+M-1 >= N || (k == i && h <= j+M-1)) continue;	//p2의 끝이 배열 범위를 벗어나거나, p2의 시작이 p1의 끝과 겹치면 넘김
						
						
						max = 0;
						//p2 dfs
						dfs(0,  h, k, 0, 0);
						int p2 = max;

						
						if(p1 + p2 > fmax) {
							fmax = p1 + p2;
						}
						//둘 합을 최댓값 갱신
						
						
					}
				}	
			}
		}
		
	}
	
	
	
	

	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		 int T = Integer.parseInt(br.readLine());
		 
		 for(int test_case = 1; test_case <=T; test_case++) {
			 st = new StringTokenizer(br.readLine());
			 
			 N = Integer.parseInt(st.nextToken());
			 M = Integer.parseInt(st.nextToken());
			 C = Integer.parseInt(st.nextToken());
			 
			 arr = new int[N][N];
//			 p1max = 0;
//			 p2max = 0;
			 fmax = 0;
			 
			 for(int i = 0; i < N; i++) {
				 st = new StringTokenizer(br.readLine());
				 for(int j = 0; j < N; j++) {
					 arr[i][j] = Integer.parseInt(st.nextToken());
					 
				 }
			 }

			 result = new int[N];
			 
			 findMaxPoint();
			 
			 System.out.printf("#%d %d\n", test_case, fmax);
			 
		 }
		
		
		
		
	}
}
