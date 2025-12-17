package com.wp2.webboard.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.springframework.stereotype.Component;

//@Component("logAdvice")
public class LogAdvice {
	
	public void beforeLog() {
		System.out.println("[사전 처리] 비지니스 로직 실행 전 로그");
	}

	public void afterReturningLog() {
		System.out.println("[사후 처리] 비지니스 로직 정상 실행 후 로그");
	}

	public void afterThrowingLog() {
		System.out.println("[사후 처리] 비지니스 로직 예외 발생 후 로그");
	}

	public void afterLog() {
		System.out.println("[사후 처리] 비지니스 로직 실행 완료 후 로그");
	}

	public Object aroundLog(ProceedingJoinPoint pjp) throws Throwable {
		System.out.println("[전후 처리] 비지니스 로직 전후 처리 전 로그");
		
		long startTime = System.currentTimeMillis();
		
		Object returnObj = pjp.proceed();
		
		long elapsedTime = System.currentTimeMillis() - startTime;
		System.out.println("[전후 처리] 비지니스 로직 전후 처리 후 로그(처리시간: " + elapsedTime +" msec)");	
		
		return returnObj;
	}

}
