package com.office.ex;

public class ArrayClass {
	
	public static void main(String[] args) {
		
		int num1 = 10;
		int num2 = 20;
		int num3 = 30;
		
		/*
		 * 학급 학생 명단
		 * 플레이 리스트
		 * 상품 가격표
		 * 여러개의 데이터를 묶음으로 관리하는 것을 '컨테이너 자료형' 이라고 한다
		 * 컨테이너 자료형: Array, ArrayList, Vector, HashMap ...
		 */
		
		/*
		 * Array(배열)
		 * 배열 선언 방법
		 * 1.
		 * 10, 20, 30, 40, 50
		 */
		int[] nums1 = {10, 20, 30, 40, 50};
		
		// 2.
		int[] nums2 = new int[5];
		nums2[0] = 10;
		nums2[1] = 20;
		nums2[2] = 30;
		nums2[3] = 40;
		nums2[4] = 50;
		
		// 3.
		int[] nums3 = new int[] {10, 20, 30, 40, 50};
		
		// 인덱스를 이용한 데이터 조회 및 수정
		System.out.println(nums3[0]); // 10
		System.out.println(nums3[4]); // 50
//		System.out.println(nums3[5]); // error
		
		nums3[2] = 300;
		System.out.println(nums3[2]); //300
		
		// 배열의 전체 데이터 조회
		String[] strs = {"A",  "B", "C", "D", "E", "F", "H"};
		for(int i = 0; i < strs.length; i++) {
			System.out.println(strs[i]);
		}
		
		// for ~ each
		for (String str : strs) {
			System.out.println(str);
		}
		
		

		
		// python list == java Array
		/*
		 * nums = [10, 20, 30]
		 * nums.append(40)		// [10, 20, 30, 40]
		 */
		
		/*
		 * python: list
		 * nums = [10, 20, 30]
		 * for i in nums:
		 * 		print(i)
		 * 10: item, 0: index
		 * 20: item, 1: index
		 * 30: item, 2: index
		 * for i in nums:
		 * 		i, index(i)
		 */
		
		// java에서 배열은 딱 한가지 데이터 타입만 들어 갈 수 있었다.
		
		//int[] ns = new int[3];
		int ns[] = new int[3];
		System.out.println("ns: " + ns);
		
		int n = 10;
		System.out.println("n: " + n);
		
		// 배열을 생성만 하고 초기화를 하지 않으면 어떻게 될까요?
		int[] classes = new int[5];	//__ __ __ __ __ => 20byte || 4byte (classes)
		for (int i = 0; i < classes.length; i++) {
			System.out.println(classes[i]);
		}
		
		float[] fs = new float[5];
		for (int i = 0; i < fs.length; i++) {
			System.out.println(fs[i]);
		}
		
		// 배열 복사
		int number1 = 10;
		int number2 = 20;

//		number1: 10;
//		number2: 20;
		
		System.out.println("number1: " + number1);	//10
		System.out.println("number2: " + number2);	//10

		number1 = 20;
		System.out.println("number1: " + number1);	//20
		System.out.println("number2: " + number2);	//10
		
		
		int[] numbers1 = {10, 20, 30};
		int[] numbers2 = numbers1;
		
		for(int i = 0; i < numbers1.length; i++) {
			System.out.println(numbers1[i]);// 10, 20, 30
		}
		
		for(int i = 0; i < numbers2.length; i++) {
			System.out.println(numbers2[i]);// 10, 20, 30
		}
		
		numbers1[1] = 200;
		System.out.println(numbers1[1]);	//200
		System.out.println(numbers1[2]);	//200
		
		int[] numbers3 = numbers2;
		numbers3[1] = 2000;		//배열 얕은 복사, 깊은 복사
		
		int[] numbers4 = new int[numbers3.length];
		numbers4[0] = numbers4[0];	
		numbers4[1] = numbers4[1];	
		numbers4[2] = numbers4[2];
		
		for(int i = 0; i < numbers4.length; i++) {
			System.out.println(numbers4[i]);// 10, 2000, 30
		}
		
		numbers4[1] = 999;
		System.out.println(numbers4[1]); //999
		System.out.println(numbers3[1]); //2000
		
		/*
		 * 데이터 & 메모리, 변수
		 * 연산자
		 * 제어문(조건문, 반복문)
		 * 배열
		 * 
		 * java 핵심
		 * 클래스, 인터페이스, 추상클래스 ==> web, spring, framework, database
		 */

	}

}
