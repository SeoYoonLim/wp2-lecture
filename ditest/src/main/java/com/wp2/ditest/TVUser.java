package com.wp2.ditest;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class TVUser {

	public static void main(String[] args) {
		
		System.out.println("TVUser가 TV를 사용한다...");
		
//		SamsungTV tv = new SamsungTV();
		
//		tv.powerOn();
//		tv.VolumeUp();
//		tv.VolumeDown();
//		tv.powerOff();
		
//		LgTV tv = new LgTV();
//		
//		tv.TurnOn();
//		tv.TurnOff();
//		tv.SoundDown();
//		tv.SoundUp();
		
//		ApplicationContext context =
//				new ClassPathXmlApplicationContext(
//				"com/wp2/ditest/appContextConfig.xml");
		ApplicationContext context =
				new AnnotationConfigApplicationContext
				(com.wp2.ditest.AppContextConfig.class);
//		TV tv = new SamsungTV2();
//		TV tv = new LgTV2();
//		TV tv = TVBeanFactory.getBean(args[0]);
		TV tv = (TV) context.getBean(args[0]);
//		TV tv = context.getBean(com.wp2.ditest.TV.class);
		
		System.out.println("TV: " + tv);

		tv.turnOn();
		tv.VolumeUp();
		tv.VolumeDown();
		tv.turnOff();
		
		
	}

}
