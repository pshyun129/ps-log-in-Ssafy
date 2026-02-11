package hw.p260211;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class p1486 {
	static int N, B;
	static int[] arr;
	static int min;
	
	
	static void dfs(int cnt, int sum) {
		//종료 조건
		if(cnt == N) {
			if(sum >= B) {
				if (sum < min) {
					min = sum;
				}
			}
			
			return;
		}
		
		//이미 sum이 최솟값을 넘어선 상황이면 종료
		if(sum > min) return;
		
		
		
		
		
		//선택한경우
		dfs(cnt+1, sum + arr[cnt]);
		
		//선택하지 않은 경우
		dfs(cnt +1, sum);
		
		
		
	}
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		
		int T = Integer.parseInt(br.readLine());
		
		for(int test_case = 1; test_case<= T; test_case++) {
			st = new StringTokenizer(br.readLine());
			N = Integer.parseInt(st.nextToken());
			B = Integer.parseInt(st.nextToken());
			arr = new int[N];
			
			st = new StringTokenizer(br.readLine());
			for(int i = 0; i < N; i++) {
				arr[i] = Integer.parseInt(st.nextToken());
			}
			
			min = Integer.MAX_VALUE;
			
			dfs(0, 0);
			
			System.out.printf("#%d %d\n", test_case, min-B);
			
			
			
		}
		
	}
}
