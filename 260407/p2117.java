package hw.p260407;

/*
 * 집의 위치를 저장해서 배열을 만들고
 * 멘헤튼 거리를 활용해서 집이 마름모 범위 내에 있는지 판별
 * 집과 중심점 사이의 거리가 K보다 작다면(거리니까 1빼야함) 집이 제공하는 비용 
 * 
 * 
 * 
 * 
 * 
 */





import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class p2117 {
	static int N, M;
	static int[][] arr;
	static List<Point> home;
	
	
	static class Point{
		int x;
		int y;
		
		public Point(int x, int y) {
			super();
			this.x = x;
			this.y = y;
		}
		
	}
	
	
	static int kSimul(int i, int j) {
		int max = 0;
		for(int k = 1; k <= N+2; k++) {
			int cost = k*k+(k-1)*(k-1);
			int revenue = 0;
			int count = 0;
			
			for(int a = 0; a < home.size(); a++) {
				int length = Math.abs(home.get(a).x - i) + Math.abs(home.get(a).y -j);
				if(k > length) {
					count++;
					revenue+=M;
				}
				
			}
			
			if((revenue - cost) >= 0) {
				max = Math.max(max, count);
			}
			
		}
		
		return max;
	}
	
	
	static int simul() {
		int max = 0;
		
		for(int i = 0; i < N; i++) {
			for(int j = 0; j < N; j++) {
				// k가 1~N까지 돌려봄
				int a = kSimul(i, j);
				
				max = Math.max(max, a);
				
				
				
				
			}
		}
		
		
		
		return max;
	}
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		StringBuilder sb = new StringBuilder();
		
		int T = Integer.parseInt(br.readLine());
		for(int test_case = 1; test_case <= T; test_case++) {
			st = new StringTokenizer(br.readLine());
			
			N = Integer.parseInt(st.nextToken());
			
			M = Integer.parseInt(st.nextToken());
			
			arr = new int[N][N];
			
			home = new ArrayList<>();
			
			
			for(int i = 0; i < N; i++) {
				st = new StringTokenizer(br.readLine());
				
				for(int j = 0; j < N; j++) {
					arr[i][j] = Integer.parseInt(st.nextToken());
					if(arr[i][j] == 1) {
						home.add(new Point(i, j));
					}
				}
				
			}
			
			sb.append("#").append(test_case).append(" ").append(simul()).append("\n");
		}
		
		System.out.print(sb);
		
	}

}
