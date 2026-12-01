package project.test;

import java.util.Scanner;

public class For_pjt07 {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("당신은 몇인 가구인가요? 숫자를 입력하면 지원금 범위가 나옵니다");
		int lang  = scanner.nextInt();
	
		switch (lang) {
		case 1:
			System.out.println("1인 가구: 400,000원.");
			break;
		case 2:
			System.out.println("2인 가구: 600,000원.");
			break;
		case 3:
			System.out.println("3인 가구: 800,000원");
			break;
		default:
			System.out.println("4인 가구 이상: 1,000,000원");
			break;
		}
		
	}

}
