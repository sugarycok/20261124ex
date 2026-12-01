package project.test;

import java.util.Scanner;

public class For_pjt06 {
	
	/*
	 * Q5) 자동 주문 시스템 만들기
	 *     다국어를 지원하는 식당에서 사용할 자동 주문 시스템을 만들고자 합니다.
	 *     1번을 누르면 한국어로, 2번을 누르면 영어로, 3번을 누르면 중국어로, 
	 *     그 외 번호는 영어로 주문을 받는 프로그램을 만들어봅시다.
	 */
	
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("1번 = 한국어, 2번 = 영어, 3번 = 중국어, 예외 = 영어");
		int lang  = scanner.nextInt();
	
		switch (lang) {
		case 1:
			System.out.println("한국어를 선택하셨습니다.");
			break;
		case 2:
			System.out.println("영어를 선택하셨습니다.");
			break;
		case 3:
			System.out.println("중국어를 선택하셨습니다.");
			break;
		default:
			System.out.println("예외를 선택하여 영어로 출력됩니다.");
			break;
		}
		
	}
	
}
