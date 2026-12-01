package project.test;

import java.util.Scanner;

public class For_pjt02 {
	
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("현재 속도는 얼마 입니까?");
		int speed  = scanner.nextInt();
		
		if(speed > 50) {
			System.out.println("과속입니다");
		}else {
			System.out.println("과속이 아닙니다.");
		}
	}

}
