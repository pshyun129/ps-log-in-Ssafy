package hw.p260202;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class p12847 {
	static int m;
	static int n;
	static Long[] arr;
	
	public static long findMaxMoney() {
		
		int pl = 0;
		int pr = m-1;
		long sum = 0L;
		
		//초기값 설정
		for(int i = pl; i <= pr; i++) {
			sum += arr[i];
		}
		
		long max = sum;
		
		//슬라이딩 윈도우 
		while(pr < n-1) {
			
			sum = sum + arr[++pr] - arr[pl++];
			if (sum > max) max = sum;
		}
		
		
		
		return max;
	}
	
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		n = Integer.parseInt(st.nextToken());	//배열 크기
		m = Integer.parseInt(st.nextToken());	//일할 수 있는 날
		
		arr = new Long[n];
		
		st = new StringTokenizer(br.readLine());
		for(int i = 0; i < n; i++) {
			arr[i] = Long.parseLong(st.nextToken());
		}
		
		System.out.println(findMaxMoney());
		
		
		
	}

}
