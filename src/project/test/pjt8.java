package project.test;

import java.util.Scanner;

public class pjt8 {

	public static void main(String[] args) {
		
		/*
		 * Q8) 사용자가 길이(cm)를 입력하면 inch로 환산하는 프로그램을 만드시오(단, 1cm는 0.39inch로 한다).
		 */

		double inch = 0.39;
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("그것은 몇 cm 인가요?");
		double cmTall = scanner.nextDouble();
		
		System.out.println("그것은 " + (cmTall * inch) + "인치 입니다.");
		
	}
}
