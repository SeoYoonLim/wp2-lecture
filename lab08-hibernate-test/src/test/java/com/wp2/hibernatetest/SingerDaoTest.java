package com.wp2.hibernatetest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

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

import com.wp2.hibernatetest.config.AppContextConfig;
import com.wp2.hibernatetest.entities.Album;
import com.wp2.hibernatetest.entities.Singer;
import com.wp2.hibernatetest.repository.SingerDao;

public class SingerDaoTest {
	
	private final Logger logger = LoggerFactory.getLogger(getClass());
	
	private GenericApplicationContext context;
	private SingerDao singerDao;
	
	@BeforeEach
	public void setup() {
		context = new AnnotationConfigApplicationContext(AppContextConfig.class);
//		context = new GenericXmlApplicationContext("classpath:config/app-context-config.xml");
		singerDao = context.getBean(SingerDao.class);
		assertNotNull(singerDao);
	}
	
	@AfterEach
	public void tearDown() {
		context.close();
	}
	
//	@Test
//	public void testFindAll() {
//		List<Singer> singers = singerDao.findAll();
//		assertEquals(3, singers.size());
//		listSingers(singers);
//	}
	
//	@Test
//	public void testFindAllWithAlbum() {
//		List<Singer> singers = singerDao.findAllWithAlbum();
//		assertEquals(3, singers.size());
//		listSingersWithAlbum(singers);
//	}
	
//	@Test
//	public void testFindById() {
//		Singer singer = singerDao.findById(1L);
//		assertNotNull(singer);
//		listSingersWithAlbum(List.of(singer));
//	}
	
//	@Test
//	public void testInsert() {
//		Singer singer = new Singer();
//		singer.setFirstName("BB");
//		singer.setLastName("King");
//		singer.setBirthDate(new Date(
//			(new GregorianCalendar(1940, 8, 16)).getTime().getTime()));
//		
//		Album album = new Album();
//		album.setTitle("My kind of Blues");
//		album.setReleaseDate(new Date(
//			(new GregorianCalendar(1961, 7, 18)).getTime().getTime()));
//		singer.addAlbum(album);
//		
//		album = new Album();
//		album.setTitle("A Heart Full of Blues");
//		album.setReleaseDate(new Date(
//			(new GregorianCalendar(1962, 3, 20)).getTime().getTime()));
//		singer.addAlbum(album);
//		
//		singerDao.save(singer);
//		assertNotNull(singer.getId());
//		
//		List<Singer> singers = singerDao.findAllWithAlbum();
//		assertEquals(4, singers.size());
//		listSingersWithAlbum(singers);
//	}
	
//	@Test
//	public void testUpdate() {
//		Singer singer = singerDao.findById(1L);
//		assertNotNull(singer);
//		assertEquals("Mayer", singer.getLastName());
//		
//		Album album = singer.getAlbums().stream()
//				.filter(a -> a.getTitle().equals("Battle Studies"))
//				.findFirst().get();
//		
//		singer.setFirstName("John Clayton");
//		singer.removeAlbum(album);
//		singerDao.update(singer);
//		
//		listSingersWithAlbum(singerDao.findAllWithAlbum());
//	}
	
	@Test
	public void testDelete() {
		Singer singer = singerDao.findById(2L);
		assertNotNull(singer);
		
		singerDao.delete(singer);
		
		listSingersWithAlbum(singerDao.findAllWithAlbum());
	}
	
	private void listSingers(List<Singer> singers) {
		logger.info("--- 가수 목록:");
		singers.forEach(singer -> logger.info(singer.toString()));
	}

	private void listSingersWithAlbum(List<Singer> singers) {
		logger.info("--- 가수 목록(연관 데이터 포함):");
		singers.forEach(singer -> {
			logger.info(singer.toString());
			if (singer.getAlbums() != null) {
				singer.getAlbums().forEach(
					album -> logger.info("\t" + album.toString())
				);
			}
			if (singer.getInstruments() != null) {
				singer.getInstruments().forEach(
					i -> logger.info("\t" + i.toString())
				);
			}
		});
	}
}
