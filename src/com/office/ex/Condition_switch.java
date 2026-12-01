package com.office.ex;

import java.util.Scanner;

public class Condition_switch {
	
	public static void main(String[] args) {
		
		/*
		 * 제어문 -> 조건문 -> switch문 ~ case문 :다중 비교
		 */
		
		/*
		 * NORMAL: 가입기간 5년 이하
		 * VIP: 가입기간 5년 초과 10년 이하
		 * VVIP: 가입기간 10년 초과
		 */
		
		String userGrade = "NORMAL";
		if(userGrade.equals("NORMAL")){
			System.out.println("가입기간 5년 이하");
		}else if(userGrade.equals("VIP")){
			System.out.println("가입기간 5년 초과 10년 이하");
		}else if(userGrade.equals("VVIP")){
			System.out.println("가입기간 10년 초과");
		}

		switch (userGrade) {
		case "NORMAL":
			System.out.println("가입기간 5년 이하");			
			break;
		case "VIP":
			System.out.println("가입기간 5년 초과 10년 이하");			
			break;
		case "VVIP":
			System.out.println("가입기간 10년 초과");
			System.out.println("크루즈 여행권 증정!!");
			break;
		default:
			System.out.println("나머지 경우"); //옵션 + 중간에 끼어 있으면 안됨.
			break;
		}
		
		/*
		 * 사용자가 1번을 선택하면 'saving mode'
		 * 사용자가 2번을 선택하면 'shutdown'
		 * 사용자가 3번을 선택하면 'restart'
		 */
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Select the system mode you want.");
		System.out.println("1. Power saving mode");
		System.out.println("2. System shutdown");
		System.out.println("3. System restart");
		
		int sstCtlNum = scanner.nextInt();
		
		switch (sstCtlNum) {	// case에는 상수만 넣을 수 있음. 중첩 가능 
		case 1:					// Power saving mode
			System.out.println("do - Power saving mode");
			break;
			
		case 2:					// System shutdown
			System.out.println("do - System shutdown");
			break;

		case 3:					// System restart
			System.out.println("do - System restart");
			break;
		}
		
		scanner.close();
		
		
	}

}
