package project.test;

import java.util.Scanner;

public class For_pjt05 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("온도를 입력하세요");
		int fire  = scanner.nextInt();
		
		if(fire >= 40){
			System.out.println("팬(Fan) 가동");
		}else {
			System.out.println("팬(Fan) 중지");
			
		}

		
	}
	
}
