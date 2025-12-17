package com.wp2.webboard.member.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class MemberDAOBySpringJDBC implements MemberDAO {
	
	private final String LIST_MEMBER = "select * from T_MEMBER order by JOINDATE desc";
	private final String GET_MEMBER = "select * from T_MEMBER where id=?";
	private final String INSERT_MEMBER = "insert into T_MEMBER(ID, PWD, NAME, EMAIL) values(?, ?, ?, ?)";
	private final String UPDATE_MEMBER = "update T_MEMBER set PWD=?, NAME=?, EMAIL=? where ID=?";
	private final String DELETE_MEMBER = "delete from T_MEMBER where ID=?";
	
	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Override
	public List<MemberDO> listMember() throws Exception {
		return jdbcTemplate.query(LIST_MEMBER, new MemberRowMapper());
	}

	@Override
	public MemberDO getMember(MemberDO member) throws Exception {
		return jdbcTemplate.queryForObject(GET_MEMBER, 
				new MemberRowMapper(), member.getId());
	}

	@Override
	public int insertMember(MemberDO member) throws Exception{
		return jdbcTemplate.update(INSERT_MEMBER, 
				member.getId(), member.getPwd(), member.getName(), member.getEmail());
	}

	@Override
	public int updateMember(MemberDO member) throws Exception {
		return jdbcTemplate.update(UPDATE_MEMBER, 
				member.getPwd(), member.getName(), member.getEmail(), member.getId());
	}

	@Override
	public int deleteMember(MemberDO member) throws Exception {
		return jdbcTemplate.update(DELETE_MEMBER, member.getId());
	}

}
