package com.wp2.grademanagement.config;

import com.wp2.grademanagement.constant.UserRole;
import com.wp2.grademanagement.entity.Course;
import com.wp2.grademanagement.entity.Grade;
import com.wp2.grademanagement.entity.Student;
import com.wp2.grademanagement.entity.User;
import com.wp2.grademanagement.repository.CourseRepository;
import com.wp2.grademanagement.repository.GradeRepository;
import com.wp2.grademanagement.repository.StudentRepository;
import com.wp2.grademanagement.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class DataInitializer implements CommandLineRunner {
	
	private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);
	
	private final UserRepository userRepository;
	private final StudentRepository studentRepository;
	private final CourseRepository courseRepository;
	private final GradeRepository gradeRepository;
	private final PasswordEncoder passwordEncoder;
	
	public DataInitializer(UserRepository userRepository, 
	                      StudentRepository studentRepository,
	                      CourseRepository courseRepository,
	                      GradeRepository gradeRepository,
	                      PasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.studentRepository = studentRepository;
		this.courseRepository = courseRepository;
		this.gradeRepository = gradeRepository;
		this.passwordEncoder = passwordEncoder;
	}
	
	@Override
	@Transactional
	public void run(String... args) throws Exception {
		// 이미 데이터가 있으면 초기화하지 않음
		if (userRepository.count() > 0) {
			log.info("데이터가 이미 존재합니다. 초기화를 건너뜁니다.");
			return;
		}
		
		log.info("테스트 데이터 초기화 시작...");
		
		// 관리자 계정 생성
		User admin = new User();
		admin.setUsername("admin");
		admin.setPassword(passwordEncoder.encode("admin123"));
		admin.setName("관리자");
		admin.setEmail("admin@school.edu");
		admin.setRole(UserRole.ADMIN);
		admin = userRepository.save(admin);
		
		// 학생 계정 및 학생 정보 생성
		User student1User = new User();
		student1User.setUsername("student1");
		student1User.setPassword(passwordEncoder.encode("student123"));
		student1User.setName("홍길동");
		student1User.setEmail("student1@school.edu");
		student1User.setRole(UserRole.STUDENT);
		student1User = userRepository.save(student1User);
		
		Student student1 = new Student();
		student1.setStudentNumber("2024001");
		student1.setName("홍길동");
		student1.setEmail("student1@school.edu");
		student1.setUser(student1User);
		student1 = studentRepository.save(student1);
		
		User student2User = new User();
		student2User.setUsername("student2");
		student2User.setPassword(passwordEncoder.encode("student123"));
		student2User.setName("김영희");
		student2User.setEmail("student2@school.edu");
		student2User.setRole(UserRole.STUDENT);
		student2User = userRepository.save(student2User);
		
		Student student2 = new Student();
		student2.setStudentNumber("2024002");
		student2.setName("김영희");
		student2.setEmail("student2@school.edu");
		student2.setUser(student2User);
		student2 = studentRepository.save(student2);
		
		User student3User = new User();
		student3User.setUsername("student3");
		student3User.setPassword(passwordEncoder.encode("student123"));
		student3User.setName("이철수");
		student3User.setEmail("student3@school.edu");
		student3User.setRole(UserRole.STUDENT);
		student3User = userRepository.save(student3User);
		
		Student student3 = new Student();
		student3.setStudentNumber("2024003");
		student3.setName("이철수");
		student3.setEmail("student3@school.edu");
		student3.setUser(student3User);
		student3 = studentRepository.save(student3);
		
		// 과목 생성
		Course kor = new Course();
		kor.setCourseCode("KOR");
		kor.setCourseName("국어");
		kor = courseRepository.save(kor);
		
		Course eng = new Course();
		eng.setCourseCode("ENG");
		eng.setCourseName("영어");
		eng = courseRepository.save(eng);
		
		Course math = new Course();
		math.setCourseCode("MATH");
		math.setCourseName("수학");
		math = courseRepository.save(math);
		
		// 성적 생성
		// 홍길동 성적
		Grade grade1_1 = new Grade();
		grade1_1.setStudent(student1);
		grade1_1.setCourse(kor);
		grade1_1.setScore(95);
		gradeRepository.save(grade1_1);
		
		Grade grade1_2 = new Grade();
		grade1_2.setStudent(student1);
		grade1_2.setCourse(eng);
		grade1_2.setScore(88);
		gradeRepository.save(grade1_2);
		
		Grade grade1_3 = new Grade();
		grade1_3.setStudent(student1);
		grade1_3.setCourse(math);
		grade1_3.setScore(92);
		gradeRepository.save(grade1_3);
		
		// 김영희 성적
		Grade grade2_1 = new Grade();
		grade2_1.setStudent(student2);
		grade2_1.setCourse(kor);
		grade2_1.setScore(78);
		gradeRepository.save(grade2_1);
		
		Grade grade2_2 = new Grade();
		grade2_2.setStudent(student2);
		grade2_2.setCourse(eng);
		grade2_2.setScore(82);
		gradeRepository.save(grade2_2);
		
		Grade grade2_3 = new Grade();
		grade2_3.setStudent(student2);
		grade2_3.setCourse(math);
		grade2_3.setScore(75);
		gradeRepository.save(grade2_3);
		
		// 이철수 성적
		Grade grade3_1 = new Grade();
		grade3_1.setStudent(student3);
		grade3_1.setCourse(kor);
		grade3_1.setScore(65);
		gradeRepository.save(grade3_1);
		
		Grade grade3_2 = new Grade();
		grade3_2.setStudent(student3);
		grade3_2.setCourse(eng);
		grade3_2.setScore(58);
		gradeRepository.save(grade3_2);
		
		Grade grade3_3 = new Grade();
		grade3_3.setStudent(student3);
		grade3_3.setCourse(math);
		grade3_3.setScore(62);
		gradeRepository.save(grade3_3);
		
		// 추가 학생들 (다양한 성적 분포)
		// 박민수 - 우수 학생 (A등급)
		User student4User = new User();
		student4User.setUsername("student4");
		student4User.setPassword(passwordEncoder.encode("student123"));
		student4User.setName("박민수");
		student4User.setEmail("student4@school.edu");
		student4User.setRole(UserRole.STUDENT);
		student4User = userRepository.save(student4User);
		
		Student student4 = new Student();
		student4.setStudentNumber("2024004");
		student4.setName("박민수");
		student4.setEmail("student4@school.edu");
		student4.setUser(student4User);
		student4 = studentRepository.save(student4);
		
		Grade grade4_1 = new Grade();
		grade4_1.setStudent(student4);
		grade4_1.setCourse(kor);
		grade4_1.setScore(98);
		gradeRepository.save(grade4_1);
		
		Grade grade4_2 = new Grade();
		grade4_2.setStudent(student4);
		grade4_2.setCourse(eng);
		grade4_2.setScore(95);
		gradeRepository.save(grade4_2);
		
		Grade grade4_3 = new Grade();
		grade4_3.setStudent(student4);
		grade4_3.setCourse(math);
		grade4_3.setScore(97);
		gradeRepository.save(grade4_3);
		
		// 최지영 - 보통 학생 (B등급)
		User student5User = new User();
		student5User.setUsername("student5");
		student5User.setPassword(passwordEncoder.encode("student123"));
		student5User.setName("최지영");
		student5User.setEmail("student5@school.edu");
		student5User.setRole(UserRole.STUDENT);
		student5User = userRepository.save(student5User);
		
		Student student5 = new Student();
		student5.setStudentNumber("2024005");
		student5.setName("최지영");
		student5.setEmail("student5@school.edu");
		student5.setUser(student5User);
		student5 = studentRepository.save(student5);
		
		Grade grade5_1 = new Grade();
		grade5_1.setStudent(student5);
		grade5_1.setCourse(kor);
		grade5_1.setScore(85);
		gradeRepository.save(grade5_1);
		
		Grade grade5_2 = new Grade();
		grade5_2.setStudent(student5);
		grade5_2.setCourse(eng);
		grade5_2.setScore(88);
		gradeRepository.save(grade5_2);
		
		Grade grade5_3 = new Grade();
		grade5_3.setStudent(student5);
		grade5_3.setCourse(math);
		grade5_3.setScore(82);
		gradeRepository.save(grade5_3);
		
		// 정수진 - 평균 학생 (C등급)
		User student6User = new User();
		student6User.setUsername("student6");
		student6User.setPassword(passwordEncoder.encode("student123"));
		student6User.setName("정수진");
		student6User.setEmail("student6@school.edu");
		student6User.setRole(UserRole.STUDENT);
		student6User = userRepository.save(student6User);
		
		Student student6 = new Student();
		student6.setStudentNumber("2024006");
		student6.setName("정수진");
		student6.setEmail("student6@school.edu");
		student6.setUser(student6User);
		student6 = studentRepository.save(student6);
		
		Grade grade6_1 = new Grade();
		grade6_1.setStudent(student6);
		grade6_1.setCourse(kor);
		grade6_1.setScore(72);
		gradeRepository.save(grade6_1);
		
		Grade grade6_2 = new Grade();
		grade6_2.setStudent(student6);
		grade6_2.setCourse(eng);
		grade6_2.setScore(75);
		gradeRepository.save(grade6_2);
		
		Grade grade6_3 = new Grade();
		grade6_3.setStudent(student6);
		grade6_3.setCourse(math);
		grade6_3.setScore(73);
		gradeRepository.save(grade6_3);
		
		// 한소희 - 낙제 위기 학생 (D등급)
		User student7User = new User();
		student7User.setUsername("student7");
		student7User.setPassword(passwordEncoder.encode("student123"));
		student7User.setName("한소희");
		student7User.setEmail("student7@school.edu");
		student7User.setRole(UserRole.STUDENT);
		student7User = userRepository.save(student7User);
		
		Student student7 = new Student();
		student7.setStudentNumber("2024007");
		student7.setName("한소희");
		student7.setEmail("student7@school.edu");
		student7.setUser(student7User);
		student7 = studentRepository.save(student7);
		
		Grade grade7_1 = new Grade();
		grade7_1.setStudent(student7);
		grade7_1.setCourse(kor);
		grade7_1.setScore(65);
		gradeRepository.save(grade7_1);
		
		Grade grade7_2 = new Grade();
		grade7_2.setStudent(student7);
		grade7_2.setCourse(eng);
		grade7_2.setScore(62);
		gradeRepository.save(grade7_2);
		
		Grade grade7_3 = new Grade();
		grade7_3.setStudent(student7);
		grade7_3.setCourse(math);
		grade7_3.setScore(68);
		gradeRepository.save(grade7_3);
		
		// 윤태현 - 낙제 학생 (F등급)
		User student8User = new User();
		student8User.setUsername("student8");
		student8User.setPassword(passwordEncoder.encode("student123"));
		student8User.setName("윤태현");
		student8User.setEmail("student8@school.edu");
		student8User.setRole(UserRole.STUDENT);
		student8User = userRepository.save(student8User);
		
		Student student8 = new Student();
		student8.setStudentNumber("2024008");
		student8.setName("윤태현");
		student8.setEmail("student8@school.edu");
		student8.setUser(student8User);
		student8 = studentRepository.save(student8);
		
		Grade grade8_1 = new Grade();
		grade8_1.setStudent(student8);
		grade8_1.setCourse(kor);
		grade8_1.setScore(45);
		gradeRepository.save(grade8_1);
		
		Grade grade8_2 = new Grade();
		grade8_2.setStudent(student8);
		grade8_2.setCourse(eng);
		grade8_2.setScore(52);
		gradeRepository.save(grade8_2);
		
		Grade grade8_3 = new Grade();
		grade8_3.setStudent(student8);
		grade8_3.setCourse(math);
		grade8_3.setScore(48);
		gradeRepository.save(grade8_3);
		
		// 오서연 - 성적이 일부만 있는 학생
		User student9User = new User();
		student9User.setUsername("student9");
		student9User.setPassword(passwordEncoder.encode("student123"));
		student9User.setName("오서연");
		student9User.setEmail("student9@school.edu");
		student9User.setRole(UserRole.STUDENT);
		student9User = userRepository.save(student9User);
		
		Student student9 = new Student();
		student9.setStudentNumber("2024009");
		student9.setName("오서연");
		student9.setEmail("student9@school.edu");
		student9.setUser(student9User);
		student9 = studentRepository.save(student9);
		
		Grade grade9_1 = new Grade();
		grade9_1.setStudent(student9);
		grade9_1.setCourse(kor);
		grade9_1.setScore(90);
		gradeRepository.save(grade9_1);
		
		Grade grade9_2 = new Grade();
		grade9_2.setStudent(student9);
		grade9_2.setCourse(eng);
		grade9_2.setScore(85);
		gradeRepository.save(grade9_2);
		// 수학 성적 없음
		
		// 강민호 - 성적이 없는 학생
		User student10User = new User();
		student10User.setUsername("student10");
		student10User.setPassword(passwordEncoder.encode("student123"));
		student10User.setName("강민호");
		student10User.setEmail("student10@school.edu");
		student10User.setRole(UserRole.STUDENT);
		student10User = userRepository.save(student10User);
		
		Student student10 = new Student();
		student10.setStudentNumber("2024010");
		student10.setName("강민호");
		student10.setEmail("student10@school.edu");
		student10.setUser(student10User);
		student10 = studentRepository.save(student10);
		// 성적 없음

		// --- 추가 더미 데이터 (페이지네이션 테스트용) ---
		// 11 ~ 15번 학생: 이름만 다르고, 다양한 점수 분포

		// 11번: 상위권
		User student11User = new User();
		student11User.setUsername("student11");
		student11User.setPassword(passwordEncoder.encode("student123"));
		student11User.setName("이서준");
		student11User.setEmail("student11@school.edu");
		student11User.setRole(UserRole.STUDENT);
		student11User = userRepository.save(student11User);

		Student student11 = new Student();
		student11.setStudentNumber("2024011");
		student11.setName("이서준");
		student11.setEmail("student11@school.edu");
		student11.setUser(student11User);
		student11 = studentRepository.save(student11);

		Grade grade11_1 = new Grade();
		grade11_1.setStudent(student11);
		grade11_1.setCourse(kor);
		grade11_1.setScore(93);
		gradeRepository.save(grade11_1);

		Grade grade11_2 = new Grade();
		grade11_2.setStudent(student11);
		grade11_2.setCourse(eng);
		grade11_2.setScore(89);
		gradeRepository.save(grade11_2);

		Grade grade11_3 = new Grade();
		grade11_3.setStudent(student11);
		grade11_3.setCourse(math);
		grade11_3.setScore(96);
		gradeRepository.save(grade11_3);

		// 12번: 중간 성적
		User student12User = new User();
		student12User.setUsername("student12");
		student12User.setPassword(passwordEncoder.encode("student123"));
		student12User.setName("박지훈");
		student12User.setEmail("student12@school.edu");
		student12User.setRole(UserRole.STUDENT);
		student12User = userRepository.save(student12User);

		Student student12 = new Student();
		student12.setStudentNumber("2024012");
		student12.setName("박지훈");
		student12.setEmail("student12@school.edu");
		student12.setUser(student12User);
		student12 = studentRepository.save(student12);

		Grade grade12_1 = new Grade();
		grade12_1.setStudent(student12);
		grade12_1.setCourse(kor);
		grade12_1.setScore(81);
		gradeRepository.save(grade12_1);

		Grade grade12_2 = new Grade();
		grade12_2.setStudent(student12);
		grade12_2.setCourse(eng);
		grade12_2.setScore(79);
		gradeRepository.save(grade12_2);

		Grade grade12_3 = new Grade();
		grade12_3.setStudent(student12);
		grade12_3.setCourse(math);
		grade12_3.setScore(84);
		gradeRepository.save(grade12_3);

		// 13번: 일부 과목만 있는 학생
		User student13User = new User();
		student13User.setUsername("student13");
		student13User.setPassword(passwordEncoder.encode("student123"));
		student13User.setName("김나연");
		student13User.setEmail("student13@school.edu");
		student13User.setRole(UserRole.STUDENT);
		student13User = userRepository.save(student13User);

		Student student13 = new Student();
		student13.setStudentNumber("2024013");
		student13.setName("김나연");
		student13.setEmail("student13@school.edu");
		student13.setUser(student13User);
		student13 = studentRepository.save(student13);

		Grade grade13_1 = new Grade();
		grade13_1.setStudent(student13);
		grade13_1.setCourse(kor);
		grade13_1.setScore(88);
		gradeRepository.save(grade13_1);
		// 영어/수학 없음

		// 14번: 낮은 성적
		User student14User = new User();
		student14User.setUsername("student14");
		student14User.setPassword(passwordEncoder.encode("student123"));
		student14User.setName("조민재");
		student14User.setEmail("student14@school.edu");
		student14User.setRole(UserRole.STUDENT);
		student14User = userRepository.save(student14User);

		Student student14 = new Student();
		student14.setStudentNumber("2024014");
		student14.setName("조민재");
		student14.setEmail("student14@school.edu");
		student14.setUser(student14User);
		student14 = studentRepository.save(student14);

		Grade grade14_1 = new Grade();
		grade14_1.setStudent(student14);
		grade14_1.setCourse(eng);
		grade14_1.setScore(55);
		gradeRepository.save(grade14_1);

		Grade grade14_2 = new Grade();
		grade14_2.setStudent(student14);
		grade14_2.setCourse(math);
		grade14_2.setScore(49);
		gradeRepository.save(grade14_2);

		// 15번: 성적 전혀 없는 학생
		User student15User = new User();
		student15User.setUsername("student15");
		student15User.setPassword(passwordEncoder.encode("student123"));
		student15User.setName("신유진");
		student15User.setEmail("student15@school.edu");
		student15User.setRole(UserRole.STUDENT);
		student15User = userRepository.save(student15User);

		Student student15 = new Student();
		student15.setStudentNumber("2024015");
		student15.setName("신유진");
		student15.setEmail("student15@school.edu");
		student15.setUser(student15User);
		student15 = studentRepository.save(student15);
		// 성적 없음

		log.info("테스트 데이터 초기화 완료!");
	}
}

