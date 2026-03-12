package hw.p260312;

// 갯수 별로 한변에 들어가는 글자 개수가 달라짐

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

public class p5658 {
	static int N,K;
	static List<Character> list;
	static List<Integer> number;
	
	
	
	
	static void move() {
		char a = list.get(N-1);
		list.remove(N-1);
		list.add(0, a);
	}
	
	static void addNumber() {
//		System.out.println(list.size());
		int idx = 0;
		offer : for(int i = 0; i < 4; i++) {
			
			String s = "";
			
			// 한변의 16진수 숫자를 구함
			for(int j = 0; j < N/4; j++) {
				char a = list.get(idx++);
				s += a;
			}
//			System.out.println(s);
			// 만든 숫자를 10진수로 변환
			int num = Integer.parseInt(s, 16);
			
			// 만약 중복된 숫자가 있다면 return 
			for(int k = 0; k < number.size(); k++) {
				if(number.get(k) == num) continue offer;
			}
			
			
			// number 에 추가
			number.add(num);
			
		}
	}
	
	
	
	static int getNumber() {
		
		for(int i = 0; i < N/4; i++) {
			// 현재 상태에서 4개의 숫자를 number 에 추가하고
			addNumber();
			
			// 회전
			move();
		}
		
		// 정렬
		Collections.sort(number, Collections.reverseOrder());

//		System.out.println(number.size());
		
		// k번째 인덱스를 리턴
		return number.get(K-1);
	}
	
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		StringBuilder sb = new StringBuilder();
		
		int T = Integer.parseInt(br.readLine());
		
		for(int test_case = 1; test_case <= T; test_case++) {
			st = new StringTokenizer(br.readLine());
			N = Integer.parseInt(st.nextToken());
			K = Integer.parseInt(st.nextToken());
			
			String s = br.readLine();
			
			list = new ArrayList<>();
			number = new ArrayList<>();
			
			
			
			// 리스트에 한 글자 별로 삽입
			for(int i = 0; i < s.length(); i++) {
				list.add(s.charAt(i));
			}
			
			

			
			sb.append("#").append(test_case).append(" ").append(getNumber()).append("\n");
		}
		System.out.println(sb);
		
		
		
		
	}
	
}
