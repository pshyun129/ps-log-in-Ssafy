package hw.p260211;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class p1183 {
	static int[] ca;
	static int[] ca2 = {500, 100, 50, 10, 5, 1};
	
	static void makeMin(int a) {
		for(int i = 0; i < 6; i++) {
	        int b = Math.min(a / ca2[i], ca[i]); // 있는 만큼만
	        ca[i] -= b;
	        a -= b * ca2[i];
	        if (a == 0) return;
	    }
	}
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		
		int W = Integer.parseInt(br.readLine());
		
		ca = new int[6];
		
		st = new StringTokenizer(br.readLine());
		for(int i = 0; i < 6; i++) {
			ca[i] = Integer.parseInt(st.nextToken());
		}
		
		int sum = 500*ca[0] + 100*ca[1] + 50*ca[2] + 10*ca[3] + 5*ca[4] + 1*ca[5];
		
		int a = sum - W;
		
		makeMin(a);
		
		int count = 0;
		for(int i = 0; i < 6; i++) {
			count += ca[i];
		}
		
		System.out.println(count);
		for(int i = 0; i < 6; i++) {
			System.out.print(ca[i] + " ");
		}
		
		
		
		
	}

}
