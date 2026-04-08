package hw260408;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class p12865 {
	
	
	public static void main(String[] args) throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());	// 물품의 수
		int K = Integer.parseInt(st.nextToken());	// 버틸 수 있는 무게
		
		int[] weight = new int[N+1];
		int[] value = new int[N+1];
		
		for(int i = 1; i <= N; i++) {
			st = new StringTokenizer(br.readLine());
			weight[i] = Integer.parseInt(st.nextToken());
			value[i] = Integer.parseInt(st.nextToken());
		}
		
		int[][] dp = new int[N+1][K+1];
		
		
		for(int i = 1; i <= N; i++) {
			
			for(int j = 1; j <= K; j++) {
				
				// 선택했을 때 -> 기존 최적해와 같다
				dp[i][j] = dp[i-1][j];
				
				// 선택하지 않았을 때, 즉 j 크기가 선택한 물건의 무게 보다 작지 않으면
				// 
				if(j >= weight[i]) {
					dp[i][j] = Math.max(dp[i][j], value[i] + dp[i-1][j - weight[i]]);
				}
			}
		}
		
		System.out.println(dp[N][K]);

	}

}
