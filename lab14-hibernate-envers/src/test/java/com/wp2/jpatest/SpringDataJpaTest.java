package com.wp2.jpatest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.GenericApplicationContext;

import com.wp2.jpatest.config.AppContextConfig;
import com.wp2.jpatest.entities.Album;
import com.wp2.jpatest.entities.Singer;
import com.wp2.jpatest.entities.SingerAudit;
import com.wp2.jpatest.service.AlbumService;
import com.wp2.jpatest.service.JpaSingerService;
import com.wp2.jpatest.service.SingerAuditService;

public class SpringDataJpaTest {

	private static Logger logger = LoggerFactory.getLogger(SpringDataJpaTest.class);
	
	private GenericApplicationContext context;
	private JpaSingerService singerService;
	private SingerAuditService singerAuditService;
	private AlbumService albumService;
	
	@BeforeEach
	public void setup() {
		context = new AnnotationConfigApplicationContext(AppContextConfig.class);
		
		singerService = context.getBean(JpaSingerService.class);
		assertNotNull(singerService);

		singerAuditService = context.getBean(SingerAuditService.class);
		assertNotNull(singerAuditService);

		albumService = context.getBean(AlbumService.class);
		assertNotNull(albumService);
	}

	@Test
	public void testHibernateEnvers() {
		List<SingerAudit> singers = singerAuditService.findAll();
		listSingerAudites(singers);
		
		logger.info(">>> 새 가수 등록");
		SingerAudit singer = new SingerAudit();
		singer.setFirstName("BB");
		singer.setLastName("King");
		singer.setBirthDate(new Date(
				(new GregorianCalendar(1940, 8, 16)).getTime().getTime()));
		singerAuditService.save(singer);
		
		singers = singerAuditService.findAll();
		listSingerAudites(singers);
		
		singer = singerAuditService.findById(4L);
		logger.info("ID가 4인 가수: " + singer.toString());
		
		logger.info(">>> 가수 정보 수정-1");
		singer.setFirstName("Riley B.");
		singerAuditService.save(singer);

		singer = singerAuditService.findById(4L);
		logger.info(">>> 가수 정보 수정-2");
		singer.setFirstName("John B.");
		singerAuditService.save(singer);

		singers = singerAuditService.findAll();
		listSingerAudites(singers);
		
		SingerAudit oldSinger = singerAuditService.findAuditByRevision(4L, 1);
		logger.info("ID가 4이고 개정번호가 1인 가수의 이전 정보: " + oldSinger);
		logger.info("");
		
		oldSinger = singerAuditService.findAuditByRevision(4L, 2);
		logger.info("ID가 4이고 개정번호가 2인 가수의 이전 정보: " + oldSinger);
		logger.info("");

		oldSinger = singerAuditService.findAuditByRevision(4L, 3);
		logger.info("ID가 4이고 개정번호가 3인 가수의 이전 정보: " + oldSinger);
		logger.info("");
	}
	
//	@Test
//	public void testSingerAuditing() {
//		List<SingerAudit> singers = singerAuditService.findAll();
//		listSingerAudites(singers);
//		
//		logger.info(">>> 새 가수 등록");
//		SingerAudit singer = new SingerAudit();
//		singer.setFirstName("BB");
//		singer.setLastName("King");
//		singer.setBirthDate(new Date(
//				(new GregorianCalendar(1940, 8, 16)).getTime().getTime()));
//		singerAuditService.save(singer);
//		
//		singers = singerAuditService.findAll();
//		listSingerAudites(singers);
//		
//		singer = singerAuditService.findById(4L);
//		logger.info("ID가 4인 가수: " + singer.toString());
//		
//		logger.info(">>> 가수 정보 수정");
//		singer.setFirstName("Riley B.");
//		singerAuditService.save(singer);
//
//		singers = singerAuditService.findAll();
//		listSingerAudites(singers);
//	}
	
//	@Test
//	public void testFindAlbumBySinger() {
//		Singer singer = singerService.findById(1L);
//		assertNotNull(singer);
//		List<Album> albums = albumService.findBySinger(singer);
//		assertTrue(albums.size() > 0);
//		assertEquals(albums.size(), 2);
//		albums.forEach(a -> {
//			logger.info(a.toString() + " Singer: " + 
//				a.getSinger().getFirstName() + " " + 
//				a.getSinger().getLastName());
//		});
//	}
	
//	@Test
//	public void testFindAlbumByTitle() {
//		List<Album> albums = albumService.findByTitle("The");
//		assertTrue(albums.size() > 0);
//		assertEquals(albums.size(), 2);
//		albums.forEach(a -> {
//			logger.info(a.toString() + " Singer: " + 
//				a.getSinger().getFirstName() + " " + 
//				a.getSinger().getLastName());
//		});
//	}
	
//	@Test
//	public void testFindAll() {
//		List<Singer> singers = singerService.findAll();		// Eager fetching vs. Lazy fetching
//		assertTrue(singers.size() == 3);						// Hibernate default: lazy fetching
//		listSingers(singers);
//	}
//
//	@Test
//	public void testFindByFirstName() {
//		List<Singer> singers = singerService.findByFirstName("John");
//		assertTrue(singers.size() == 2);						
//		listSingers(singers);
//	}
//
//	@Test
//	public void testFindByFirstNameAndLastName() {
//		List<Singer> singers = singerService.findByFirstNameAndLastName("John", "Mayer");
//		assertTrue(singers.size() == 1);						
//		listSingers(singers);
//	}

//	@Test
//	public void testFindAllWithAlbums() {
//		List<Singer> singers = singerService.findAllWithAlbums();
//		assertTrue(singers.size() == 3);
//		listSingersWithAlbum(singers);
//	}
//
//	@Test
//	public void testFindById() {
//		Singer singer = singerService.findById(1L);
//		assertNotNull(singer);
//		logger.info(singer.toString());
//		if (singer.getAlbums() != null) {
//			singer.getAlbums().forEach(a -> logger.info("\t" + a.toString()));
//		}
//		if(singer.getInstruments() != null) {
//			singer.getInstruments().forEach(i -> logger.info("\tinstrument: " + i.toString()));
//		}
//	}
	
//	@Test
//	public void testFindAllUntype() {
//		singerSummary.displayAllSingerSummary();
//	}
//	
//	@Test
//	public void testFindAllSingerSummary() {
//		List<SingerSummary> summaries = singerSummaryService.findAll();
//		
//		logger.info("--- 가수 요약 정보");
//		for(SingerSummary summary : summaries) {
//			logger.info("\t" + summary.toString());
//		}
//	}

//	@Test
//	public void testInsert() {
//        Singer singer = new Singer();
//        singer.setFirstName("BB");
//        singer.setLastName("King");
//        singer.setBirthDate(new Date(
//                (new GregorianCalendar(1940, 8, 16)).getTime().getTime()));
//
//        Album album = new Album();
//        album.setTitle("My Kind of Blues");
//        album.setReleaseDate(new java.sql.Date(
//                (new GregorianCalendar(1961, 7, 18)).getTime().getTime()));
//        singer.addAlbum(album);
//
//        album = new Album();
//        album.setTitle("A Heart Full of Blues");
//        album.setReleaseDate(new java.sql.Date(
//                (new GregorianCalendar(1962, 3, 20)).getTime().getTime()));
//        singer.addAlbum(album);
//
//        singerService.save(singer);
//        assertNotNull(singer.getId());
//
//        List<Singer> singers = singerService.findAllWithAlbums();
//        assertEquals(4, singers.size());
//        listSingersWithAlbum(singers);		
//	}
	
//	@Test
//	public void testUpdate() {
//		Singer singer = singerService.findById(1L);
//		assertNotNull(singer);
//		assertEquals("Mayer", singer.getLastName());
//		
//		Album album = singer.getAlbums().stream()
//				.filter(a -> a.getTitle().equals("Battle Studies"))
//				.findFirst().get();
//		assertNotNull(album);
//		
//		singer.setFirstName("John Clayton");
//		singer.removeAlbum(album);
//		singerService.update(singer);
//		
//		listSingersWithAlbum(singerService.findAllWithAlbums());
//	}
	
//	@Test
//	public void testDelete() {
//		Singer singer = singerService.findById(2L);
//		assertNotNull(singer);
//		
//		singerService.delete(singer);
//		
//		listSingersWithAlbum(singerService.findAllWithAlbums());
//	}

//	@Test
//	public void testFindByCriteriaQuery() {
//		List<Singer> singers = singerService.findByCriteriaQuery("John", "Mayer");
//		assertTrue(singers.size() == 1);
//		listSingersWithAlbum(singers);
//	}
	
	private void listSingers(List<Singer> singers) {
		logger.info("--- 가수 목록");
		for (Singer singer : singers) {
			logger.info(singer.toString());
		}
	}
	
	private void listSingerAudites(List<SingerAudit> singers) {
		logger.info("--- 가수 목록");
		for (SingerAudit singer : singers) {
			logger.info(singer.toString());
		}
	}
		
	private void listSingersWithAlbum(List<Singer> singers) {
		logger.info("--- 가수 목록");
		for (Singer singer : singers) {
			logger.info(singer.toString());
			if (singer.getAlbums() != null) {
				singer.getAlbums().forEach(a -> logger.info("\t" + a.toString()));
			}
			if(singer.getInstruments() != null) {
				singer.getInstruments().forEach(i -> logger.info("\tinstrument: " + i.toString()));
			}
		}
	}
	
	@AfterEach
	public void tearDown() {
		context.close();
	}

}
