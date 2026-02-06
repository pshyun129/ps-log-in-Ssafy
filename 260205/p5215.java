package hw.p260205;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class p5215 {
	static int N;
	static int L;
	static int max;
	static int[][] arr;
	
	
	static void dfs(int kalSum, int cnt, int scoreSum) {
		//칼로리가 L을 넘어가면 더 볼 필요 없음
		if(kalSum > L) {
			return;
		}
		
		//전부 다 봤다면 max값 갱신 후 종료
		if(cnt == N) {
			if(scoreSum > max) {
				max = scoreSum;
			}
			return;
		}

		
		//cnt번째 재료를 선택했을 경우
		dfs(kalSum+arr[1][cnt], cnt+1, scoreSum+arr[0][cnt]);
		
		//cnt번째 재료를 선택하지 않았을 경우
		dfs(kalSum, cnt+1, scoreSum);
		
		
		
		
		
	}
	
	
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		
		int T = Integer.parseInt(br.readLine());
		
		for(int test_case = 1; test_case <=T; test_case++) {
			st = new StringTokenizer(br.readLine());
			N = Integer.parseInt(st.nextToken());	//재료의 수
			L = Integer.parseInt(st.nextToken());	//제한 칼로리
			
			arr = new int[2][N];
			
			for(int i = 0; i < N; i++) {
				st = new StringTokenizer(br.readLine());
				arr[0][i] = Integer.parseInt(st.nextToken());
				arr[1][i] = Integer.parseInt(st.nextToken());
			}
			max = 0;
			
			dfs(0, 0, 0);
			System.out.printf("#%d %d\n", test_case, max);
			
			
			
			
		}
		
		
	}
}
