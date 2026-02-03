package hw.p260203;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class p2470 {
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		
		int N = Integer.parseInt(br.readLine());
		
		int[] arr = new int[N];
		
		
		
		st = new StringTokenizer(br.readLine());
		for(int i = 0; i < N; i++) {
			arr[i] = Integer.parseInt(st.nextToken());
		}
		
		//정렬
		Arrays.sort(arr);
		
		
		int pl = 0;			//왼쪽 포인터
		int pr = N - 1; 	//오른쪽 포인터
		int x = 0; 			//정답(둘 중 작은수)
		int y = 0;			//정답(둘 중 큰수)
		int a = Integer.MAX_VALUE;
		
		while(pl < pr) {
			int sum = arr[pl] + arr[pr];
			
			if(sum == 0) {	//0이면 가장 작은 수 이므로 출력 후 종료
				System.out.println(arr[pl] + " " + arr[pr]);
				return;
			}else if(sum < 0) {
				
				if(Math.abs(sum) < a) {	//절댓값 비교 
					x = arr[pl];
					y = arr[pr];
					a = Math.abs(sum);
				}
				pl++;
			}else if(sum > 0) {
				
				if(Math.abs(sum) < a) {	//절댓값 비교
					x = arr[pl];
					y = arr[pr];
					a = Math.abs(sum);
				}
				pr--;
			}
		}
		System.out.println(x + " " + y);
		
		
	}
}
