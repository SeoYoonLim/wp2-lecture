package com.wp2.webboard.member.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class MemberServiceImpl implements MemberService {
	
	@Autowired
	private MemberRepository memberRepository;

	@Transactional(readOnly = true)
	@Override
	public List<MemberDO> listMember() throws Exception {
		return memberRepository.findAll();
	}

	@Transactional(readOnly = true)
	@Override
	public MemberDO getMember(MemberDO member) throws Exception {
		return memberRepository.findById(member.getId()).orElse(null);
	}

	@Override
	public int insertMember(MemberDO member) throws Exception {
		if (memberRepository.existsById(member.getId())) {
			return 0;
		}
		memberRepository.save(member);
		return 1;
	}

	@Override
	public int updateMember(MemberDO member) throws Exception {
		if (!memberRepository.existsById(member.getId())) {
			return 0;
		}
		memberRepository.save(member);
		return 1;
	}

	@Override
	public int deleteMember(MemberDO member) throws Exception {
		if (!memberRepository.existsById(member.getId())) {
			return 0;
		}
		memberRepository.deleteById(member.getId());
		return 1;
	}

}
