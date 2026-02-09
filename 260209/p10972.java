package hw.p260209;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class p10972 {
	static int N;
	static int[] input;
	static boolean check;
	
	static void np() {	//현재 순열 기반으로 다음 단계 순열 생성 : 가능하면 true, 불가능하면(가장 큰 순열이면) false
		// 1.꼭대기(i) 찾기 ==> i-1위치인 교환위치 찾기
		int i = N - 1;
		while (i > 0 && input[i - 1] >= input[i]) --i;
		
		// 2. 꼭대기 체크 ==> i - 1 교환 위치 없는지 체크 : 가장 큰 순열인지 체크
		if (i == 0) return;
		
		
		//3. i - 1 교환위치값보다 한단계 큰 수 뒤쪽부터 찾기
		int j = N - 1;
		while(input[i-1] >= input[j]) --j;
		
		// 4. i - 1 위치값과 j위치값 교환
		swap(i-1, j);
		
		// 5. 꼭대기부터 맨 뒤까지 가장 작은 수로 만듦(오름차순 정렬)
		int k = N-1;
		while(i < k) {
			swap(i++, k--);
		}
		
		check = true;
	}
	
	static void swap(int a, int b) {	//a, b 두 인덱스의 해당하는 수를 교환
		int temp = input[a];
		input[a] = input[b];
		input[b] = temp;
	}
	
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		
		N = Integer.parseInt(br.readLine());
		input = new int[N];

		st = new StringTokenizer(br.readLine());
		for(int i = 0; i < N; i++) {
			input[i] = Integer.parseInt(st.nextToken());
		}
		
		StringBuilder sb = new StringBuilder();
		
		check = false;
		np();
		// i-1교환 위치가 없으면
		if(!check) {
			System.out.println(-1);
			return;
		}
		// np가 작동했으면
		if(check) {
			for(int i = 0; i < N; i++) {
				sb.append(input[i]).append(" ");
			}
			
		}
		
		System.out.print(sb);
		
		
		
	}

}
