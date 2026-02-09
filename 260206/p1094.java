package hw.p260206;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class p1094 {
	public static void main(String[] args) throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int X = Integer.parseInt(br.readLine());
		System.out.print(Integer.bitCount(X));
		//결국 64cm고정이고 반씩 나눈다는 문제 조건에 따르면 X가 몇이든 각 단계별로 1개씩만 선택되게 되어있다
		//즉 X를 2진수로 표현했을 때의 1의 개수가 문제의 정답이다
		
		
	}
}
