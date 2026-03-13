package hw.p260313;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

/*
 * 일단 그래프를 만들고
 * 다익스트라를 여우 버전, 늑대 버전으로 만듬
 * 
 * 1번 노드를 제외하고 각 노드별로 다익스트라를 돌림
 * 여우가 먼저 도착하면 카운트
 */
public class p16118 {
	static int N, M;
	static List<Vertex>[] list;
	static double[][] wolfDist;
	static double[] foxDist;
	
	
	static class Vertex implements Comparable<Vertex>{
		int no;
		double weight;
		boolean run; // 직전에 뛰었다면 true, 걸었다면 false;
		public Vertex(int no, double weight, boolean run) {
			super();
			this.no = no;
			this.weight = weight;
			this.run = run;
		}
		@Override
		public int compareTo(Vertex o) {
			return Double.compare(this.weight, o.weight);
		}
		
	}
	
	
	// 여우가 end까지 가는 최소 시간
	static void fox() {
		PriorityQueue<Vertex> pq = new PriorityQueue<>();
		
		// dist 배열 생성 및 초기화
		foxDist = new double[N+1];
		
		for(int i = 1; i <= N; i++) {
			foxDist[i] = Double.MAX_VALUE;
		}
		
		pq.offer(new Vertex(1, 0, false));
		foxDist[1] = 0;
		
		
		while(!pq.isEmpty()) {
			
			Vertex p = pq.poll();
			
			if(p.weight > foxDist[p.no]) continue;
			
//			if(p.no == end)return p.weight;
			
			for(Vertex i : list[p.no]) {
				double nWeight = p.weight + i.weight;
				
				if(nWeight < foxDist[i.no]) {
					foxDist[i.no] = nWeight;
					pq.offer(new Vertex(i.no, nWeight, false));
				}	
			}	
		}
		return;
	}
	
	
	
	// 늑대가 end까지 가는 최소 시간
	static void wolf() {
		PriorityQueue<Vertex> pq = new PriorityQueue<>();
		
		// dist 배열 생성 및 초기화
		wolfDist = new double[N+1][2];	// 0은 걸을때, 1은 뛸때
		
		for(int i = 1; i <= N; i++) {
			for(int j = 0; j < 2; j++) {
				wolfDist[i][j] = Double.MAX_VALUE;
			}
			
		}
		
		pq.offer(new Vertex(1, 0, false));
		wolfDist[1][0] = 0;
//		wolfDist[1][1] = 0;
		
		while(!pq.isEmpty()) {
			
			Vertex p = pq.poll();
			
			if(p.weight > wolfDist[p.no][(p.run)? 1 : 0])continue;
			
//			if(p.no == end) return p.weight;
			
			for(Vertex i : list[p.no]) {
				if(p.run) {
					double nWeight = p.weight + 2*i.weight;
					if(nWeight < wolfDist[i.no][0]) {
						wolfDist[i.no][0] = nWeight;
						pq.offer(new Vertex(i.no, nWeight, false));
					}
				}else {
					double nWeight = p.weight + i.weight/2;
					if(nWeight < wolfDist[i.no][1]) {
						wolfDist[i.no][1] = nWeight;
						pq.offer(new Vertex(i.no, nWeight, true));
					}
				}
				
				
			}
			
		}
		
		
		return;
	}
	
	
	
	static int getAnswer() {
		int count = 0;
		
		fox();
		wolf();
		for(int i = 2; i <= N; i++) {
			// i 는 도착지점, 시작지점은 1로 고정
			// 여우가 늑대보다 빠르다면 count++
			if(foxDist[i] < Math.min(wolfDist[i][0], wolfDist[i][1])) {
//				System.out.println(i);
				count++;
			}
			
		}

		
		
		
		
		return count;
	}
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		N = Integer.parseInt(st.nextToken());	// 나무 그루터기의 개수(노드)
		M = Integer.parseInt(st.nextToken());	// 오솔길의 개수(간선)
		
		list = new ArrayList[N+1];
		
		for(int i = 1; i <= N; i++) {
			list[i] = new ArrayList<>();
		}
		
		
		// 그래프 생성
		for(int i = 0; i < M; i++) {
			st = new StringTokenizer(br.readLine());
			int a = Integer.parseInt(st.nextToken());
			int b = Integer.parseInt(st.nextToken());
			int weight = Integer.parseInt(st.nextToken());
			
			list[a].add(new Vertex(b, weight, false));
			list[b].add(new Vertex(a, weight, false));
		}
		
		
		
		System.out.print(getAnswer());
		
		
	}
	
}
