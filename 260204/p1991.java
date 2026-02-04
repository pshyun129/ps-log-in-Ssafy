package hw.p260204;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class p1991 {
	static int N;
	static int[][] arr;
	static String s1;
	static String s2;
	static String s3;
	
	
	//전위 순회
	static void dfsPreOrder(int idx) {
		//종료 조건
		if(idx == -1) return;
		//배열이 비어있지 않다면 s1에 값을 추가
		
		s1 = s1 + (char)(idx+'A') ;
		
		
		//dfs
		dfsPreOrder(arr[idx][0]);
		dfsPreOrder(arr[idx][1]);
		
	}
	
	//중위 순회
	static void dfsByInOrder(int idx) {
		//종료 조건
		if(idx == -1) return;
		
		dfsByInOrder(arr[idx][0]);
		//배열이 비어있지 않다면 s1에 값을 추가
		
		s2 = s2 + (char)(idx + 'A');
		
		//dfs
		dfsByInOrder(arr[idx][1]);
	}
	
	//후위 순회
	static void dfsByPostOrder(int idx) {
		//종료 조건
		if(idx == -1) return;
		
		//dfs
		dfsByPostOrder(arr[idx][0]);
		dfsByPostOrder(arr[idx][1]);
		
		//배열이 비어있지 않다면 s1에 값을 추가
		
		s3 = s3 + (char)(idx+'A');
	}
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		
		N = Integer.parseInt(br.readLine());
		
		arr = new int[26][2];
		

		for(int i = 0; i < N; i++) {
			st = new StringTokenizer(br.readLine());
			int parents = st.nextToken().charAt(0) - 'A';
			char child1 = st.nextToken().charAt(0);
			char child2 = st.nextToken().charAt(0);
				

			if (child1 != '.') arr[parents][0] = child1 -'A';
			else if (child1 == '.') arr[parents][0] = -1;
			if (child2 != '.') arr[parents][1] = child2 -'A';
			else if (child2 == '.') arr[parents][1] = -1;
		}
		s1 = "";
		s2 = "";
		s3 = "";
		dfsPreOrder(0);
		dfsByInOrder(0);
		dfsByPostOrder(0);
		
		System.out.println(s1);
		System.out.println(s2);
		System.out.println(s3);
		
	}

}
