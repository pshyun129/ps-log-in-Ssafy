package hw.p260206;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class p2961 {
	static int[][] arr;
	static int N;
	static int min;
	
	
	
	static void dfs(int cnt, int picNo, int sSum, int wSum) {
		// 종료 조건
		if(cnt == N) {
			if(picNo == N) return;		//아무것도 선택하지 않은 경우는 리턴
			if(Math.abs(sSum - wSum) <= min) {
				min = Math.abs(sSum - wSum);
			}
			return;
			
		}
		
		
		
		//재료 선택
		dfs(cnt+1,picNo, sSum*arr[0][cnt], wSum + arr[1][cnt]);
		
		//재료 선택 안함
		dfs(cnt+1, picNo+1, sSum, wSum);
		
		
	}
	
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		
		N = Integer.parseInt(br.readLine());
		arr = new int[2][N];	//0행 신맛, 1행 쓴맛
		
		for(int i = 0; i < N; i++) {
			st = new StringTokenizer(br.readLine());
			
			arr[0][i] = Integer.parseInt(st.nextToken());
			arr[1][i] = Integer.parseInt(st.nextToken());
		}
		min = Integer.MAX_VALUE;
		
		dfs(0, 0, 1, 0);
		
		System.out.println(min);
		
	}

}
