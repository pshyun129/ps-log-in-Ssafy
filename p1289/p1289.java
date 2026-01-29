package stack;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Stack;

public class p1289 {
	public static void main(String[] args) throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int T = Integer.parseInt(br.readLine());
		
		for(int test_case = 1; test_case <=T; test_case++) {
			String s = br.readLine();
			Stack<Integer> stack = new Stack<>();
			stack.push(0);
			
			for(int i = 0; i < s.length(); i++) {
				if(s.charAt(i)-'0' != stack.peek()){
					stack.push(s.charAt(i)-'0');
				}
			}
			
			System.out.printf("#%d %d\n", test_case, stack.size()-1);
			
			
		}
		
		
		
	}
}
