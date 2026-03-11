package hw.p260311;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Stack;
import java.util.StringTokenizer;

public class p2382 {
	static int N, M, K;
	static Stack<Integer>[][] stack;
	static int[][] arr;		// 인덱스별로 => 0 : 세로위치(행), 1 : 가로위치(열), 2 : 미생물 수, 3 : 이동방향
	static int[] dx = {-1, 1, 0, 0};	// 상 하 좌 우
	static int[] dy = {0, 0, -1, 1};
	
	
	// 이동, 새로운 스택을 매번 안만들어 주면 이동 중간에 꼬일 수도 있음
	static void move() {
//		stack = new Stack[N][N];
//		
//		for(int i = 0; i < N; i++) {
//			for(int j = 0; j < N; j++) {
//				stack[i][j] = new Stack<>();
//			}
//		}
		for (int i = 0; i < N; i++) {
		    for (int j = 0; j < N; j++) {
		        stack[i][j].clear();
		    }
		}
		
		for(int i = 0; i < K; i++) {
			if(arr[i][0] == -1)continue;	// 죽었다
			arr[i][0] += dx[arr[i][3] - 1];
			arr[i][1] += dy[arr[i][3] - 1];
			stack[arr[i][0]][arr[i][1]].push(i);
		}
	}
	
	// 겹치는게 있는지 검사, stack의 크기가 1보다 크면 여러개가 겹쳐있다는 것
	static void check() {
		for(int i = 0; i < N; i++) {
			for(int j = 0; j < N; j++) {
				if(stack[i][j].size() <= 1)continue;
				// 내부에 있는 요소들을 비교해보고 가장 큰 값에 결과를 반영하여 stack에 푸시
				add(i, j);
			}
		}
	}
	
	// 스택 내부에서 최대 미생물 수를 가진 
	static void add(int i, int j) {
		int a = stack[i][j].pop();
		int microsum = arr[a][2];
		
		while(!stack[i][j].isEmpty()) {
			int b = stack[i][j].pop();
			if (arr[b][0] == -1) continue;
			if(arr[a][2] > arr[b][2]) {
				microsum += arr[b][2];
				for(int l = 0; l < 4; l++) {
					arr[b][l] = -1;
				}
			}else {
				int tmp = a;
				a = b;
				b = tmp;
				microsum += arr[a][2];
				for(int l = 0; l < 4; l++) {
					arr[b][l] = -1;
				}
			}
		}
		
		arr[a][2] = microsum;
		stack[i][j].push(a);
		
	}
	
	static void sideCheck() {
		for(int i = 0; i < K; i++) {
			if(arr[i][0] == 0 || arr[i][1] == 0 || arr[i][0] == N-1 || arr[i][1] == N-1) {
				arr[i][2] /= 2;
				// 0인 군집 죽이기
				if(arr[i][2] == 0) {
				    for(int l = 0; l < 4; l++) {
//				    	stack[arr[i][0]][arr[i][1]].pop();
				    	arr[i][l] = -1;
				    }
				    continue;
				}
				if(arr[i][3] == 1 || arr[i][3] == 3) {
					arr[i][3]++;
				}else arr[i][3]--;

			}
		}
	}
	
	
	static void simul() {
//		sideCheck();
		for(int i = 0; i < M; i++) {
			// 이동 시키고
			move();
			
			// 가장자리 칸에 있다면 미생물수 반으로 줄이고 이동방향 반대로
			sideCheck();
			
			// 겹치는게 있는지 검사후 결과 반영
			check();
			

			
		}	
	}
	
	static int getAnswer() {
		int ans = 0;
		
		for(int i = 0; i < K; i++) {
			if(arr[i][0] == -1)continue;
			ans += arr[i][2];
		}
		
		
		return ans;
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
			K = Integer.parseInt(st.nextToken());
			
			stack = new Stack[N][N];
			
			for(int i = 0; i < N; i++) {
				for(int j = 0; j < N; j++) {
					stack[i][j] = new Stack<>();
				}
			}
			
			arr = new int[K][4];
			for(int i = 0; i < K; i++) {
				st = new StringTokenizer(br.readLine());
				
				arr[i][0] = Integer.parseInt(st.nextToken());
				arr[i][1] = Integer.parseInt(st.nextToken());
				arr[i][2] = Integer.parseInt(st.nextToken());
				arr[i][3] = Integer.parseInt(st.nextToken());
				stack[arr[i][0]][arr[i][1]].push(i);	// 미생물 군집을 맵에 반영
			}
			
			simul();
			int result = getAnswer();

			sb.append("#").append(test_case).append(" ").append(result).append("\n");
			
			
		}
		
		System.out.print(sb);
		
		
		
	}

}
