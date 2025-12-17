package com.wp2.webboard.member.service;

import java.util.List;

public interface MemberService {
	
	public List<MemberDO> listMember() throws Exception;
	public MemberDO getMember(MemberDO member) throws Exception;
	public int insertMember(MemberDO member) throws Exception;
	public int updateMember(MemberDO member) throws Exception;
	public int deleteMember(MemberDO member) throws Exception;
	
}
