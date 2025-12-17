package com.wp2.jpatest.config;

import java.util.Properties;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseBuilder;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseType;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.JpaVendorAdapter;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import jakarta.persistence.EntityManagerFactory;

@Configuration
@ComponentScan(basePackages = {"com.wp2.jpatest"})
@EnableTransactionManagement
@EnableJpaRepositories(basePackages = {"com.wp2.jpatest"})
@EnableJpaAuditing(auditorAwareRef = "auditorAwareBean")
public class AppContextConfig {

	private static Logger logger = LoggerFactory.getLogger(AppContextConfig.class);
	
	@Bean
	public DataSource dataSource() {
		try {
			EmbeddedDatabaseBuilder dbBuilder = new EmbeddedDatabaseBuilder();
			return dbBuilder.setType(EmbeddedDatabaseType.H2)
						.addScripts("classpath:sql/schema.sql", "classpath:sql/test-data.sql")
						.build();
		} catch (Exception ex) {
			logger.error("임베디드 DataSource 빈을 생성할 수 없습니다.", ex);
			return null;
		}
	}
	
	@Bean
	public JpaVendorAdapter jpaVendorAdapter() {
		return new HibernateJpaVendorAdapter();
	}
	
	@Bean
	public Properties hibernateProperties() {
		Properties hbnProperties = new Properties();
		hbnProperties.put("hibernate.dialect", "org.hibernate.dialect.H2Dialect");
		hbnProperties.put("hibernate.show_sql", true);
		hbnProperties.put("hibernate.format_sql", true);
		hbnProperties.put("hibernate.use_sql_comment", true);
		hbnProperties.put("hibernate.max_fetch_depath", 3);
		hbnProperties.put("hibernate.jdbc.batch_size", 10);
		hbnProperties.put("hibernate.jdbc.fetch_size", 50);
		hbnProperties.put("org.hibernate.envers.audit_table_suffix", "_H");
		hbnProperties.put("org.hibernate.envers.revision_field_name", "AUDIT_REVISION");
		hbnProperties.put("org.hibernate.envers.revision_type_field_name", "ACTION_TYPE");
		hbnProperties.put("org.hibernate.envers.audit_stratergy", 
				"org.hibernate.envers.stratergy.ValidityAuditStratergy");
		hbnProperties.put("org.hibernate.envers.audit_stratergy_validity_end_rev_field_name", "AUDIT_REVISION_END");
		hbnProperties.put("org.hibernate.envers.audit_stratergy_validity_store_revend_timestamp", "True");
		hbnProperties.put("org.hibernate.envers.audit_stratergy_validity_revend_timestamp_field_name", "AUDIT_REVISION_END_TS");
		return hbnProperties;
	}
	
	@Bean
	public EntityManagerFactory entityManagerFactory() {
		LocalContainerEntityManagerFactoryBean emFactoryBean =
			new LocalContainerEntityManagerFactoryBean();
		emFactoryBean.setDataSource(dataSource());
		emFactoryBean.setJpaProperties(hibernateProperties());
		emFactoryBean.setJpaVendorAdapter(jpaVendorAdapter());
		emFactoryBean.setPackagesToScan("com.wp2.jpatest.entities");
		emFactoryBean.afterPropertiesSet();
		return emFactoryBean.getNativeEntityManagerFactory();
	}
	
	@Bean
	public PlatformTransactionManager transactionManager() {
		return new JpaTransactionManager(entityManagerFactory());
	}
}
