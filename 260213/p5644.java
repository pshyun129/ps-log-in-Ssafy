package hw.p260213;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;



public class p5644 {
	static int M, A;
	static int[] aMove;	//a가 이동할 방향
	static int[] bMove;	//b가 이동할 방향
	static int[][] bc;	//각 bc의 정보 모음 좌표, C, P
	static String[][] arr;	// bc가 영향을 주는 범위를 표시해둔 정답 배열
	static int[] dx = {0, -1, 0, 1, 0};
	static int[] dy = {0, 0, 1, 0, -1};
	static int sum, a1, a2, b1, b2;
	
	// 정답 배열 만들기
	static void makeArr() {
		// 배열 초기화
		for (int r=0;r<10;r++) {
			for (int c=0;c<10;c++) {
				arr[r][c] = "";
			}
		}

	
		// bc별로 멘헤튼 거리값 배열에 입력해두기
		for(int i = 1; i <= A; i++) {
			int x = bc[i][0];
			int y = bc[i][1];
			int c = bc[i][2];
			
			
			for(int j = 0; j < 10; j++) {
				for(int k = 0; k < 10; k++) {
					if(Math.abs(x-j) +Math.abs(y-k) <= c) {
						// 거리안에 들어오면 bc번호를 배열에 적어둠. 겹치는 경우 뒤에 추가 
						//ex) bc1과 bc2가 둘다 적용되는 곳이라면 "12", bc1만 적용되는 곳이라면 "1"
						arr[j][k] += i+"";
					}
				}
				
			}
			
		}
		
	}
	
	static void check() {	//현재 위치에서 최적의 충전량을 찾고 sum에 더함
		String a = arr[a1][a2];
		String b = arr[b1][b2];
		
		// 아무것도 아니라면
		if(a.length() == 0 && b.length() == 0) return;
		
		// a만 범위에 들어왔다면
		if(a.length() != 0 && b.length() == 0) {
			int max = 0;
			for(int i = 0; i < a.length(); i++) {
				max = Math.max(max, bc[a.charAt(i)-'0'][3]);
			}
			sum += max;
			return;
		}
		
		// b만 범위에 들어왔다면
		if(b.length() != 0 && a.length() == 0) {
			int max = 0;
			for(int i = 0; i < b.length(); i++) {
				max = Math.max(max, bc[b.charAt(i)-'0'][3]);
			}
			sum += max;
			return;
		}
		
		// a, b 둘다 범위에 들어왔고 둘다 하나의 bc로만 충전이 가능한 상태라면
		if(a.length() == 1 && b.length() == 1) {
			if(a.equals(b)) {
				sum += bc[Integer.parseInt(a)][3];
			}else {
				sum += bc[Integer.parseInt(a)][3];
				sum += bc[Integer.parseInt(b)][3];
			}
			return;
		}
		
		// a는 여러개의 bc로 충전이 가능한 상태이고 b는 하나의 bc로만 충전이 가능한 상태라면
		if(a.length() > 1 && b.length() == 1) {
			int max = 0;
			for(int i = 0; i < a.length(); i++) {
				if(a.charAt(i) == b.charAt(0)) {
					max = Math.max(max, bc[Integer.parseInt(b)][3]);
				}else {
					max = Math.max(max, bc[a.charAt(i)-'0'][3] + bc[Integer.parseInt(b)][3]);
				}
			}
			sum += max;
			return;
		}
		
		
		// b는 여러개의 bc로 충전이 가능한 상태이고 a는 하나의 bc로만 충전이 가능한 상태라면
		if(a.length() == 1 && b.length() > 1) {
			int max = 0;
			for(int i = 0; i < b.length(); i++) {
				if(b.charAt(i) == a.charAt(0)) {
					max = Math.max(max, bc[Integer.parseInt(a)][3]);
				}else {
					max = Math.max(max, bc[b.charAt(i)-'0'][3] + bc[Integer.parseInt(a)][3]);
				}
			}
			sum += max;
			return;
		}
		
		// a, b 모두 여러개의 bc로 충전이 가능한 상태라면
		if(a.length() > 1 && b.length() > 1) {
			int max = 0;
			for(int i = 0; i < a.length(); i++) {
				for(int j = 0; j < b.length(); j++) {
					if(a.charAt(i) == b.charAt(j)) {
						max = Math.max(max, bc[a.charAt(i) - '0'][3]);
					}else {
						max = Math.max(max, bc[a.charAt(i)-'0'][3] + bc[b.charAt(j)-'0'][3]);
					}
				}
				
			}
			sum += max;
			return;
		}
		
	}
	
	
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		
		int T = Integer.parseInt(br.readLine());
		
		for(int test_case = 1; test_case <= T; test_case++) {
			st = new StringTokenizer(br.readLine());
			M = Integer.parseInt(st.nextToken());	//총 이동시간
			A = Integer.parseInt(st.nextToken());	//BC의 개수
			
			aMove = new int[M];
			bMove = new int[M];
			bc = new int[A+1][4];	//0 : 행, 1 : 열, 2 : C, 3 = P
			arr = new String[10][10];
			a1 = 0;
			a2 = 0;
			b1 = 9; 
			b2 = 9;
			sum = 0;
			
			// a가 움직일 방향 기록
			st = new StringTokenizer(br.readLine());
			for(int i = 0; i < M; i++) {
				aMove[i] = Integer.parseInt(st.nextToken());
			}
			
			// b가 움직일 방향 기록
			st = new StringTokenizer(br.readLine());
			for(int i = 0; i < M; i++) {
				bMove[i] = Integer.parseInt(st.nextToken());
			}
			
			
			// bc의 위치, C, P 기록, 위치가 행렬 반대임
			for(int i = 1; i <= A; i++) {
				st = new StringTokenizer(br.readLine());
				bc[i][1] = Integer.parseInt(st.nextToken())-1;
				bc[i][0] = Integer.parseInt(st.nextToken())-1;
				bc[i][2] = Integer.parseInt(st.nextToken());
				bc[i][3] = Integer.parseInt(st.nextToken());
				
			}
			
			// 정답 배열 생성
			makeArr();
			
			// 시작위치 충전 여부 판단 후 반영
			check();
			for(int i = 0; i < M; i++) {
				// 이동
				a1 += dx[aMove[i]];
				a2 += dy[aMove[i]];
				b1 += dx[bMove[i]];
				b2 += dy[bMove[i]];
				
				// 이동한 위치의 충전여부 판단 후 반영
				check();
				
			}
			
			System.out.printf("#%d %d\n", test_case, sum);
			
		}
		
		
		
	}

}
