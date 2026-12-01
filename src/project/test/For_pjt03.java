package project.test;

import java.util.Scanner;

public class For_pjt03 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("정수를 입력하세요");
		int point  = scanner.nextInt();

		if(point % 2 == 0) {
			System.out.println("짝수입니다");
		}else {
			System.out.println("홀수입니다...");
		}
		
	}
	
}
