package hw.p260203;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;



public class p29700 {
	static int N;
	static int M;
	static int K;
	static int[][] arr;
	
	static int findMovieReserve() {
		int answer = 0;
		
		//완탐 버전 400ms
/*		
		for(int i = 0; i < N; i++) {
			for(int j = 0; j < M; j++) {
			
				//arr[i][j]를 기준으로 1이 있는지 탐색
				boolean check = true;			
				for(int k = j; k < j+K; k++) {
					if(k >= M || arr[i][k] == 1) {
						check = false;
						break;
					}
				}
				if (check) answer++;	
			}
		}
*/		
		

		//슬라이딩 윈도우 방식 300ms
		
		//인덱스 접근 에러 방지 -> M보다 K가 크면 아래 방식에서는 pr값 때문에 인덱스 접근 에러 발생할 수 있다.
		if (M < K) {
	        return 0;
	    }
		
		
		for(int i = 0; i < N; i ++) {
			int pl = 0; 
			int pr = K-1;
			
			int sum = 0;
			for(int j = pl; j <= K-1; j++) {	// 첫번째 경우
				sum+= arr[i][j];
			}
			if(sum ==  0) answer++;
			
			while(pr < M-1) {					//2~마지막 경우
				sum += arr[i][++pr];
				sum -= arr[i][pl++];
				
				if(sum == 0) answer++;

			}
		}
		return answer;
	}
	
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		N = Integer.parseInt(st.nextToken());	//세로줄
		M = Integer.parseInt(st.nextToken());	//가로줄
		K = Integer.parseInt(st.nextToken());	//동아리원의 수
		
		arr = new int[N][M];
		
		for(int i = 0; i < N; i++) {
			String s = br.readLine();
			for(int j  = 0; j < M; j++) {
				arr[i][j] = s.charAt(j) - '0';
			}
			
		}
		
		System.out.println(findMovieReserve());
		
	}

}
