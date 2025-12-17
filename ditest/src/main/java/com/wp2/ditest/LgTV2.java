package com.wp2.ditest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;

//@Component("lg")
public class LgTV2 implements TV {
	
	private Speaker speaker;
	private String model;
	private int price;
	
	public LgTV2() {
	}
	
	@Autowired
	public LgTV2(
		@Qualifier("boss")Speaker speaker, 
		@Value("OLED-80")String model, 
		@Value("1750000")int price) {
		super();
		this.speaker = speaker;
		this.model = model;
		this.price = price;
	}

	@Override
	public void turnOn() {
		System.out.println("LgTV -- 전원 켠다.");
	}

	@Override
	public void turnOff() {
		System.out.println("LgTV -- 전원 끈다.");
	}

	@Override
	public void VolumeUp() {
//		System.out.println("LgTV -- 소리 올린다.");
		speaker.volumeUp();
	}

	@Override
	public void VolumeDown() {
//		System.out.println("LgTV -- 소리 내린다.");
		speaker.volumeDown();
	}

	@Override
	public String toString() {
		return "LgTV2 [speaker=" + speaker + ", model=" + model + ", price=" + price + "]";
	}
}
