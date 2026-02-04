package hw.p260204;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class p1231 {
	static int N;
	static char[] arr;
	static String s;
	
	static void dfs(int idx) {
		if(idx > N) return;
	
		dfs(idx*2);
		
		s= s+arr[idx];
		
		dfs(idx*2+1);
		
		
		
	}
	
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st ;
		
		for(int test_case = 1; test_case <= 10; test_case++) {
			N = Integer.parseInt(br.readLine());
			
			arr = new char[N+1];
			
			for(int i = 1; i <= N; i++) {
				st = new StringTokenizer(br.readLine());
				arr[Integer.parseInt(st.nextToken())] = st.nextToken().charAt(0);
				
				
			}
			s = "";
			dfs(1);
			System.out.printf("#%d %s\n", test_case, s);
			
		}
		
		
		
	}

}
