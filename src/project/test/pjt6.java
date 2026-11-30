package project.test;

import java.util.Scanner;

public class pjt6 {

	public static void main(String[] args) {
		
		/*
		 * Q6) 학생의 국어, 영어, 수학 점수를 입력하면
		 *     총점과 평균을 출력하는 프로그램을 만들자.
		 */

		Scanner scanner = new Scanner(System.in);

		System.out.println("3가지 과목 점수를 입력하세요.");
		System.out.println("국어 점수는 얼마인가요?");
		double koreaScore  = scanner.nextDouble();
		System.out.println("수학 점수는 얼마인가요?");
		double mathScore  = scanner.nextDouble();
		System.out.println("영어 점수는 얼마인가요?");
		double englishScore  = scanner.nextDouble();
		
		System.out.println("당신의 평균은 " + (koreaScore+mathScore+englishScore)/3 + "입니다");

		
	}
	
}
