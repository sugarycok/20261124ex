package com.office.constructor;

public class Car01 {
	
	//속성
	private int size;			//크기
	int displacement;	//배기량
	int price;			//가격
	int weight;			//무게
	String name;		//이름
	
	// 이클립스, 우클 -> 소스 -> 제너레이터 필드 이용
	public Car01(int size, int displacement, int price, int weight, String name) {
		this.size = size;
		this.displacement = displacement;
		this.price = price;
		this.weight = weight;
		this.name = name;
	}
	
	//getters & setters (이클립스 우클릭으로 가능)
	
	public int getSize() {
		return size;
	}

	public void setSize(int size) {
		this.size = size;
	}

	public int getDisplacement() {
		return displacement;
	}

	public void setDisplacement(int displacement) {
		this.displacement = displacement;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public int getWeight() {
		return weight;
	}

	public void setWeight(int weight) {
		this.weight = weight;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	
	
	
}
