package hw.p260206;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class p1182 {
	static int[] arr;
	static int N;
	static int S;
	static int count;
	
	
	static void dfs(int cnt, int sum, int pickNo) {
		//종료 조건
		if(cnt == N) {
			
			if(pickNo == N) {
				return;
			}
			
			if(sum == S) {
				count++;
			}
			return;
		}
		
		
		
		//선택한 경우
		dfs(cnt+1, sum + arr[cnt], pickNo);
		
		//선택하지 않은 경우
		dfs(cnt+1, sum, pickNo+1);
	}
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		N = Integer.parseInt(st.nextToken());
		S = Integer.parseInt(st.nextToken());
		
		arr = new int[N];
		
		st = new StringTokenizer(br.readLine());
		for(int i = 0; i < N; i++) {
			arr[i] = Integer.parseInt(st.nextToken());
		}
		
		
		dfs(0, 0, 0);
		
		
		System.out.println(count);
		
		
	}

}
