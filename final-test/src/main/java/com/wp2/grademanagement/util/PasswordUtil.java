package com.wp2.grademanagement.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * 비밀번호 해시 생성 유틸리티
 * data.sql의 비밀번호 해시를 생성하기 위한 유틸리티 클래스
 */
public class PasswordUtil {
	
	public static void main(String[] args) {
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
		
		System.out.println("admin / admin123:");
		System.out.println(encoder.encode("admin123"));
		System.out.println();
		
		System.out.println("student1 / student123:");
		System.out.println(encoder.encode("student123"));
		System.out.println();
		
		System.out.println("student2 / student123:");
		System.out.println(encoder.encode("student123"));
		System.out.println();
		
		System.out.println("student3 / student123:");
		System.out.println(encoder.encode("student123"));
	}
}

