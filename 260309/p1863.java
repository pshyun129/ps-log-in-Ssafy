package hw.p260309;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class p1863 {
	static int N, M;
	static int[] parents;
	
	
	static void makeSet() {
		parents = new int[N+1];
		for(int i = 1; i <= N; i++) {
			parents[i] = -1;
		}
	}
	
	
	static int findSet(int a) {
		if(parents[a] < 0) return a;
		return parents[a] = findSet(parents[a]);
	}
	
	static boolean union(int a, int b) {
		int aRoot = findSet(a);
		int bRoot = findSet(b);
		
		if(aRoot == bRoot)return false;
		
		parents[aRoot] += parents[bRoot];
		parents[bRoot] = aRoot;
		return true;
	}
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		N = Integer.parseInt(st.nextToken());	// 학생 수
		M = Integer.parseInt(st.nextToken());	// 간선의 개수
		
		makeSet();
		int count = N;
		for(int i = 0; i < M; i++) {
			st = new StringTokenizer(br.readLine());
			if(union(Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken()))) {
				count--;
			}
		}
		
		System.out.println(count);
		
		
		
	}
}
