package project.test;

import java.util.Scanner;

public class pjt7 {

	public static void main(String[] args) {
		
		/*
		 * Q7) 밤 최저 기온과 낮 최고 기온을 입력하면 일교차를 출력하는 프로그램을 만드시오.
		 */
		
		Scanner scanner = new Scanner(System.in);

		System.out.println("최고 기온과 최처 기온을 입력하세요.");
		System.out.println("최고 기온은 얼마인가요?");
		double height  = scanner.nextDouble();
		System.out.println("최처 기온은 얼마인가요?");
		double low  = scanner.nextDouble();
		
		System.out.println("오늘의 일교차는 " + (height - low) + "도 입니다.");
		
	}
	
}
