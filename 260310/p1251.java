package hw.p260310;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

public class p1251 {
	
	static int N;
	static double E;
	static int[] parents;
	
	
	static class Edge implements Comparable<Edge>{
		int island1;
		int island2;
		long dist;
		
		public Edge(int island1, int island2, long dist) {
			this.island1 = island1;
			this.island2 = island2;
			this.dist = dist;
		}

		@Override
		public int compareTo(Edge o) {
			// TODO Auto-generated method stub
			return Long.compare(this.dist, o.dist);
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
		StringBuilder sb = new StringBuilder();
		
		int T = Integer.parseInt(br.readLine());
		for(int test_case = 1; test_case <= T; test_case++) {
			
			N = Integer.parseInt(br.readLine());
			
			int[] arrx = new int[N];
			int[] arry = new int[N];
			
			
			st = new StringTokenizer(br.readLine());
			for(int i = 0; i < N; i++) {
				arrx[i] = Integer.parseInt(st.nextToken());
			}
			
			st = new StringTokenizer(br.readLine());
			for(int i = 0; i < N; i++) {
				arry[i] = Integer.parseInt(st.nextToken());
			}
			
			E = Double.parseDouble(br.readLine());
			
			
			
			
			//Edge[] edgeList = new Edge[N/2*(N-1)];
			
			List<Edge> edgeList = new ArrayList<>();
			
			
			
			for(int i = 0; i < N - 1; i++) {
				for(int j = i+1; j < N; j++) {
					long dx = (long) arrx[i] - arrx[j];
					long dy = (long) arry[i] - arry[j];
					edgeList.add(new Edge(i, j, dx * dx + dy * dy));
					
//					edgeList.add(new Edge(i, j, (long)((arrx[i] - arrx[j])*(arrx[i] - arrx[j])) + (long)((arry[i] -arry[j])*(arry[i] - arry[j]))));
					
				}
			}
			
			Collections.sort(edgeList);
			
			makeSet();
			int count = 0;
			double result = 0;
			for(int i = 0; i < edgeList.size(); i++) {
				if(union(edgeList.get(i).island1, edgeList.get(i).island2)) {
					count++;
					result += E*edgeList.get(i).dist;
					if(count == N - 1) break;
				}
			}
			
			sb.append("#").append(test_case).append(" ").append(Math.round(result)).append("\n");
			
		}
		
		System.out.print(sb);
		
		
	}

}
