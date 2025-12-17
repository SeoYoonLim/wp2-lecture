package com.wp2.webboard.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

//@Component("logAdviceWithParams")
//@Aspect
public class LogAdviceWithParameters {
	
	@Pointcut("execution(* com.wp2.webboard.board.service.BoardService+.*(..))")
	public void allPointcut() { }
	
	@Pointcut("execution(* com.wp2.webboard.board.service.BoardService+.get*(..))")
	public void getPointcut() { }
	
	@Before("allPointcut()")
	public void beforeLog(JoinPoint jp) {
		Signature signature = jp.getSignature();
		Object[] args = jp.getArgs();		
		System.out.println(String.format("[사전 처리] 비지니스 로직 실행 - %s 메소드, args(%d) 정보: %s",
				signature.getName(), args.length, args[0].toString()));
	}

	@AfterReturning(pointcut = "getPointcut()", returning = "returnValue")
	public void afterReturningLog(JoinPoint jp, Object returnValue) {
		Signature signature = jp.getSignature();
		System.out.println(String.format("[사후 처리] 비지니스 로직 정상 실행 - %s 메소드, 반환값: %s",
				signature.getName(), returnValue.toString()));
	}

	public void afterThrowingLog(JoinPoint jp, Exception ex) {
		Signature signature = jp.getSignature();
		System.out.println(String.format("[사후 처리] 비지니스 로직 예외 발생 - %s 메소드, 예외: %s",
				signature.getName(), ex.getMessage()));
	}

	public void afterLog(JoinPoint jp) {
		Signature signature = jp.getSignature();
		System.out.println(String.format("[사후 처리] 비지니스 로직 실행 완료 - %s 메소드",signature.getName()));
	}

	@Around("allPointcut()")
	public Object aroundLog(ProceedingJoinPoint pjp) throws Throwable {
		Signature signature = pjp.getSignature();
		System.out.println("[전후 처리] 비지니스 로직 전후 처리 전 - " + signature.getName() + " 메소드");
		
		long startTime = System.currentTimeMillis();
		
		Object returnObj = pjp.proceed();
		
		long elapsedTime = System.currentTimeMillis() - startTime;
		System.out.println("[전후 처리] 비지니스 로직 전후 처리 후 로그(처리시간: " + elapsedTime +" msec)");	
		
		return returnObj;
	}

}
