package project.test;

import java.util.Scanner;

public class pjt9 {
	
	public static void main(String[] args) {
	
		/*
		 * Q9) DW마트는 수입과 지출을 입력하면 흑자인지 적자인지 판별하는 프로그램을 도입하려고 합니다.
			   마트 수익 결과를 알려주는 프로그램을 만들어봅시다
		 */

		Scanner scanner = new Scanner(System.in);

		System.out.println("수입과 지출을 입력하세요.");
		System.out.println("수입은 얼마인가요?");
		double height  = scanner.nextDouble();
		System.out.println("지출은 얼마인가요?");
		double low  = scanner.nextDouble();
		
		//결과 구하기
		double result = height - low;
		
	}

}
