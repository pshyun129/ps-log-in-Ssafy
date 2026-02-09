package hw.p260206;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;



public class p11723 {
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		
		int M = Integer.parseInt(br.readLine());
		StringBuilder sb = new StringBuilder();
		int S = 0;	//공집합
		int x = 0;	//읽을 수
		
		for(int i = 0; i < M; i++) {
			st = new StringTokenizer(br.readLine());
			String s1 = st.nextToken();
			if(s1.equals("add")) {
				x = Integer.parseInt(st.nextToken());
				S = S | (1 << x-1);		//1을 x위치에 밀고 or연산
				
				
			}else if (s1.equals("check")) {
				x = Integer.parseInt(st.nextToken());
				
				if((S & (1 << x - 1)) == 0) {		//1을 x위치에 밀고 and연산 했을 때 값이 0이면 없다, 1이면 있다.
					sb.append(0).append("\n");
				}else {
					sb.append(1).append("\n");
				}
			}else if(s1.equals("remove")) {
				x = Integer.parseInt(st.nextToken());
				S = S & (~(1 << x-1));		//1을 x위치로 밀고 전부 뒤집은 다음 and연산
				
			}else if(s1.equals("toggle")) {
				x = Integer.parseInt(st.nextToken());
				S = S ^ (1 << x-1);		//1을 x위치로 밀고 xor연산
				
				
			}else if(s1.equals("all")) {
				S = Integer.MAX_VALUE;
			}else if (s1.equals("empty")) {
				S = 0;
			}
			
			
		}
		System.out.print(sb);
		
		
		
	}

}
