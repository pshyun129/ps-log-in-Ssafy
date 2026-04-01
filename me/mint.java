package hw.me;
/*
 * 규칙
 * 1. 아침
 * 	- 모든 학생이 신앙심을 1씩 얻음
 * 
 * 2. 점심
 * 인접한 학생들과 신봉 음식이 완전히 같은 경우에만 그룹 생성
 * 신앙심이 가장 큰 사람, 동일하면 행값이 작은 사람(위에 있는 사람), 동일하면 열값이 작은 사람(왼쪽) -> 대표자
 * 
 * 대표자를 제외한 그룹원은 신앙심을 1씩 대표자에게 넘김
 * 
 * 3. 저녁
 * 그룹의 대표자가 신앙을 전파함
 * 
 * 전파 순서 : 단일 -> 이중 -> 삼중
 * 같은 그룹 내에서는 신앙심이 높은 순, 동일하면 행값이 작은사람, 동일하면 열 값이 작은 사람
 * 
 * 전파자는 자신의 신앙심중 1만 남기고 나머지를 전파에 사ㅏ용함
 * 전파 방향은 자신의 신앙심을 4로 나눈 나머지에 따라 결정
 * 전파 방향으로 이동하면서 전파 시도
 * 
 * 전파자와 신봉 음식이 완전히 같은 경우, 전파를 하지 않고 그냥 지나감
 * 
 * 
 * 
 * 
 * 신앙심의 종류를 관리하는 believe 배열과
 * 신앙심의 크기를 관리하는 size 배열로 관리
 * 
 * 
 * 
 */



import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Queue;
import java.util.StringTokenizer;





public class mint {
	static int N, T;
	static Believe[][] believes;
	static int[][] size;
	static StringBuilder sb = new StringBuilder();
	static int[] dx = {-1, 1, 0, 0};
	static int[] dy = {0, 0, -1, 1};
	static List<int[]> list;
	static List<int[]> list2;
	static List<int[]> list3;
	
	
	
	static class Believe{
		boolean[] faith;	// 0 : 민트, 1 : 초코, 2 : 우유
		boolean shield;
		
		
		public Believe(boolean[] faith, boolean shield) {
			super();
			this.faith = faith;
			this.shield = shield;
		}
		
		
		
	}
	
	// 아침 시간
	static void morning() {
		for(int i = 0; i < N; i++) {
			for(int j = 0; j < N; j++) {
				size[i][j]++;
			}
		}
	}
	
