package com.wp2.webboard.member.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class MemberServiceImpl implements MemberService {
	
	@Autowired
	private MemberDAO memberDAO;

	
	@Transactional(readOnly = true)
	@Override
	public List<MemberDO> listMember() throws Exception {
		return memberDAO.listMember();
	}

	@Transactional(readOnly = true)
	@Override
	public MemberDO getMember(MemberDO member) throws Exception {
		return memberDAO.getMember(member);
	}

	@Override
	public int insertMember(MemberDO member) throws Exception {
		return memberDAO.insertMember(member);
	}

	@Override
	public int updateMember(MemberDO member) throws Exception {
		return memberDAO.updateMember(member);
	}

	@Override
	public int deleteMember(MemberDO member) throws Exception {
		return memberDAO.deleteMember(member);
	}

}
