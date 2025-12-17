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

import org.springframework.stereotype.Repository;

//@Repository
public class MemberDAOImpl implements MemberDAO {
	
	private final String LIST_MEMBER = "select * from T_MEMBER order by JOINDATE desc";
	private final String GET_MEMBER = "select * from T_MEMBER where id=?";
	private final String INSERT_MEMBER = "insert into T_MEMBER(ID, PWD, NAME, EMAIL) values(?, ?, ?, ?)";
	private final String UPDATE_MEMBER = "update T_MEMBER set PWD=?, NAME=?, EMAIL=? where ID=?";
	private final String DELETE_MEMBER = "delete from T_MEMBER where ID=?";
	
	private Connection conn = null;
	private PreparedStatement stmt = null;
	private ResultSet rs = null;
	
	private void connect() throws NamingException, SQLException {
		Context envContext = (Context)(new InitialContext()).lookup("java:/comp/env");
		DataSource dataSource = (DataSource)envContext.lookup("jdbc/h2");
		
		conn =  dataSource.getConnection();
	}
	
	private void disconnect() throws SQLException {
		if (rs != null) {
			rs.close();
			rs = null;
		}
		if (stmt != null) {
			stmt.close();
			stmt = null;
		}
		if (conn != null) {
			conn.close();
			conn = null;
		}
	}

	@Override
	public List<MemberDO> listMember() throws Exception {
		List<MemberDO> memberList = null;
		
		try {
			connect();
			
			stmt = conn.prepareStatement(LIST_MEMBER);
			
			rs = stmt.executeQuery();
			
			if (rs.isBeforeFirst()) {
				memberList = new ArrayList<MemberDO>();
				while (rs.next()) {
					MemberDO member = new MemberDO();
					member.setId(rs.getString("ID"));
					member.setPwd(rs.getString("PWD"));
					member.setName(rs.getString("NAME"));
					member.setEmail(rs.getString("EMAIL"));
					member.setJoinDate(rs.getDate("JOINDATE"));
					
					memberList.add(member);
				}
			}
		} catch (NamingException | SQLException e) {
			throw e;
		} finally {
			disconnect();
		}
		
		return memberList;
	}

	@Override
	public MemberDO getMember(MemberDO member) throws Exception {
		MemberDO result = null;
		
		try {
			connect();
			
			stmt = conn.prepareStatement(GET_MEMBER);
			stmt.setString(1, member.getId());

			rs = stmt.executeQuery();
			
			if (rs.next()) {
				result = new MemberDO();
				result.setId(rs.getString("ID"));
				result.setPwd(rs.getString("PWD"));
				result.setName(rs.getString("NAME"));
				result.setEmail(rs.getString("EMAIL"));
				result.setJoinDate(rs.getDate("JOINDATE"));
			}
		} catch (NamingException | SQLException e) {
			throw e;
		} finally {
			disconnect();
		}
		
		return result;
	}

	@Override
	public int insertMember(MemberDO member) throws Exception{
		int result = 0;
		
		try {
			connect();
			
			stmt = conn.prepareStatement(INSERT_MEMBER);
			stmt.setString(1, member.getId());
			stmt.setString(2, member.getPwd());
			stmt.setString(3, member.getName());
			stmt.setString(4, member.getEmail());
			
			result = stmt.executeUpdate();
		} catch (NamingException | SQLException e) {
			throw e;
		} finally {
			disconnect();
		}
		
		return result;
	}

	@Override
	public int updateMember(MemberDO member) throws Exception {
		int result = 0;
		
		try {
			connect();
			
			stmt = conn.prepareStatement(UPDATE_MEMBER);
			stmt.setString(1, member.getPwd());
			stmt.setString(2, member.getName());
			stmt.setString(3, member.getEmail());
			stmt.setString(4, member.getId());
			
			result = stmt.executeUpdate();
		} catch (NamingException | SQLException e) {
			throw e;
		} finally {
			disconnect();
		}
		
		return result;
	}

	@Override
	public int deleteMember(MemberDO member) throws Exception {
		int result = 0;
		
		try {
			connect();
			
			stmt = conn.prepareStatement(DELETE_MEMBER);
			stmt.setString(1, member.getId());
			
			result = stmt.executeUpdate();
		} catch (NamingException | SQLException e) {
			throw e;
		} finally {
			disconnect();
		}
		
		return result;
	}

}
