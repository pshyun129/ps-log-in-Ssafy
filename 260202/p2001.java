package hw.p260202;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class p2001 {
	static int[][] sumArr;
	static int N;
	static int M;
	
	static int findAnswer() {	//MxM 최대값 검사
		int answer = 0;
		
		for(int i = M; i <= N; i++) {	
			for(int j = M; j <= N; j++) {
				int sum = sumArr[i][j] - sumArr[i-M][j] -sumArr[i][j-M] + sumArr[i-M][j-M];
				if(sum > answer) {
					answer = sum;
				}
			}
		}
		return answer;
	}
	

	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		
		int T = Integer.parseInt(br.readLine());
		
		for(int test_case = 1; test_case <= T; test_case++) {
			st = new StringTokenizer(br.readLine());
			
			N = Integer.parseInt(st.nextToken());	//배열의 크기
			M = Integer.parseInt(st.nextToken());	//파리채의 크기
			
			//누적합 배열 만들기
			sumArr = new int[N+1][N+1];
			
			for(int i = 1; i<=N; i++) {
				st = new StringTokenizer(br.readLine());
				for(int j = 1; j <= N; j++) {
					sumArr[i][j] = Integer.parseInt(st.nextToken()) + sumArr[i-1][j] + sumArr[i][j-1] - sumArr[i-1][j-1];	
				}
			}
			
			
			System.out.printf("#%d %d\n", test_case, findAnswer());		
		}
	}
}
