package com.wp2.ditest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("samsung")
public class SamsungTV2 implements TV {
	
	@Autowired
	@Qualifier("sony")
	private Speaker speaker;
	
	@Value("${samsung.brand}")
	private String model;
	
	@Value("${samsung.price}")
	private int price;
	
	public void setSpeaker(Speaker speaker) {
		this.speaker = speaker;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	@Override
	public void turnOn() {
		System.out.println("SamsungTV -- 전원 켠다.");
	}

	@Override
	public void turnOff() {
		System.out.println("SamsungTV -- 전원 끈다.");
	}

	@Override
	public void VolumeUp() {
//		System.out.println("SamsungTV -- 소리 올린다.");
		speaker.volumeUp();
	}

	@Override
	public void VolumeDown() {
//		System.out.println("SamsungTV -- 소리 내린다.");
		speaker.volumeDown();
	}

	@Override
	public String toString() {
		return "SamsungTV2 [speaker=" + speaker + ", model=" + model + ", price=" + price + "]";
	}
}

