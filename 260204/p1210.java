package hw.p260204;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;



public class p1210 {
	static int[][] arr;
	
	
	
	static class Point{
		int x; //행
		int y; //열
		public Point(int x, int y) {
			this.x = x;
			this.y = y;
		}
		
		
	}
	
	
	static Point findStartPoint(Point end) {

		int x = end.x;
	    int y = end.y;

	    while (x > 0) { // 0행에 도착할 때까지
	        // 1. 왼쪽 확인
	        if (y - 1 >= 0 && arr[x][y - 1] == 1) {
	            while (y - 1 >= 0 && arr[x][y - 1] == 1) {
	                y--; // 왼쪽 끝까지 이동
	            }
	        }
	        // 2. 오른쪽 확인 (왼쪽 길이 없을 때만)
	        else if (y + 1 < 100 && arr[x][y + 1] == 1) {
	            while (y + 1 < 100 && arr[x][y + 1] == 1) {
	                y++; // 오른쪽 끝까지 이동
	            }
	        }
	        
	        // 3. 좌/우 이동이 끝나면 무조건 위로 한 칸
	        x--;
	    }
	    return new Point(x, y);
	}
	
	
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		
		for(int test_case = 1; test_case <= 10; test_case++) {
			int T = Integer.parseInt(br.readLine());
			
			arr = new int[100][100];
			
			Point end = new Point(0,0);
			for(int i = 0; i < 100; i++) {
				st = new StringTokenizer(br.readLine());
				for(int j = 0; j < 100; j++) {
					arr[i][j] = Integer.parseInt(st.nextToken());
					if(arr[i][j] == 2) {
						end.x = i;
						end.y = j;
					}
				}
			}
			
			Point result = findStartPoint(end);
			
			System.out.printf("#%d %d\n", test_case, result.y);
			
			
			
			
			
			
		}
		
		
	}

}
