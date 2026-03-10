package hw.p260310;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class p15686 {
	static int N, M;
	static int[][] arr;
	static List<int[]> house, chicken;
	static int[] result;
	static int min;
	
	
	static void dfs(int cnt, int idx) {
		if(cnt == M) {
			// 그때의 result값을 기준으로 최솟값을 구하고
			int thismin = getMinimum();
			
			
			// 최솟값과 min 최신화 후
			min = Math.min(min, thismin);
			
			// 종료
			return;
		}
		
		
		for(int i = idx; i < chicken.size(); i++) {
			result[cnt] = i;
			dfs(cnt+1, i+1);
			
			
		}
		
		
	}
	
	
	// 집별로 각각 치킨집과의 거리를 비교, 최솟값의 합을 return
	static int getMinimum() {
		int minimum = 0;
		
		for(int i = 0; i < house.size(); i++) {
			int[] housePoint = house.get(i);
			int thismin = Integer.MAX_VALUE;
			for(int j = 0; j < M; j++) {
				int[] chickenPoint = chicken.get(result[j]);
				thismin = Math.min(thismin, (Math.abs(chickenPoint[0] - housePoint[0])+Math.abs(chickenPoint[1] - housePoint[1])));
			}
			minimum += thismin;
		}
		
		return minimum;
		
	}
	
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		N = Integer.parseInt(st.nextToken());	// 배열 크기
		M = Integer.parseInt(st.nextToken());	// 살아남을 치킨집 수
		
//		arr = new int[N][N];
		
		house = new ArrayList<>();
		chicken = new ArrayList<>();
		
		result = new int[M];
		int cCount = 0;
		for(int i = 0; i < N; i++) {
			st = new StringTokenizer(br.readLine());
			for(int j = 0; j < N; j++) {
				int a = Integer.parseInt(st.nextToken());
				if(a == 1) {
					house.add(new int[] {i, j});
					
				}else if(a == 2) {
					chicken.add(new int[] {i, j});
				}
			}
		}
		
		min = Integer.MAX_VALUE;
		
		dfs(0, 0);
		
		System.out.println(min);
		
	}
	
}