	// 점심 시간
	static void lunch() {
		boolean[][] visited = new boolean[N][N];
		list = new ArrayList<>();
		list2 = new ArrayList<>();
		list3 = new ArrayList<>();
		
		for(int i = 0; i < N; i++) {
			for(int j = 0; j < N; j++) {
				if(!visited[i][j]) {
					visited[i][j] = true;
					bfs(i, j, visited);
					
					
				}
				
				
			}
		}
	}
	
	
	static void bfs(int i, int j, boolean[][] visited) {
		
		Queue<int[]> q = new ArrayDeque<>();
		int[] max = {N, N};
		int maxSize = 0;
		
		q.offer(new int[] {i, j});
		
		boolean check = false;
		
		while(!q.isEmpty()) {
			
			int[] a = q.poll();
			

			if(maxSize < size[a[0]][a[1]]) {
				max = a;
				maxSize = size[a[0]][a[1]];
			}else if(maxSize == size[a[0]][a[1]]) {
				if(max[0] == a[0]) {
					if(max[1] > a[1] ) {
						max = a;
						maxSize = size[a[0]][a[1]];
					}
				}else if(max[0] > a[0] ) {
					max = a;
					maxSize = size[a[0]][a[1]];
				}
					
					
			}

			
			
			for(int d = 0; d < 4; d++) {
				int nx = a[0] + dx[d];
				int ny = a[1] + dy[d];
				
				if(nx < 0 || nx >= N || ny < 0 || ny >= N || visited[nx][ny])continue;
				if(!(believes[nx][ny].faith[0] == believes[a[0]][a[1]].faith[0]) || !(believes[nx][ny].faith[1] == believes[a[0]][a[1]].faith[1]) || !(believes[nx][ny].faith[2] == believes[a[0]][a[1]].faith[2])) {
					continue;
				}
				visited[nx][ny] = true;
				
				q.offer(new int[] {nx, ny});
			}
			
			
			
		}
		
		if(believes[max[0]][max[1]].faith[0] && believes[max[0]][max[1]].faith[1] && believes[max[0]][max[1]].faith[2]) {
		    list3.add(max);
		}else if(believes[max[0]][max[1]].faith[0] && believes[max[0]][max[1]].faith[1]){
		    list2.add(max);
		}else if(believes[max[0]][max[1]].faith[0] && believes[max[0]][max[1]].faith[2]) {
			list2.add(max);
		}else if(believes[max[0]][max[1]].faith[1] && believes[max[0]][max[1]].faith[2]) {
			list2.add(max);
		}else {
			list.add(max);
		}	
		
		boolean[][] visited2 = new boolean[N][N];
		q.offer(max);
		int count = 0;
		
		visited2[max[0]][max[1]] = true;
		
		while(!q.isEmpty()) {
			int[] b = q.poll();
			
			for(int d = 0; d < 4; d++) {
				
				int nx = b[0] + dx[d];
				int ny = b[1] + dy[d];
				
				if(nx < 0 || nx >= N || ny < 0 || ny >= N || visited2[nx][ny])continue;
				if(!(believes[nx][ny].faith[0] == believes[b[0]][b[1]].faith[0]) || !(believes[nx][ny].faith[1] == believes[b[0]][b[1]].faith[1]) || !(believes[nx][ny].faith[2] == believes[b[0]][b[1]].faith[2])) {
					continue;
				}
				visited2[nx][ny] = true;
				
				q.offer(new int[] {nx, ny});
				count++;
				size[nx][ny]--;
			}
			
			
			
		}
		size[max[0]][max[1]] += count;
		
	}
	
	// 저녁 시간
	static void evening() {
		
		// 정렬
		Collections.sort(list, (o1, o2) -> {
			if(size[o1[0]][o1[1]] == size[o2[0]][o2[1]]) {
				if(o1[0] == o2[0] ) {
					return Integer.compare(o1[1], o2[1]);
				}
				
				return Integer.compare(o1[0], o2[0]);
			}
			return Integer.compare(size[o2[0]][o2[1]], size[o1[0]][o1[1]]);
		});
		
		Collections.sort(list2, (o1, o2) -> {
			if(size[o1[0]][o1[1]] == size[o2[0]][o2[1]]) {
				if(o1[0] == o2[0] ) {
					return Integer.compare(o1[1], o2[1]);
				}
				
				return Integer.compare(o1[0], o2[0]);
			}
			return Integer.compare(size[o2[0]][o2[1]], size[o1[0]][o1[1]]);
		});
		
		Collections.sort(list3, (o1, o2) -> {
			if(size[o1[0]][o1[1]] == size[o2[0]][o2[1]]) {
				if(o1[0] == o2[0] ) {
					return Integer.compare(o1[1], o2[1]);
				}
				
				return Integer.compare(o1[0], o2[0]);
			}
			return Integer.compare(size[o2[0]][o2[1]], size[o1[0]][o1[1]]);
		});
		
		
		// 전파
		wjsvk(list);
		wjsvk(list2);
		wjsvk(list3);
		
		
	}
	
	static void copyArr(boolean[] a, boolean[] b) {		// a 값을 복사해서 b 에 입력

		for(int i = 0; i < a.length; i++) {
			b[i] = a[i];
		}
		
	}
	
	static boolean ck(int[] a, int nx, int ny) {
		for(int j = 0; j < 3; j++) {
			if(!(believes[a[0]][a[1]].faith[j] == believes[nx][ny].faith[j])) {
				return false;
			}
		}
		
		return true;
	}
	
