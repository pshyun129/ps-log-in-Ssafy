package hw.p260209;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class p10973 {
	static int N;
	static int[] input;
	static boolean check;
	
	static void npr() {	
		
	    int i = N - 1;
	    while (i > 0 && input[i - 1] <= input[i]) --i;
	    if (i == 0) return; // 이전 순열 없음 (이미 가장 작은 순열)

	    int j = N - 1;
	    while (input[j] >= input[i - 1]) --j;

	    swap(i - 1, j);

	    int k = N - 1;
	    while (i < k) swap(i++, k--);
		
		check = true;
	}
	
	static void swap(int a, int b) {	//a, b 두 인덱스의 해당하는 수를 교환
		int temp = input[a];
		input[a] = input[b];
		input[b] = temp;
	}
	
	
	
	
	
	public static void main(String[] args) throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		N = Integer.parseInt(br.readLine());
		input = new int[N];
		check = false;
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		for(int i = 0; i < N; i++) {
			input[i] = Integer.parseInt(st.nextToken());
		}
		
		StringBuilder sb = new StringBuilder();
		check = false;
		npr();
		if(!check) {
			System.out.print(-1);
			return;
		}else {
			for(int i = 0; i < N; i++) {
				sb.append(input[i]).append(" ");
			}
		}
		System.out.println(sb);
		
		
	}

}
