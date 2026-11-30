package project.test;

import java.util.Scanner;

public class pjt3 {
	
	public static void main(String[] args) {
		
		/*
		 * Q3) 업무 컴퓨터 수량 파악
		 * A회사는 3대의 컴퓨터로 8시간을 일하면 하루 업무를 처리할 수 있습니다.
		 * 그런데 단축 근무를 하게 되어 근무 시간이 줄게 되었다면 몇 대의 컴퓨터가 더 필요할까요? 
		 * 근무 시간을 입력하면 필요한 컴퓨터 수량을 파악하는 프로그램을 만들자.
		 * 
		 * 근무시간 8 -> 5 추가로 필요한 컴퓨터 수량 ?
		 * 근무시간 8 -> 4 추가로 필요한 컴퓨터 수량 6대
		 * 근무시간 8 -> 3 추가로 필요한 컴퓨터 수량 ?대
		 */
		
		int workTime = 24;

		Scanner scanner = new Scanner(System.in);
		
		System.out.println("당신을 일을 몇시간 안에 끝내기를 바라나요?");
		double computer = scanner.nextDouble();
		System.out.println("일이 끝나기 위해 필요한 컴퓨터의 갯수는 " + (workTime/computer) + "대 입니다.");

		
	}

}
