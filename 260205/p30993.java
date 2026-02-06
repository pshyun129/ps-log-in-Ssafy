package hw.p260205;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class p30993 {
	static int N;
	static int[] carState;
	static int result;
	
	
	static void dfs(int cnt) {
		
		if(cnt == N) {
			
			
			result++;
//			System.out.println(result);
			return;
		}
		
		
		for(int i = 0; i < 3; i++) {
			if(carState[i] == 0) continue;
			carState[i]--;
			
			dfs(cnt+1);
			
			carState[i]++;
			
			
		}
		
		
		
	}
	
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		N = Integer.parseInt(st.nextToken());
		
		//0 : A, 1 : B, 2 : C
		carState = new int[3];
		for(int i = 0; i < 3; i++) {
			carState[i] = Integer.parseInt(st.nextToken());
		}
		
		result = 0;
		dfs(0);
		
		System.out.print(result);
		
		
		
	}

}
