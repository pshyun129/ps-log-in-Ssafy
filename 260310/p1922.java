package hw.p260310;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class p1922 {
	static int N, M;
	static int[] parents;
	
	static class Edge implements Comparable<Edge>{
		int com1;
		int com2;
		int money;
		
		public Edge(int com1, int com2, int money) {
			this.com1 = com1;
			this.com2 = com2;
			this.money = money;
		}

		@Override
		public int compareTo(Edge o) {
			// TODO Auto-generated method stub
			return Integer.compare(this.money, o.money);
		}
	}
	
	
	
	static void makeSet() {
		parents = new int[N];
		for(int i = 0; i < N; i++) {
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
		
		if(aRoot == bRoot) return false;
		
		parents[aRoot] += parents[bRoot];
		parents[bRoot] = aRoot;
		return true;
		
	}
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		
		N = Integer.parseInt(br.readLine());
		M = Integer.parseInt(br.readLine());
		
		Edge[] edgeList = new Edge[M];
		
		for(int i = 0; i < M; i++) {
			st = new StringTokenizer(br.readLine());
			int com1 = Integer.parseInt(st.nextToken()) - 1;
			int com2 = Integer.parseInt(st.nextToken()) - 1;
			int money = Integer.parseInt(st.nextToken());
			
			edgeList[i] = new Edge(com1, com2, money);
			
		}
		
		Arrays.sort(edgeList);
		makeSet();
		
		
		int result = 0;
		int count = 0;
		for(int i = 0; i < M; i++) {
			if(union(edgeList[i].com1, edgeList[i].com2)) {
				count++;
				result += edgeList[i].money;
				if(count == N-1)break;
			}
		}
		
		
		System.out.print(result);
		
		
	}

}
