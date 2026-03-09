package hw.p260309;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class p7465 {
	static int N, M;
	static int[] parents;

	
	// make-set
	static void make2() {
		parents = new int[N+1];
		
		parents[0] = -1;
		
		for(int i = 1; i <= N; i++) {
			parents[i] = i;
		}
	}
	
	
	// find-set
	static int find(int a ) {
		if(parents[a] == a) return a;
		return parents[a] = find(parents[a]);
	}
	
	
	// 유니온
	static void union(int a, int b) {
		int aRoot = find(a);
		int bRoot = find(b);
		
		if(aRoot == bRoot) return;
		parents[bRoot] = aRoot;
		
		return;
	}
	
	
	// 갯수 세기
//	static int findAnswer() {
//		boolean[] check = new boolean[N+1];
//		
//		int cnt = 0;
//		for(int i = 1; i <= N; i++) {
//			if(!check[parents[i]]) {
//				check[parents[i]] = true;
//				cnt++;
//			}
//
//		}
//		return cnt;
//	}
	
	static int findAnswerVer2() {
		
		int cnt = 0;
		for(int i = 1; i <= N; i++) {
			if(i == parents[i]) {
				cnt++;
			}
		}
		
		
		return cnt;
		
	}
	
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		StringBuilder sb = new StringBuilder();
		int T = Integer.parseInt(br.readLine());
		
		
		
		for(int test_case = 1; test_case <= T; test_case++) {
			
			st = new StringTokenizer(br.readLine());
			N = Integer.parseInt(st.nextToken());	// 사람 번호
			M = Integer.parseInt(st.nextToken());	// 관계 수
			
			// 배열 생성
			make2();
			
			// 관계별 유니온 처리
			for(int i = 0; i < M; i++) {
				st = new StringTokenizer(br.readLine());
				union(Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken()));
//				System.out.println(Arrays.toString(parents));
			}
			
			
			// 유니온 처리 이후 이어지는 관계 반영
//			for(int i = 1; i <= N; i++) {
//				parents[i] = find(i);
//			}
			
			// 배열의 다른 숫자 갯수 세기
			int answer = findAnswerVer2();
			sb.append("#").append(test_case).append(" ").append(answer).append("\n");
			
			
			
			
		}
		System.out.print(sb);
		
	}

}
