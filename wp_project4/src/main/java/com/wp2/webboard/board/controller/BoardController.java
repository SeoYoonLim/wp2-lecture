package com.wp2.webboard.board.controller;

import java.io.File;
import java.util.List;
import java.util.Map;

import org.apache.commons.io.FileUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

import com.wp2.webboard.board.service.ArticleDO;
import com.wp2.webboard.board.service.BoardService;
import com.wp2.webboard.member.service.MemberDO;

@Controller
@RequestMapping("/board/")
public class BoardController {

//	@Autowired
//	private MultipartResolver multipartResolver;
	
	@Autowired
	private BoardService boardService;

	@Value("${board.articleImageRepo}")
	private String articleImageRepo;
	@Value("${board.articlesPerPage}")
	private int articlesPerPage;
	@Value("${board.pagesPerSection}")
	private int pagesPerSection;

	@ModelAttribute
	public void boardModelAttributes(Model model) {
		model.addAttribute("articlesPerPage", articlesPerPage);
		model.addAttribute("pagesPerSection", pagesPerSection);
	}
	
	@RequestMapping(value={"", "/", "listArticles"})
	public String listArticles(
			@RequestParam(name = "section", required = false)String _section, 
			@RequestParam(name = "page", required = false)String _page,
			@RequestParam(name = "searchType", required = false) String searchType,
			@RequestParam(name = "keyword", required = false) String keyword,
			Model model) {
		String viewName = null;
		
		int section = (_section != null && !_section.isBlank()) ? Integer.parseInt(_section) : 1;
		int page = (_page != null && !_page.isBlank()) ? Integer.parseInt(_page) : 1;
		
		try {
			Map<String, Object> articlePageMap = 
				boardService.listArticles(section, page, articlesPerPage, searchType, keyword);
//			System.out.println("Article Page Map: " + articlePageMap);
			
			model.addAttribute("articlePageMap", articlePageMap);
			model.addAttribute("searchType", searchType);
			model.addAttribute("keyword", keyword);
			
			int totalArticles = (Integer)articlePageMap.get("totalArticles");
			int totalPages = Math.floorDiv(totalArticles, articlesPerPage)
						   + (Math.floorMod(totalArticles, articlesPerPage) > 0 ? 1 : 0);
			int totalSections = Math.floorDiv(totalPages, pagesPerSection)
					       + (Math.floorMod(totalPages, pagesPerSection) > 0 ? 1: 0);
						
			model.addAttribute("totalPages", totalPages);
			model.addAttribute("totalSections", totalSections);
			
			viewName = "board/listArticles";
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return viewName;
	}
	
	@GetMapping("viewArticle")
	public String viewArticle(
			@RequestParam(name = "articleNO", required = false) String articleNO, 
			Model model) {
		String viewName = null;
		
		boolean isSuccessful = (articleNO != null) && !articleNO.isBlank();
		
		if (isSuccessful) {
			ArticleDO article = new ArticleDO();
			article.setArticleNO(Integer.parseInt(articleNO));
			
			try {
				article = boardService.getArticle(article);
				
				if (article != null) {
					model.addAttribute("article", article);
					viewName ="board/viewArticle";						
				}
				else {
					isSuccessful = false;
				}
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		if(!isSuccessful) {
			model.addAttribute("alertMessage", "선택한 게시물이 존재하기 않습니다.");
//			model.addAttribute("redirectionUrl", request.getContextPath()+ "/board/listArticles");
			model.addAttribute("redirectionUrl", "listArticles");
			viewName = "alertAndRedirect";
		}
		
		return viewName;
	}
	
	@GetMapping("articleForm")
	public String articleForm() {
		return  "board/articleForm";		
	}
	
	@PostMapping("addArticle")
//	public String addArticle(HttpServletRequest request) {
	public String addArticle(
			@RequestPart("imageFileName") MultipartFile imageFile, 
			@RequestParam("title") String title,
			@RequestParam("content") String content,
			@RequestAttribute("member") MemberDO member,
			Model model) {
		String viewName = null;

//        if (!multipartResolver.isMultipart(request))
//        	return viewName;
//        
//        MultipartHttpServletRequest multipartRequest =
//        	multipartResolver.resolveMultipart(request);
        
//        MultipartFile imageFile = request.getFile("imageFileName");
		
		ArticleDO article = new ArticleDO();
		article.setTitle(title);
		article.setContent(content);
		article.setImageFileName(imageFile.getOriginalFilename());
		article.setParentNO(0);
		article.setId(member.getId());
		
		try {
			int articleNO = boardService.insertArticle(article);
			
			if (articleNO != 0) {
				if (imageFile != null && !imageFile.isEmpty()) {
					File destDir = new File(articleImageRepo + File.separator + articleNO);
					destDir.mkdirs();
					
					imageFile.transferTo(new File(destDir.getPath() + File.separator + imageFile.getOriginalFilename()));
					// System.out.println("Uploaded: " + file.getOriginalFilename());
				}
			
				model.addAttribute("alertMessage", "새 게시글을 추가하였습니다.");
				model.addAttribute("redirectionUrl", "listArticles");
				viewName = "alertAndRedirect";
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return viewName;
	}
	
	@PostMapping("modifyArticle")
	public String modifyArticle(
			@RequestPart("imageFileName") MultipartFile imageFile, 
			@RequestParam("articleNO") int articleNO,
			@RequestParam("originalFileName") String originalFileName,
			@RequestParam("title") String title,
			@RequestParam("content") String content,
			Model model) {
		String viewName = null;
		
		String newImageFileName = imageFile.getOriginalFilename();
		ArticleDO article = new ArticleDO();
		article.setArticleNO(articleNO);
		article.setTitle(title);
		article.setContent(content);
		article.setImageFileName(newImageFileName);
		
		try {
			boardService.updateArticle(article);
			
			if (imageFile != null && !imageFile.isEmpty() 
					&& !newImageFileName.equals(originalFileName)) {
				File destDir = new File(articleImageRepo + File.separator + articleNO);
				destDir.mkdirs();

				imageFile.transferTo(new File(destDir.getPath() + File.separator + newImageFileName));
				// System.out.println("Uploaded: " + newImageFileName);
				
				File oldFile = new File(articleImageRepo + File.separator + articleNO + File.separator + originalFileName);
				oldFile.delete();
			}
							
			model.addAttribute("alertMessage", "게시글을 수정하였습니다.");
			model.addAttribute("redirectionUrl", "viewArticle?articleNO=" + articleNO);
			viewName = "alertAndRedirect";
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return viewName;
	}
	
	@RequestMapping("removeArticle")
	public String removeArticle(
			@RequestParam("articleNO") int articleNO,
			Model model) {
		String viewName = null;
				
		ArticleDO article = new ArticleDO();
		article.setArticleNO(articleNO);
		
		try {
			// remove article data from DB
			List<Integer> articleList = boardService.removeArticle(article);
			
			// remove attached files from repository
			if (articleList != null && articleList.size() > 0) {
				for (int _articleNO : articleList) {
					File imgDir = new File(articleImageRepo + File.separator + _articleNO);
					if (imgDir.exists()) {
						FileUtils.deleteDirectory(imgDir);
					}						
				}
			}

			// send response data
			model.addAttribute("alertMessage", "게시글을 삭제하였습니다.");
			model.addAttribute("redirectionUrl", "listArticles");
			viewName = "alertAndRedirect";
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return viewName;		
	}
	
	@RequestMapping("replyForm")
//	public String replyForm(@RequestParam("parentNO") int parentNO, Model model) {
//		model.addAttribute("parentNO", parentNO);
//		return  "board/replyForm";
//	}
	public String replyForm(@ModelAttribute("parentNO") String parentNO) {
		return  "board/replyForm";
	}
	
	@PostMapping("addReply")
	public String addReply(
			@RequestPart("imageFileName") MultipartFile imageFile, 
			@RequestParam("parentNO") int parentNO,
			@RequestParam("title") String title,
			@RequestParam("content") String content,
			@RequestAttribute("member") MemberDO member,
			Model model) {
		String viewName = null;
		
		ArticleDO article = new ArticleDO();
		article.setTitle(title);
		article.setContent(content);
		article.setImageFileName(imageFile.getOriginalFilename());
		article.setParentNO(parentNO);
		article.setId(member.getId());
		
		try {
			// add reply data to DB
			int articleNO = boardService.addReply(article);
			
			// create image folder and move image file for reply article
			if (articleNO != 0) {
				if (imageFile != null && !imageFile.isEmpty()) {
					File destDir = new File(articleImageRepo + File.separator + articleNO);
					destDir.mkdirs();
					
					imageFile.transferTo(new File(destDir.getPath() + File.separator + imageFile.getOriginalFilename()));
				}

				// send response data
				model.addAttribute("alertMessage", "답글을 추가하였습니다.");
				model.addAttribute("redirectionUrl", "listArticles");
				viewName = "alertAndRedirect";
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return viewName;		
	}
	
}

