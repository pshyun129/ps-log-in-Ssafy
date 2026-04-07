package hw.p260406;
/*
 * 계단은 2개 고정이니까
 * 사람좌표 배열을 만들어서 각 게단별로 배정을 해주는 느낌으로 가보면 어떨까
 * 사람이 최대 10명이니까
 * 전부다 돌려보고 가지치기 하는 느낌?
 * 
 * 계단이 선택된다면 들어가는 순서는 별로 안중요한듯?
 * 
 * 부분집합을 구함
 * 부분집합 기준으로 계단에 들어갈 사람을 선정
 * 시뮬 돌려봄
 * 최솟값 최신화?
 * 
 * 
 * 계단별 시간을 구하려면
 * 일단 
 * 
 */



import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

public class p2383 {
	static int N;
	static int[][] arr;
	static List<Point> people;	// 사람 위치 배열
	static Point st1, st2;	// 계단 위치
	static boolean[] choice; 
	static int min;
	
	
	
	static class Point{
		int x;
		int y;
		public Point(int x, int y) {
			super();
			this.x = x;
			this.y = y;
		}
	}
    // 한 계단에 배정된 사람들의 종료 시간 계산
    static int calcStairTime(List<Integer> arrive, int stairLen) {
        if (arrive.size() == 0) return 0;

        Collections.sort(arrive);

        int[] finish = new int[arrive.size()];

        for (int i = 0; i < arrive.size(); i++) {
            int startTime = arrive.get(i);

            // 동시에 3명까지만 가능
            // 4번째 사람부터는 자기보다 3명 앞선 사람이 끝나야 들어갈 수 있음
            if (i >= 3) {
                startTime = Math.max(startTime, finish[i - 3]);
            }

            finish[i] = startTime + stairLen;
        }

        return finish[arrive.size() - 1];
    }

    static int getTime() {
        List<Integer> stair1 = new ArrayList<>();
        List<Integer> stair2 = new ArrayList<>();

        for (int i = 0; i < people.size(); i++) {
            Point p = people.get(i);

            if (choice[i]) {
                int dist = Math.abs(p.x - st1.x) + Math.abs(p.y - st1.y);
                stair1.add(dist + 1); // 도착 후 1분 뒤 계단 진입
            } else {
                int dist = Math.abs(p.x - st2.x) + Math.abs(p.y - st2.y);
                stair2.add(dist + 1);
            }
        }

        int t1 = calcStairTime(stair1, arr[st1.x][st1.y]);
        int t2 = calcStairTime(stair2, arr[st2.x][st2.y]);

        return Math.max(t1, t2);
    }
	
//	static int getTime() {
//		int a = 0; 	// 1번 계단
//		
//		int b = 0;	// 2번 계단
//		
//		int aCount = 0;
//		
//		for(int i = 0; i < choice.length; i++) {
//			if(choice[i]) {
//				a += Math.abs(people.get(i).x - st1.x) + Math.abs(people.get(i).y - st1.y);
//				aCount++;
//			}else {
//				b += Math.abs(people.get(i).x - st2.x) + Math.abs(people.get(i).y - st2.y);
//			}
//		}
//		
//		int bCount = choice.length - aCount;
//		
//		if(aCount%3 != 0) {
//			a+= arr[st1.x][st1.y]*((aCount/3)+1);
//		}else {
//			a+= arr[st1.x][st1.y]*(aCount/3);
//		}
//		
//		if(bCount%3 != 0) {
//			b+= arr[st2.x][st2.y]*((bCount/3)+1);
//		}else {
//			b+= arr[st2.x][st2.y]*(bCount/3);
//		}
//		
//		
//		
//		return Math.max(a, b);
//		
//	}
//	
	
	
	static void dfs(int cnt) {
		// 종료 조건
		if(cnt == people.size()) {
			// 시간 계산 하고
			int result = getTime();
			
			// 최솟값 갱신 한후
			min = Math.min(result, min);
			
			// 종료
			return;
		}
		
		
		
		
		// 1번 계단을 선택할 경우
		choice[cnt] = true;
		dfs(cnt+1);
		
		// 1번 계단을 선택하지 않을 경우
		choice[cnt] = false;
		dfs(cnt+1);
		
		
	}
	
	
	
	
	public static void main(String[] args) throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		StringBuilder sb = new StringBuilder();
		int T = Integer.parseInt(br.readLine());
		
		for(int test_case = 1; test_case <= T; test_case++) {
			
			N = Integer.parseInt(br.readLine());
			
			arr = new int[N][N];
			
			people = new ArrayList<>();
			
			
			boolean ck = false;
			for(int i = 0; i < N; i++) {
				st = new StringTokenizer(br.readLine());
				for(int j = 0; j < N; j++) {
					arr[i][j] = Integer.parseInt(st.nextToken());
					if(arr[i][j] == 1) {
						people.add(new Point(i, j));
					}else if(arr[i][j] != 0) {
						if(!ck) {
							st1 = new Point(i, j);
							ck = true;
						}else {
							st2 = new Point(i, j);
						}	
					}
				}
			}
			
			min = Integer.MAX_VALUE;
			choice = new boolean[people.size()];
			dfs(0);
			
			sb.append("#").append(test_case).append(" ").append(min).append("\n");
			
		}
		System.out.println(sb);
		
		
		
	}
}
