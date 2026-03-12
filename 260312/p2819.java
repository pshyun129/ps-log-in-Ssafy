package hw.p260312;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

public class p2819 {
	static int[][] arr;
//	static List<Integer> result;
	static int[] dx = {-1, 1, 0, 0};
	static int[] dy = {0, 0, -1, 1};
	static boolean[][] visited;
	static int[] number;
	static Set<Integer> hashSet;
	
	
	static void check() {
		
		String s = "";
		
		for(int i = 0; i < 7; i++) {
			s += number[i] + "";
		}
		int a = Integer.parseInt(s);

		
//		// 겹치는게 있다면 종료
//		for(int i = 0; i < result.size(); i++) {
//			if(result.get(i) == a)return false;
//		}
//		
//		// 없다면 result 리스트에 추가
//		result.add(a);
		
		
		hashSet.add(a);
		
	}
	
	
	
	static void dfs(int cnt, int x, int y) {
		// 7개를 선택하면 종료
		if(cnt == 7) {
			// 배열을 숫자로 바꾸고 hashSet에 추가
			check();
			
			// 종료
			return;
		}
		
		
		
		for(int d = 0; d < 4; d++) {
			int nx = x + dx[d];
			int ny = y + dy[d];
			
			if(nx < 0 || nx >= 4 || ny < 0 || ny >= 4)continue;

			number[cnt] = arr[nx][ny];
			dfs(cnt+1, nx, ny);

			number[cnt] = 0;
		}
	}
	
	
	static int getCount() {
		
		for(int i = 0; i < 4; i++) {
			for(int j = 0; j < 4; j++) {
				
//				visited = new boolean[4][4];
				number = new int[7];
				number[0] = arr[i][j];
				dfs(1, i, j);
			}
		}
		
		return hashSet.size();
		
	}
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		StringBuilder sb = new StringBuilder();
		
		int T = Integer.parseInt(br.readLine());
		

		for(int test_case = 1; test_case <= T; test_case++) {
			
			arr = new int[4][4];
			
			// arr만들기

			for(int i = 0; i <4; i++) {
				st = new StringTokenizer(br.readLine());
				for(int j = 0; j < 4; j++) {
					arr[i][j] = Integer.parseInt(st.nextToken());
				}
			}
			
//			result = new ArrayList<>();
			hashSet = new HashSet<>();
			
			
			sb.append("#").append(test_case).append(" ").append(getCount()).append("\n");
		}
		System.out.println(sb);
		
		
	}
}
