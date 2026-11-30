package project.test;

import java.util.Scanner;

public class pjt5 {
	
	public static void main(String[] args) {
		
		/*
		 * Q5) 사용자가 현재 시간(hour), 분(minute), 초(seconde)를 입력하면
		 *     초로 환산된 시간이 출력되는 프로그램을 만들자!
		 */
		
		Scanner scanner = new Scanner(System.in);

		System.out.println("현재 시간을 입력해 주세요, 최대 24시간");
		int hour = scanner.nextInt();
		System.out.println("현재 분을 입력해 주세요, 최대 60분");
		int minute = scanner.nextInt();
		System.out.println("현재 초를 입력해 주세요, 최대 60초");
		int seconde = scanner.nextInt();
		
		System.out.println("지금은 " + (hour*3600 + minute*60 + seconde) + "초 입니다.");
		
	}

}
