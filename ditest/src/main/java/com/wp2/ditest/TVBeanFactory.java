package com.wp2.ditest;

public class TVBeanFactory {
	public static TV getBean(String brand) {
		TV tv = null;
		
		if(brand.equalsIgnoreCase("samsung")) {
			tv = new SamsungTV2();
		}
		else if (brand.equalsIgnoreCase("lg")) {
			tv = new LgTV2();
		}
		return tv;
	}
}
