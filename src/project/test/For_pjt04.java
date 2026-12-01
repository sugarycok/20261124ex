package project.test;

import java.util.Scanner;

public class For_pjt04 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("점수를 입력하세요");
		int myScore  = scanner.nextInt();
		
		if(myScore >= 80) {
			System.out.println("pass");
		}else {
			System.out.println("fail");
		}
	}
	
}
