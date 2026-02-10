package hw.p260210;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;



public class p1767{
	static int N;
	static boolean[][] visited;
	static int[] x;
	static int[] y;
	static boolean[] ac;
	static int max;
	static int min;

	
	static void dfs(int cnt, int lineSum, int choose) {
		if(cnt == x.length) {
			
			if(choose > max) {
				max = choose;
				min = lineSum;
			}else if(choose == max) {
				if(lineSum < min) {
					min = lineSum;
				}
			}

			return;
		}

		
		if (ac[cnt]) {
			dfs(cnt+1, lineSum, choose);	//만약 already connected 상태라면 선택 안하고 다음 코어 탐색
		}else {
			dfs(cnt+1, lineSum, choose);	//선택을 안한 경우
			
			int count = 0;
			offer : for(int d = 0; d < 4; d++) {	//상 하 좌 우
				switch(d) {
					case 0:	//상, 상하좌우 다 구조는 같음
						for(int i = x[cnt] - 1; i >=0; i--) {	//전선을 놓을 방향에(상) 코어가 있거나 전선이 있다면 해당 방향 탐색 종료
							if(visited[i][y[cnt]]) {
								continue offer;
							}
						}
						count = 0;
						for(int i = x[cnt] - 1; i >=0; i--) {	//해당 방향으로 전선 놓기(전선이 놓아질 부분 visited반영)
							visited[i][y[cnt]] = true;
							count++;
						}
						dfs(cnt+1, lineSum+count, choose +1);	//전선을 놓고 재귀
						for(int i = x[cnt] - 1; i >=0; i--) {	//다음 결과에 영향 안주게 원복
							visited[i][y[cnt]] = false;

						}
						
						break;
					case 1:	//하
						for(int i = x[cnt] + 1; i < N; i++) {
							if(visited[i][y[cnt]]) {
								continue offer;
							}
						}
						count = 0;
						for(int i = x[cnt] + 1; i < N; i++) {
							visited[i][y[cnt]] = true;
							count++;
						}
						dfs(cnt+1, lineSum+count, choose +1);
						for(int i = x[cnt] + 1; i < N; i++) {
							visited[i][y[cnt]] = false;

						}
						
						break;
					case 2:	//좌
						for(int i = y[cnt] - 1; i >=0; i--) {
							if(visited[x[cnt]][i]) {
								continue offer;
							}
						}
						count = 0;
						for(int i = y[cnt] - 1; i >=0; i--) {
							visited[x[cnt]][i] = true;
							count++;
						}
						dfs(cnt+1, lineSum+count, choose +1);
						for(int i = y[cnt] - 1; i >=0; i--) {
							visited[x[cnt]][i] = false;

						}
						
						break;
					case 3:	//우
						for(int i = y[cnt] + 1; i < N; i++) {
							if(visited[x[cnt]][i]) {
								continue offer;
							}
						}
						count = 0;
						for(int i = y[cnt] + 1; i < N; i++) {
							visited[x[cnt]][i] = true;
							count++;
						}
						dfs(cnt+1, lineSum+count, choose +1);
						for(int i = y[cnt] + 1; i < N; i++) {
							visited[x[cnt]][i] = false;

						}
						
						break;
				}
			}
		}
	}
	
	
	
	public static void main(String[] args) throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		
		int T = Integer.parseInt(br.readLine());
		
		for(int tc = 1; tc <= T; tc++) {
			N = Integer.parseInt(br.readLine());
			
			visited = new boolean[N][N];	// 방문체크
			x = new int[12];	// 코어의 행 위치
			y = new int[12];	// 코어의 열 위치
			ac = new boolean[12];	// 코어가 already connected인가?
			
			
			int idx = 0;	// 코어의 개수
			for(int i = 0; i < N; i++) {
				st = new StringTokenizer(br.readLine());
				for(int j = 0; j < N; j++) {
					int a = Integer.parseInt(st.nextToken());
					if(a == 1) {
						if(i == 0 || j == 0 || i == N-1|| j == N-1) {
							x[idx] = i;
							y[idx] = j;
							ac[idx] = true;
							visited[i][j] = true;
							idx++;
						}else {
							x[idx] = i;
							y[idx] = j;
							ac[idx] = false;
							visited[i][j] = true;
							idx++;
						}
					}
					
				}
			}
			x = Arrays.copyOf(x, idx);
			y = Arrays.copyOf(y, idx);
			ac = Arrays.copyOf(ac, idx);
			min = Integer.MAX_VALUE;
			max = 0;
			dfs(0, 0, 0);

			
			System.out.printf("#%d %d\n",tc, min);

			
		}
	}
}
