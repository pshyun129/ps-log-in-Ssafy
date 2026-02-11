package hw.p260211;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;


public class p2805 {

	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		
		int T = Integer.parseInt(br.readLine());
		
		for(int test_case = 1; test_case <= T; test_case++) {
			
			int N = Integer.parseInt(br.readLine());
			
			int[][] arr = new int[N][N];
			
			int k = N/2;		//중앙인덱스, 배열이 0based이니까 +1 안해도 괜찮음		
			
			for(int i = 0; i < N; i++) {
				String s = br.readLine();
				for(int j = 0; j < N; j++) {
					arr[i][j] = s.charAt(j) - '0';
				}
				
			}
			
			
			//멘헤튼 방식, 보충 수업때 배웠습니다.
			int sum = 0;
			for(int i = 0; i < N; i++) {
				for(int j = 0; j < N; j++) {
					//i, j의 원점으로 부터의 거리가 k보다 작거나 같다면 마름모 내부에 있는것
					if(k >= (Math.abs(i - k) + Math.abs(j-k))) {
						sum += arr[i][j];
					}		
				}
			}
			System.out.printf("#%d %d\n", test_case, sum);
			
			
			
		}
		
		
		
	}
	
	
}
