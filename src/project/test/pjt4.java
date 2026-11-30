package project.test;

import java.util.Scanner;

public class pjt4 {
	
	public static void main(String[] args) {
		
		/*
		 * Q4) 사용자가 가로와 세로의 길이를 입력하면 
		 *     사각형과 삼각형의 넓이를 출력하는 프로그램을 만들자.
		 */

		Scanner scanner = new Scanner(System.in);
		
		System.out.println("가로와 세로 길이를 입력해 주세요.");
		System.out.println("가로는 몇 cm입니까?");
		double width  = scanner.nextDouble();
		System.out.println("세로는 몇 cm입니까");
		double length = scanner.nextDouble();
		System.out.println("삼각형의 넓이는: " + (width * length) + "cm 입니다.");
		System.out.println("삼각형의 넓이는: " + (width * length)/2 + "cm 입니다.");
		
	}

}
