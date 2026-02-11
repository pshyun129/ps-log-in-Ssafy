package hw.p260210;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class p16987 {
	static int N;
	static Egg[] eggs;
	static int max;
	

	static class Egg{
		int s;	//내구도
		int w; 	//무게
		boolean broken;		//부서졌는지
		
		public Egg(int s, int w, boolean broken) {
			this.s = s;
			this.w = w;
			this.broken = broken;
			
		}
		
		
	}
	
	static void dfs(int cnt, int brokenSum) {
		//종료 조건
		if(cnt == N) {
			if(brokenSum > max) {
				max = brokenSum;
			}
			
			return;
		}
		
		if(brokenSum + 2*(N-cnt) < max) {
			return;
		}
		
		
		
		
		
		if(eggs[cnt].broken) {

			dfs(cnt+1, brokenSum);
		}else {
			
			boolean canHit = false;
			for(int i = 0; i < N; i++) {

				if(eggs[i].broken || i == cnt)continue;	//선택하려는게 이미 깨져있거나 본인이면 continue;
				
				int b = 0;	//이번 충돌로 인해 깨진 개수
				boolean change1 = false;	//깨졌는가?
				boolean change2 = false;	//깨졌는가?2
				canHit = true;	//칠 수 있는 경우의 수가 하나 이상 있다
				
				//충돌
				eggs[i].s -= eggs[cnt].w;
				eggs[cnt].s -= eggs[i].w;
				
				//충돌로 인해 깨졌다면 반영
				if(eggs[i].s <= 0) {
					eggs[i].broken = true;
					change1 = true;
					b++;
				}
				if(eggs[cnt].s <= 0) {
					eggs[cnt].broken = true;
					change2 = true;
					b++;
				}
				//재귀
				dfs(cnt+1, brokenSum + b);
				
				//다음 선택을 위한 원복
				if(change1)eggs[i].broken = false;
				if(change2)eggs[cnt].broken= false;
				eggs[i].s += eggs[cnt].w;
				eggs[cnt].s += eggs[i].w;
				
				
			}
			
			if(!canHit) dfs(cnt+1, brokenSum);
			
		}
		
	
		
		
	}
	
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		
		N = Integer.parseInt(br.readLine());
		eggs = new Egg[N];
		for(int i = 0; i < N; i++) {
			st = new StringTokenizer(br.readLine());
			eggs[i] = new Egg(Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken()), false);
		}
		
		
		max = 0;
		dfs(0, 0);
		System.out.println(max);
		
		
	}
}
