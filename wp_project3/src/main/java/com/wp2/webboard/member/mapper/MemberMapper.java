package com.wp2.webboard.member.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import com.wp2.webboard.member.service.MemberDO;

@Mapper
public interface MemberMapper {
	
	/**
	 * 모든 회원 목록을 조회합니다.
	 * @return 회원 목록
	 * @throws Exception
	 */
	@Select("SELECT * FROM T_MEMBER ORDER BY JOINDATE DESC")
	public List<MemberDO> listMember() throws Exception;
	
	/**
	 * ID로 특정 회원을 조회합니다.
	 * @param member 조회할 회원 정보
	 * @return 회원 정보
	 * @throws Exception
	 */
	@Select("SELECT * FROM T_MEMBER WHERE ID = #{id}")
	public MemberDO getMember(MemberDO member) throws Exception;
	
	/**
	 * 새로운 회원을 등록합니다.
	 * @param member 등록할 회원 정보
	 * @return 영향받은 행의 수
	 * @throws Exception
	 */
	@Insert("INSERT INTO T_MEMBER(ID, PWD, NAME, EMAIL) VALUES(#{id}, #{pwd}, #{name}, #{email})")
	public int insertMember(MemberDO member) throws Exception;
	
	/**
	 * 회원 정보를 수정합니다.
	 * @param member 수정할 회원 정보
	 * @return 영향받은 행의 수
	 * @throws Exception
	 */
	@Update("UPDATE T_MEMBER SET PWD = #{pwd}, NAME = #{name}, EMAIL = #{email} WHERE ID = #{id}")
	public int updateMember(MemberDO member) throws Exception;
	
	/**
	 * 회원을 삭제합니다.
	 * @param member 삭제할 회원 정보
	 * @return 영향받은 행의 수
	 * @throws Exception
	 */
	@Delete("DELETE FROM T_MEMBER WHERE ID = #{id}")
	public int deleteMember(MemberDO member) throws Exception;
	
}

