package com.wp2.webboard.member.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.wp2.webboard.member.mapper.MemberMapper;

/**
 * MyBatis Mapper를 사용한 회원 관리 DAO 구현체
 * - XML Mapper 방식과 Annotation 방식을 모두 지원
 */
//@Repository
public class MemberDAOByMybatis implements MemberDAO {
	
	@Autowired
	private MemberMapper memberMapper;

	@Override
	public List<MemberDO> listMember() throws Exception {
		return memberMapper.listMember();
	}

	@Override
	public MemberDO getMember(MemberDO member) throws Exception {
		return memberMapper.getMember(member);
	}

	@Override
	public int insertMember(MemberDO member) throws Exception {
		return memberMapper.insertMember(member);
	}

	@Override
	public int updateMember(MemberDO member) throws Exception {
		return memberMapper.updateMember(member);
	}

	@Override
	public int deleteMember(MemberDO member) throws Exception {
		return memberMapper.deleteMember(member);
	}

}

