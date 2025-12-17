package com.wp2.webboard.member.service;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

public class MemberRowMapper implements RowMapper<MemberDO> {

	@Override
	public MemberDO mapRow(ResultSet rs, int rowNum) throws SQLException {
		MemberDO result = new MemberDO();
		
		result.setId(rs.getString("ID"));
		result.setPwd(rs.getString("PWD"));
		result.setName(rs.getString("NAME"));
		result.setEmail(rs.getString("EMAIL"));
		result.setJoinDate(rs.getDate("JOINDATE"));
		
		return result;
	}

}
