package hw.p260309;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class p15683 {
	static int N, M;
//	static int[][] arr;			// 0 : 빈칸, 1~5 : cctv, 6 : 벽, -1 : cctv가 감시할 수 있는 공간
	static List<int []> list;
	static int min;
	
	
	static void makeArr(int x, int y, int d, int c, int[][] arr2) {
		
		if(d == 0) {	// 상
			for(int i = x-1; i >= 0; i--) {
				if(arr2[i][y] == 6 ) break;
				if(!(arr2[i][y] == 0 ||arr2[i][y] == -1)) {
					continue;
				}
				arr2[i][y] = c;
			}
		}else if(d == 1) {	// 좌
			for(int i = y-1; i >= 0; i--) {
				if(arr2[x][i] == 6) break;
				if(!(arr2[x][i] == 0 || arr2[x][i] == -1)) {
					continue;
				}
				arr2[x][i] = c;
			}
			
			
		}else if(d == 2) {	// 하
			for(int i = x+1; i < N; i++) {
				if(arr2[i][y] == 6) break;
				if(!(arr2[i][y] == 0 || arr2[i][y] == -1)) {
					continue;
				}
				arr2[i][y] = c;
			}
			
		}else if(d == 3) {	// 우
			for(int i = y+1; i < M; i++) {
				if(arr2[x][i] == 6)break;
				if(!(arr2[x][i] == 0 || arr2[x][i] == -1)) {
					continue;
				}
				arr2[x][i] = c;
			}
			
		}
		
	}
	
	
	static int getM(int[][] arr) {
		int answer = 0;
		for(int i = 0; i < N; i++) {
			for(int j = 0; j < M; j++) {
				if(arr[i][j] == 0)answer++;
			}
		}
		
		
		return answer;
	}
	
	
	static void copy(int[][] a, int[][] b){
		for(int i = 0; i < N; i++) {
			for(int j = 0; j < M; j++) {
				b[i][j] = a[i][j];
			}
		}
		
		
	}
	
	
	static void dfs(int cnt, int[][] nArr) {
		
		// 종료 조건
		if(cnt == list.size()) {
			// -1의 갯수를 세고
			int count = getM(nArr);
			
			// 최댓값 갱신
			min = Math.min(min, count);
			
			return;
		}
		
		
		
		
		int[] point = list.get(cnt);
		
		int a = nArr[point[0]][point[1]];
		
		switch(a) {
			case 1:
				for(int d = 0; d < 4; d++) {
					int[][] arr2 = new int[N][M];
					copy(nArr, arr2);
					makeArr(point[0], point[1], d, -1, arr2);
					dfs(cnt+1, arr2);
				}
				
				break;
			case 2:
				for(int d = 0; d < 2; d++) {
					int[][] arr2 = new int[N][M];
					copy(nArr, arr2);
					makeArr(point[0], point[1], d, -1, arr2);
					makeArr(point[0], point[1], d+2, -1, arr2);
					dfs(cnt+1, arr2);

				}
				
				break;
			case 3:
				for(int d = 0; d < 4; d++) {
					int[][] arr2 = new int[N][M];
					copy(nArr, arr2);
					makeArr(point[0], point[1], d, -1, arr2);
					int d1 = (d + 1) % 4;
					makeArr(point[0], point[1], d1, -1, arr2);
					dfs(cnt+1, arr2);

				}
				
				break;
			case 4:
				for(int d = 0; d < 4; d++) {
					int[][] arr2 = new int[N][M];
					copy(nArr, arr2);
					int d1 = (d+1)%4;
					int d2 = (d+2)%4;
					makeArr(point[0], point[1], d, -1, arr2);
					makeArr(point[0], point[1], d1, -1, arr2);
					makeArr(point[0], point[1], d2, -1, arr2);
					dfs(cnt+1, arr2);

					
				}
				
				break;
			case 5:
				int[][] arr2 = new int[N][M];
				copy(nArr, arr2);
				makeArr(point[0], point[1], 1, -1, arr2);
				makeArr(point[0], point[1], 2, -1, arr2);
				makeArr(point[0], point[1], 3, -1, arr2);
				makeArr(point[0], point[1], 0, -1, arr2);
				dfs(cnt+1, arr2);
				
				break;
		}
		
	}
	
	
	
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		N = Integer.parseInt(st.nextToken());	// 행
		M = Integer.parseInt(st.nextToken());	// 열
		
		int[][] arr = new int[N][M];
		list = new ArrayList<>();
		
		for(int i = 0; i < N; i++) {
			st = new StringTokenizer(br.readLine());
			
			for(int j = 0; j < M; j++) {
				arr[i][j] = Integer.parseInt(st.nextToken());
				if(arr[i][j] >=1 && arr[i][j] <= 5) {
					list.add(new int[] {i, j});
				}
			}
		}
		
		min = Integer.MAX_VALUE;
		
		dfs(0, arr);
		
		System.out.print(min);
		
		
	}
}
