package hw.p260202;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;


public class p12891 {
	static int S;
	static int P;
	static int[] acgt;
	
	//검사 배열에 추가
	static void add(char a, int[] arr) {
		switch(a) {
		case 'A' :
			arr[0]++;
			break;
		case 'C' :
			arr[1]++;
			break;
		case 'G' :
			arr[2]++;
			break;
		case 'T' : 
			arr[3]++;
			break;
		}
	}
	
	//검사 배열에서 삭제
	static void rm(char a, int[] arr) {
		switch(a) {
		case 'A' :
			arr[0]--;
			break;
		case 'C' :
			arr[1]--;
			break;
		case 'G' :
			arr[2]--;
			break;
		case 'T' : 
			arr[3]--;
			break;
		}
	}
	
	
	
	static int pwChecker(String pwLine) {
		int answer = 0;
		int[] pwcheck = new int[4];		//검사용 배열
		
		int pl = 0; 
		int pr = P - 1;
		
		//슬라이딩 윈도우 
		//첫번째 데이터 입력
		for(int i = pl; i <= pr; i++) {
			add(pwLine.charAt(i), pwcheck);
		}
		
		//첫번째 데이터 검사 + 두번쨰~마지막 데이터 입력, 검사
		while(true) {
			boolean check = true;
			for(int i = 0; i < 4; i++) {
				if(pwcheck[i] < acgt[i]) {
					check = false;
					break;
				}
			}
			
			if(check == true) answer++;
			if(++pr >= S) break;
			
			add(pwLine.charAt(pr), pwcheck);
			
			rm(pwLine.charAt(pl++),pwcheck);
			
			
		}
		
		
		return answer;
	}
	
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		S = Integer.parseInt(st.nextToken());	//문자열의 길이
		P = Integer.parseInt(st.nextToken());	//비밀번호로 사용할 문자열의 길이
		
		acgt = new int[4];
		
		
		
		String pwLine = br.readLine();
		
		st = new StringTokenizer(br.readLine());
		for(int i = 0; i < 4; i++) {
			acgt[i] = Integer.parseInt(st.nextToken());
		}
		
		System.out.println(pwChecker(pwLine));
		
		
		
	}
}
