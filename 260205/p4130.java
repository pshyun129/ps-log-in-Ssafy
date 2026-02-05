package hw.p260205;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.StringTokenizer;

public class p4130 {
	static int[][] arr;
	static int[] basePoint;

	
	
	static void makeMove(int magNum, int direction) {
	
		int[] directions = new int[4];
		directions[magNum] = direction;//회전 명령 반영 예정
		int d = direction;
		
		//오른쪽 검사
		for(int i = magNum; i < 3; i++) {
			if(arr[i][(basePoint[i]+2)%8] == arr[i+1][(basePoint[i+1]+6)%8]) {
	
				break;
			}else {
				directions[i+1] = (d == 1)? -1 : 1;
				d = directions[i+1];
			}
		}
		
		
		//왼쪽 검사
		d = direction;
		for(int i = magNum; i >0; i--) {
			if(arr[i][(basePoint[i]+6)%8] == arr[i-1][(basePoint[i-1]+2)%8]) {
				break;
			}else {
				directions[i-1] = (d == 1)? -1 : 1;
				d = directions[i-1];
			}
			
			
		}
		
		// 전체 회전 반영
		for(int i = 0; i < 4; i++) {
			if(directions[i] == 1) {	//시계 방향으로 돌았을 때 베이스포인트는 뒤로간다
				
				basePoint[i] = (basePoint[i] == 0)? 7 : basePoint[i]-1;

			}else if(directions[i] == -1) {		//반시계방향으로 돌았을 때 베이스 포인트는 앞으로 간다
				basePoint[i] = (basePoint[i] == 7)? 0 : basePoint[i]+1;

			}
		}
	}
	
	static int getScore() {
		int score = 0;
		if(arr[0][basePoint[0]] == 1) score += 1;
		if(arr[1][basePoint[1]] == 1) score += 2;
		if(arr[2][basePoint[2]] == 1) score += 4;
		if(arr[3][basePoint[3]] == 1) score += 8;
		
		
		return score;
	}
	
	
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		
		int T = Integer.parseInt(br.readLine());
		
		for(int test_case = 1; test_case <=T; test_case++) {
			int K = Integer.parseInt(br.readLine());
			
			arr = new int[4][8];	//자석 배열
			basePoint = new int[4];	//화살표
			
			//N : 0, S : 1
			for(int i = 0; i < 4; i++) {
				st = new StringTokenizer(br.readLine());
				for(int j = 0; j < 8; j++) {
					arr[i][j] = Integer.parseInt(st.nextToken());
				}
			}
			
			for(int i = 0; i < K; i++) {
				st = new StringTokenizer(br.readLine());
				int magNum = Integer.parseInt(st.nextToken()) - 1;	//배열이 0based이므로 1 빼줌
				int direction = Integer.parseInt(st.nextToken());
				
				makeMove(magNum, direction);
			}
			
			System.out.printf("#%d %d\n", test_case, getScore());
			
			
			
			
			
		}
		
		
	}
}
