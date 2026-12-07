package com.office.constructor;

public class MainClass {
	
	public static void main(String[] args) {
		
		//홀길동
		Student student1 = new Student("홍길동", 1, 20, "computer");
		
//		student1.name = "홍길동";
//		student1.grade = 1;
//		student1.age = 20;
//		student1.major = "computer";
		
		//박찬호
		Student student2 = new Student("박찬호", 1, 20, "Baseball");
		
		//박세리
		Student student3 = new Student("박세리", 1, 20, "Golf");
		
		student1.printInfo(1);
		student2.printInfo(2);
		student3.printInfo(3);
		
//		new Student();
//		new Student("홍길동");
//		new Student("홍길동", 1, 20, "computer");
		
		//강호동
		Student student4 = new Student("강호동", 1, 20, "씨름");
		int rst = student4.printInfo(4);	//호출부, 선언부에서 반환되는 데이터를 반드시 받을 의무는 없다
		System.out.println("rst: " + rst);
		
		//student4.printInfo();
		
		
	}

}
