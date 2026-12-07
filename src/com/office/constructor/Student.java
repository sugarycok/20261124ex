package com.office.constructor;

public class Student {
	
	//속성 - 전역 변수
	String name;	//null
	int grade;		//0
	int age;		//0
	String major;	//null
	
	//생성자 오버로딩 (overloading, 과적) - 매개변수를 다르게 하자!
	public Student() {
		
	}
	
	//생성자
	public Student(String name, int grade, int age, String major) {
		System.out.println("constructor");
		//지역 변수
		this.name = name;
		this.grade = grade;
		this.age = age;
		this.major = major;
		
	}
	
	public Student(String name) {
		System.out.println("constructor");
		
		this.name = name;
	}
	
	//디폴트 생성자(Default Constructor)
//	public Student() {
//		// TODA Auto-generated constructor student
//	}
	
	//기능
	public int printInfo(int classNo) {	// this. 없어도 괜찮음 + 선언부
		System.out.println(classNo+ "학생 반 정보");
		System.out.println("Name: "+ this.name);
		System.out.println("Grade: "+ this.grade);
		System.out.println("Age: "+ this.age);
		System.out.println("Major: " +this.major);
		
		// 데이터를 반환
		return 10;
//		return "10";
		//return true;
	}
	
	/*
	 * 접근 제한자(제어자)
	 * public 	: 공개
	 * default	: 같은 패키지 안에 있는 클래스인 경우에만 공개. 속성 같은 것에 쓸 수 있음
	 * protected: 상속관계에 있을 때만 공개
	 * private 	: 비공개
	 * 
	 * 메서드 이름: 동사 + 목적어
	 * () : 파라미터 받는 곳
	 * {...} : 메서드 실행 구문
	 * void : 반환되는 데이터의 타입
	 */

}
