package com.wp2.springdatajpatest.entity;

import org.hibernate.envers.RevisionListener;
import org.springframework.stereotype.Component;

@Component
public class CustomRevisionEntityListener implements RevisionListener {

	@Override
	public void newRevision(Object revisionEntity) {
		//
		// get adminId info...
		//
		Long adminId = 100L;
		
		CustomRevisionEntity customRevisionEntity = (CustomRevisionEntity)revisionEntity;
		customRevisionEntity.setAdminId(adminId);
	}

}
