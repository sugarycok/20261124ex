package project.test;

import java.util.Scanner;

public class pjt1 {
	
	public static void main(String[] args) {
		
		/*
		 * Q1) 수온 계산기 프로그램 만들기
		 * 해수면에서 10m 내려갈 때만다 수온이 0.7도씩 내려간다고 가정할 때, 
		 * 사용자가 수심을 입력하면 수온을 출력하는 프로그램을 만들어 보자.
		 * (단, 해수면의 온도는 20도이다.)
		 */
		
		int ocean = 20;

		Scanner scanner = new Scanner(System.in);
		
		System.out.println("당신은 지금 수심 몇 m에 있나요?");
		int intNum = scanner.nextInt();
		System.out.println("지금 수온은: " + (ocean - 0.7*(intNum/10)) + "입니다.");
		
		scanner.close();

		
	}

}
