package project.test;

import java.util.Scanner;

public class For_pjt08 {

	/*
	 * Q7) 다음 요구사항을 충족하는 프로그램을 if~ elif문을 이용해서 만드시오.
	 *      신장과 몸부게를 입력한다.
	 *      BMI 지수를 구한다.
			BMI 지수가      ~ 18.5 ‘저체중’을 출력한다.
			BMI 지수가 18.5 ~ 22.9 ‘정상’을 출력한다.
			BMI 지수가 22.9 ~ 29.9 ‘비만1단계’를 출력한다.
			BMI 지수가 29.9 ~ 34.9 ‘비만2단계’를 출력한다.
			BMI 지수가 34.9 ~      ‘비만3단계’를 출력한다.
	 */
	
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("키를 입력하세요");
		int tall  = scanner.nextInt();
		System.out.println("몸무게를 입력하세요");
		int weight  = scanner.nextInt();
		
		double mbi = weight/(tall*tall);
		
		if(mbi < 18.5) {
			System.out.println("저체중");
		}else if(mbi >= 18.5 && mbi < 22.9) {
		System.out.println("정상");
		}
	}
}
