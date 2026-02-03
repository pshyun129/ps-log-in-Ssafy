package hw.p260203;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class p1940 {
	static int N;
	static int M;
	static int[] arr;
	
	
	static int twoPointer() {
		int answer = 0;
		
		int pl = 0; 	//왼쪽 포인터
		int pr = N-1;	//오른쪽 포인터
		
		while(pl < pr) {
			int sum = arr[pl] + arr[pr];
			if (sum == M) {
				pl++;
				pr--;
				answer++;
			}else if(sum < M) {
				pl++;
				
			}else if(sum > M) {
				pr --;
			}
			
		}
		
		
		
		
		return answer;
	}
	
	
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		N = Integer.parseInt(br.readLine());	//재료의 개수
			
		M = Integer.parseInt(br.readLine());	//갑옷을 만드는데 필요한 기수
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		arr = new int[N];
		
		for(int i = 0; i < N; i++) {
			arr[i] = Integer.parseInt(st.nextToken());
		}
		
		Arrays.sort(arr);
		
		System.out.println(twoPointer());
		
		
	}
}
