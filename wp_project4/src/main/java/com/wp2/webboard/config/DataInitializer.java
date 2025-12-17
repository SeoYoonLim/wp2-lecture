package com.wp2.webboard.config;

import java.util.Date;

import jakarta.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.wp2.webboard.member.service.MemberDO;
import com.wp2.webboard.member.service.MemberRepository;

@Component
public class DataInitializer {
	
	@Autowired
	private MemberRepository memberRepository;
	
	@PostConstruct
	public void init() {
		try {
			// 초기 회원 데이터 삽입 (이미 있으면 스킵)
			if (memberRepository.count() == 0) {
				MemberDO hong = new MemberDO();
				hong.setId("hong");
				hong.setPwd("1234");
				hong.setName("홍길동");
				hong.setEmail("hong@gmail.com");
				hong.setJoinDate(new Date());
				memberRepository.save(hong);
				
				MemberDO lee = new MemberDO();
				lee.setId("lee");
				lee.setPwd("1234");
				lee.setName("이수신");
				lee.setEmail("lee@test.com");
				lee.setJoinDate(new Date());
				memberRepository.save(lee);
				
				MemberDO kim = new MemberDO();
				kim.setId("kim");
				kim.setPwd("1234");
				kim.setName("김유신");
				kim.setEmail("kim@jweb.com");
				kim.setJoinDate(new Date());
				memberRepository.save(kim);
				
				System.out.println("초기 회원 데이터가 삽입되었습니다.");
			}
		} catch (Exception e) {
			System.err.println("초기 데이터 삽입 중 오류 발생: " + e.getMessage());
			e.printStackTrace();
		}
	}
}
