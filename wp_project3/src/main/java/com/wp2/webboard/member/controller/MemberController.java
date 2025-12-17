package com.wp2.webboard.member.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.SessionAttributes;

import com.wp2.webboard.member.service.MemberDO;
import com.wp2.webboard.member.service.MemberService;

@Controller
@RequestMapping("/member/*")
@SessionAttributes({"member"})
public class MemberController {
	
	@Autowired
	private MemberService memberService;
	
	@GetMapping("list")
	public String list(Model model) {
		System.out.println("============ MemberController.list() called ============");
		try {
			List<MemberDO> memberList = memberService.listMember();
			
			model.addAttribute("memberList", memberList);
			String viewName = "member/listMembers";
			System.out.println("============ Returning view name: " + viewName + " ============");
			return viewName;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.out.println("============ Exception occurred, returning error ============");
			return "error";
		}			
	}
	
	@GetMapping("join")
	public String join() {
		return "member/joinForm";
	}

	@PostMapping("insert")
//	public String insert(@ModelAttribute MemberDO newMember) {
	public String insert(MemberDO newMember) {
		String viewName = null;

		try {
			memberService.insertMember(newMember);
			
			viewName="redirect:list";
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return viewName;
	}

	@GetMapping("update_form")
	public String updateForm(@RequestParam("id") String id, Model model) {
		String viewName = null;

		try {
			MemberDO member = new MemberDO();
			member.setId(id);
			
			member = memberService.getMember(member);
			
			model.addAttribute("member", member);				
			viewName="member/updateForm";
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return viewName;
	}

	@PostMapping("update")
	public String update(
		@RequestParam("id") String id,
		@RequestParam("pwd") String pwd,
		@RequestParam("name") String name,
		@RequestParam("email") String email
	) {
		String viewName = null;

		try {
			MemberDO member = new MemberDO();
			member.setId(id);
			member.setPwd(pwd);
			member.setName(name);
			member.setEmail(email);
			
			memberService.updateMember(member);
			
			viewName="redirect:list";
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return viewName;
	}

	@RequestMapping("delete")
	public String delete(@RequestParam("id") String id) {
		String viewName = null;

		try {
			MemberDO member = new MemberDO();
			member.setId(id);
			
			memberService.deleteMember(member);
			
			viewName="redirect:list";
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return viewName;
	}
	
	@GetMapping("login")
	public String loginForm() {
		return "member/loginForm";
	}

	@PostMapping("login")
	public String autheticate(
		@RequestParam("id") String id, 
		@RequestParam("pwd") String pwd,
		Model model
	) {
		String viewName = null;
		
		try {
			MemberDO member = new MemberDO();
			member.setId(id);
			
			member = memberService.getMember(member);
			
			if (member != null && pwd.equals(member.getPwd())) {
				model.addAttribute("member", member);			
				viewName = "redirect:../board/listArticles";
			}
			else {
				String script = " alert('사용자 아이디 또는 비밀번호가 맞지 않습니다.');"
							+ " history.get(-1);";
				model.addAttribute("script", script);			
				viewName = "script_only";
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return viewName;
	}

}
