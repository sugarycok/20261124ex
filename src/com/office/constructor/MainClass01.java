package com.office.constructor;

public class MainClass01 {
	
	public static void main(String[] args) {
		
		Student01 student01 = new Student01("홍길동", 1, 20, "computer");
		Student01 student02 = new Student01("박찬호", 1, 20, "baseball");
		
		student01.printInfo();
		student02.printInfo();

		Student01 student03 = new Student01("박세리", 1, 20);
		
		student03.printInfo();
		
		System.out.println(student02.name);		//O
		System.out.println(student02.grade);	//O
//		System.out.println(student02.age);		//X
//		System.out.println(student02.major);	//X
		
		System.out.println(student02.getAge()); // 20
		System.out.println(student02.getMajor()); // baseball
		
		student02.setAge(21, "9999");
		System.out.println(student02.getAge()); // 21
		
		// 학생의 나이를 변경하는 것은 교장님만 할 수 있다. 교장님의 key ==> 1234

	}

}
