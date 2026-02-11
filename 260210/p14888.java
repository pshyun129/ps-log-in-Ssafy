package hw.p260210;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class p14888 {
	static int N;
	static int[] num;
	static int[] cal;
	static int max, min;
	
	
	
	static void dfs(int cnt, int sum) {
		
		if(cnt == N-1) {
			if(sum > max) max = sum;
			if(sum < min) min= sum;
			return;
		}
		
		
		
		
		
		for(int i = 0; i < 4; i++) {
			if(cal[i] == 0)continue;
			cal[i]--;
			switch(i) {
				case 0:
					dfs(cnt+1, sum + num[cnt+1]);
					break;
				case 1:
					dfs( cnt+1, sum - num[cnt+1]);
					break;
				case 2:
					dfs( cnt+1, sum * num[cnt+1]);
					break;
				case 3:
					dfs( cnt+1, sum / num[cnt+1]);
					break;
			}
			cal[i]++;
			
		}
		
		
		
		
	}
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		
		N = Integer.parseInt(br.readLine());
		num = new int[N];	//숫자 배열
		cal = new int[4]; 	//연산자 배열, +, -, *, /
		
		st = new StringTokenizer(br.readLine());
		for(int i = 0; i < N; i++) {
			num[i] = Integer.parseInt(st.nextToken());
		}
		
		st = new StringTokenizer(br.readLine());
		for(int i = 0; i < 4; i++) {
			cal[i] = Integer.parseInt(st.nextToken());
		}
		max = Integer.MIN_VALUE;
		min = Integer.MAX_VALUE;
		dfs(0, num[0]);

		System.out.println(max);
		System.out.println(min);
	}
}
