package com.wp2.grademanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

import java.awt.Desktop;
import java.net.URI;

@SpringBootApplication
public class GradeManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(GradeManagementApplication.class, args);
	}
	
	@EventListener(ApplicationReadyEvent.class)
	public void openBrowser() {
		try {
			Desktop.getDesktop().browse(new URI("http://localhost:8080"));
		} catch (Exception e) {
			// 브라우저 자동 열기 실패 시 무시 (예: 헤드리스 환경)
		}
	}

}

