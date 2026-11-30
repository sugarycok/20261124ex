package project.test;

import java.util.Scanner;

public class pjt2 {
	
	public static void main(String[] args) {
		
		/*
		 * Q2) 자동자 주행 거리 계산기 프로그램 만들기
		 * 속도와 시간을 입력하면 자동차의 주행 거리를 구하는 프로그램을 만들자.
		 */
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("속도와 시간을 입력하세요.");
		System.out.println("속도를 입력해 주세요:");
		double speed = scanner.nextDouble();
		System.out.println("걸린 시간을 입력해 주세요: ");
		double time = scanner.nextDouble();

		System.out.println("주행 거리는 " +(speed * time) + "km입니다.");

		
	}

}
