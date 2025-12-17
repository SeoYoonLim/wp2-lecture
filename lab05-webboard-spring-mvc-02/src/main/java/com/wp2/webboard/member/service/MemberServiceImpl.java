package com.wp2.webboard.member.service;

import java.util.List;

public class MemberServiceImpl implements MemberService {
	
	private MemberDAO memberDAO = new MemberDAOImpl();

	@Override
	public List<MemberDO> listMember() throws Exception {
		return memberDAO.listMember();
	}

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
