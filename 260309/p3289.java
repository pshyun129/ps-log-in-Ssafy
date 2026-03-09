package hw.p260309;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class p3289 {
	static int N, M;
	static int[] parents;
	
	
	static void make() {
		parents = new int[N+1];
		parents[0] = -1;
		
		
		for(int i = 1; i <= N; i++) {
			parents[i] = i;
		}
	}
	
	
	static int findSet(int a) {
		if(a == parents[a]) return a;
		return parents[a] = findSet(parents[a]);
	}
	
	static void union(int a, int b) {
		int aRoot = findSet(a);
		int bRoot = findSet(b);
		
		if(aRoot == bRoot) return;
		
		parents[bRoot] = aRoot;
		return;
		
		
		
	}
	
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		StringBuilder sb = new StringBuilder();
		int T = Integer.parseInt(br.readLine());
		
		for(int test_case = 1; test_case <= T; test_case++) {
			st = new StringTokenizer(br.readLine());
			N = Integer.parseInt(st.nextToken());	// 집합의 개수
			M = Integer.parseInt(st.nextToken());	// 입력으로 주어지는 연산의 개수
			

			
			make();
			sb.append("#").append(test_case).append(" ");
			for(int i = 0; i < M; i++) {
				st = new StringTokenizer(br.readLine());
				int order = Integer.parseInt(st.nextToken());
				int a = Integer.parseInt(st.nextToken());
				int b = Integer.parseInt(st.nextToken());
				
				
				if(order == 0) {
					union(a, b);
				}else {
					int aRoot = findSet(a);
					int bRoot = findSet(b);
					
					if(aRoot == bRoot) {
						sb.append(1);
					}else {
						sb.append(0);
					}
				}
				
				
				
			}
			sb.append("\n");
			
			
			
			
		}
		System.out.print(sb);
		
	}

}