	static void wjsvk(List<int[]> list) {
		
		for(int i = 0; i < list.size(); i++) {
			int[] a = list.get(i);
			
			// 방어상태 검사
			if(believes[a[0]][a[1]].shield)continue;
			
			// 간절함
			int x = size[a[0]][a[1]] - 1;
			
			// 방향
			int d = size[a[0]][a[1]] % 4;
			
			int nx = a[0];
			int ny = a[1];
			
			while(true) {
				nx += dx[d];
				ny += dy[d];
				
				// 격자 밖으로 나가면 멈춤
				if(nx < 0 || nx >= N || ny < 0 || ny >= N)break;
				
				// 이동한 칸이 같은 신봉자라면
				if(ck(a, nx, ny)) continue;
				
				
				
//				// 만약 이번턴에 변환된 사람이라면?
//				if(believes[nx][ny].shield) continue;
				
//				boolean[] tmp = new boolean[3];
				if(x > size[nx][ny]) {	// 강한 전파
					// y 가 1 증가
					size[nx][ny]++;
					
					// 간절함 깎임
					x -= size[nx][ny];
					
					// 사상 동화
					copyArr(believes[a[0]][a[1]].faith, believes[nx][ny].faith);
					
					// 전파 받은 학생은 방어상태가 됨
					believes[nx][ny].shield = true;
					
					// 간절함이 0이되면 종료
					if(x == 0) {
						break;
					}
					
				}else {		// 약한 전파
					// 전파자의 신봉음식에도 관심을 가지게 됨
					for(int j = 0; j < 3; j++) {
						if(believes[a[0]][a[1]].faith[j]) {
							believes[nx][ny].faith[j] = true;
						}
					}
					
					// 전파 받은 학생은 방어상태가 됨
					believes[nx][ny].shield = true;
					
					// 대상의 신앙심이 x만큼 증가
					size[nx][ny] += x;
					
					break;
					
				}
				
				
			}
			
			size[a[0]][a[1]] = 1;			
			
		}
		
	}
	
	static void getoutShield() {
		for(int i = 0; i < N; i++) {
			for(int j = 0; j < N; j++) {
				believes[i][j].shield = false;
			}
		}
	}
	
	
	static void countSum() {
		int[] sum = new int[7];		// 0.민트초코우유, 1.민트초코, 2.민트우유, 3.초코우유, 4.우유, 5.초코, 6.민트
		for(int i = 0; i < N; i++) {
			for(int j = 0; j < N; j++) {
				if(believes[i][j].faith[0] && believes[i][j].faith[1] && believes[i][j].faith[2]) {
					sum[0] += size[i][j];
				}else if(believes[i][j].faith[0] && believes[i][j].faith[1]){
					sum[1] += size[i][j];
				}else if(believes[i][j].faith[0] && believes[i][j].faith[2]) {
					sum[2] += size[i][j];
				}else if(believes[i][j].faith[1] && believes[i][j].faith[2]) {
					sum[3] += size[i][j];
				}else if(believes[i][j].faith[2]) {
					sum[4] += size[i][j];
				}else if(believes[i][j].faith[1]) {
					sum[5] += size[i][j];
				}else if(believes[i][j].faith[0]) {
					sum[6] += size[i][j];
				}
			}
		}
		
		for(int i = 0; i < 7; i++) {
			sb.append(sum[i]).append(" ");
		}
		sb.append("\n");
		
	}
	
	
	static void getAnswer() {
		
		for(int i = 0; i < T; i++) {
			
			// 하루 진행
			morning();
			
			lunch();
			
			evening();
			
			// 각 신앙심의 총합을 출력
			countSum();
			
			// 쉴드 벗기기
			getoutShield();
			
		}
		
		
	}
	
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		N = Integer.parseInt(st.nextToken());
		T = Integer.parseInt(st.nextToken());
		
		believes = new Believe[N][N];
		size = new int[N][N];
		
		for(int i = 0; i < N; i++) {
			String s = br.readLine();
			for(int j = 0; j < N; j++) {
				boolean[] arr = new boolean[3];
				char a = s.charAt(j);
				if(a == 'T') {
					arr[0] = true;
				}else if(a == 'C') {
					arr[1] = true;
				}else arr[2] = true;
					
				
				believes[i][j] = new Believe(arr, false);
			}
			
			
		}
		
		
		for(int i = 0; i < N; i++) {
			st = new StringTokenizer(br.readLine());
			for(int j = 0; j < N; j++) {
				size[i][j] = Integer.parseInt(st.nextToken());
			}
		}
		
		getAnswer();
		
		System.out.print(sb);
		
		
	}
}
