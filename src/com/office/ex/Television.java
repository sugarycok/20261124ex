package com.office.ex;

public class Television {
	
	// 속성(무게, 색상, 화면크기)
	int weight = 10;
	String color = "Black";
	int size = 50;
	int energy = 100;
	
	// 기능(on/off, volume, channel)
	public void switchOnOff() {
		System.out.println("TV 켜고 끄기!");
	}
	
	public void upVolume() {
		System.out.println("볼륨 UP!");
	}
	
	public void downVolume() {
		System.out.println("볼륨 down!");
	}
	
	public void changeChannel() {
		System.out.println("채널 변경");
	}

}
