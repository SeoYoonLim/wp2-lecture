package com.wp2.ditest;

import org.springframework.stereotype.Component;

@Component("boss")
public class BossSpeaker implements Speaker {

	@Override
	public void volumeUp() {
		System.out.println("Boss Speaker - 소리를 높힌다");
	}

	@Override
	public void volumeDown() {
		System.out.println("Boss Speaker - 소리를 낮춘다");
	}

}
