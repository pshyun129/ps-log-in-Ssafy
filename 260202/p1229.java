package hw.p260202;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class p1229 {
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		
		
		for(int test_case = 1; test_case <= 10; test_case++) {
			
			int N = Integer.parseInt(br.readLine());	//원본 암호문의 길이
			
			
			List<Integer> list = new ArrayList<>();		//암호문 담을 배열
			
			
			st = new StringTokenizer(br.readLine()); 
			for(int i = 0; i < N; i++) {
				list.add(Integer.parseInt(st.nextToken()));
			}
			
			int commandCount = Integer.parseInt(br.readLine());		//명령어 개수
			st = new StringTokenizer(br.readLine());
			
			for(int i = 0; i < commandCount; i++) {
				char a = st.nextToken().charAt(0);
				
				int x = Integer.parseInt(st.nextToken());	//앞에서 부터 x의 위치 바로 다음에	//0 based이니까 -1해줘야 하는데 다음 위치라 +1해줘야함, 즉 그대로
				int y = Integer.parseInt(st.nextToken());	//y개의 숫자를 삽입한다.
				
				for(int j = 0; j < y; j++) {
					if(a == 'I') {
						list.add(x++, Integer.parseInt(st.nextToken()));
					}else if(a == 'D') {
						list.remove(x);
					}
						
				}
			}
			
			
			StringBuilder sb = new StringBuilder();
			
			sb.append("#").append(test_case).append(" ");
			for(int i = 0; i < 10; i++) {
				sb.append(list.get(i)).append(" ");
			}
			
			System.out.println(sb);
					
		}
	}
}
