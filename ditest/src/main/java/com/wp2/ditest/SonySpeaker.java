package com.wp2.ditest;

import org.springframework.stereotype.Component;

@Component("sony")
public class SonySpeaker implements Speaker {

	@Override
	public void volumeUp() {
		System.out.println("Sony Speaker - 소리를 높힌다");
	}

	@Override
	public void volumeDown() {
		System.out.println("Sony Speaker - 소리를 낮춘다");
	}

}
