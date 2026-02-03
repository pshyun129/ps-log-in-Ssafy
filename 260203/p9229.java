package hw.p260203;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class p9229 {
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		
		int T = Integer.parseInt(br.readLine());
		
		for(int test_case = 1; test_case <= T; test_case++) {
			st = new StringTokenizer(br.readLine());
			
			int N = Integer.parseInt(st.nextToken());	//과자 봉지의 개수
			
			int M = Integer.parseInt(st.nextToken());	//최대 무계
			
			int[] arr = new int[N];
			
			st = new StringTokenizer(br.readLine());
			for(int i = 0; i < N; i++) {
				arr[i] = Integer.parseInt(st.nextToken());
			}
			
			Arrays.sort(arr);
			
			int pl = 0;
			int pr = N - 1;
			int max = 0;
			
			
			while (pl < pr) {
				int sum = arr[pl] + arr[pr];
				
				
				if (sum == M) {
					pl++;
					pr--;
					if(sum > max) max = sum;
				}else if(sum < M) {
					pl++;
					if(sum > max) max = sum;
					
				}else if(sum > M) {
					pr--;
				}
			}
			
			
			if (max == 0) System.out.printf("#%d -1\n", test_case);
			else {
				System.out.printf("#%d %d\n", test_case, max);
			}
			
			
			
		}
		
		
	}
}
