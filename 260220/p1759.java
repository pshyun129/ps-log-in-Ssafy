package hw.p260220;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class p1759 {
	static int L, C;
	static char[] arr;
	static char[] result;
	static StringBuilder sb = new StringBuilder();
	static char[] gather = {'a', 'e', 'i', 'o', 'u'};
	
	
	static boolean check() {
		// 한개 이상의 모음이 있는가
		boolean ck1 = false;
		of1 : for(int i = 0; i < L; i++) {
			for(int j = 0; j < 5; j++) {
				if(result[i] == gather[j]) {
					ck1 = true;
					break of1;
				}
			}
		}
		
		if(!ck1) return false;
		
		
		// 두개 이상의 자음이 있는가
		int cnt = 0;
		for(int i = 0; i < L; i++) {
			boolean ck2 = false;
			for(int j = 0; j < 5; j++) {
				if(result[i] == gather[j]) {
					ck2 = true;
					break;
				}
			}
			if(!ck2) {
				cnt++;
			}
			if(cnt >= 2) {
				return true;
			}
			
		}
		
		
		return false;
	}
	
	static void dfs(int cnt, int choice, int resultIdx) {
		if(choice >= L) {
			// 만족하는지 검사해보고
			if(choice != L)return;
			
			if(check()) {
				for(int i = 0; i < L; i++) {
					sb.append(result[i]);
				}
				sb.append("\n");
			}
			// sb에 담은 후 return
			
			
			return;
		}
		
		
		// 선택한 개수가 비밀번호 자릿수보다 많으면 return
		if(cnt == C) return;
			
		
		// 선택할 경우
		result[resultIdx] = arr[cnt];
		dfs(cnt + 1, choice + 1, resultIdx +1);
		
		
		// 선택 안할 경우
		//result[resultIdx] = '\u0000';
		dfs(cnt+1, choice, resultIdx);
	}
	
	
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		L = Integer.parseInt(st.nextToken());
		C = Integer.parseInt(st.nextToken());
		
		arr = new char[C];
		result = new char[L];
		
		st = new StringTokenizer(br.readLine());
		
		for(int i = 0; i < C; i++) {
			arr[i] = st.nextToken().charAt(0);
		}
		
		Arrays.sort(arr);
		
		dfs(0, 0, 0);
		
		System.out.println(sb);
		
		
	}
}
