package hw.p260202;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class p11659 {
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());	//자연수의 개수
		int M = Integer.parseInt(st.nextToken());	//구해야 하는 합의 수
		
		st = new StringTokenizer(br.readLine());
		
		//누적합 배열 생성
		int[] sumArr = new int[N+1];
		for(int i = 1; i <= N; i++) {
			sumArr[i] = Integer.parseInt(st.nextToken()) + sumArr[i-1];
		}
		
		//범위별 결과값 sb에 저장
		StringBuilder sb = new StringBuilder();
		for(int k = 0; k < M; k++) {
			st = new StringTokenizer(br.readLine());
			
			int i = Integer.parseInt(st.nextToken());
			int j = Integer.parseInt(st.nextToken());
			
			sb.append(sumArr[j] - sumArr[i-1]).append("\n");
		}
		
		System.out.print(sb);

	}
}
