package lx.edu.springboot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lx.edu.springboot.dao.AddrBookDAO;
import lx.edu.springboot.vo.AddrBookVO;

@Controller
public class AddrBookController {
	
	@Autowired
	ApplicationContext context;

	@Autowired
	AddrBookDAO dao;
	

	
	//과제
	@RequestMapping("/update.do")
	public String update(AddrBookVO vo) throws Exception {	
		
		System.out.println("vo=" + vo);
		dao.updateDB(vo);
		return "redirect:addrbook_list.do";// jsp file name
	}
	
	
	@RequestMapping("/addrbook_edit_form.do")
	public String edit(HttpServletRequest req) throws Exception {
		
		//요청 파라미터에서 abid 꺼냄
		int abId=Integer.parseInt(req.getParameter("abId"));
		//특정 ID 데이터 조회
		AddrBookVO vo = dao.getDB(abId);
		System.out.println("Edit Form: " + vo);
		
		//jsp에 수정대상 데이터 전달
		req.setAttribute("ab", vo);
		return "addrbook_edit_form";
	}
	
		

	@RequestMapping("/insert.do")
	public String insert(AddrBookVO vo) throws Exception {		
		System.out.println(vo);		
		dao.insertDB(vo);
		return "redirect:addrbook_list.do";// jsp file name
	}

	@RequestMapping("/addrbook_form.do")
	public String form() {
		return "addrbook_form";// jsp file name
	}

	
//	  
//	  @RequestMapping("/addrbook_list.do") public String list(HttpServletRequest
//	  req) throws Exception{ List <AddrBookVO> list = dao.getDBList(); //list를 request에 넣는다. 
//	  req.setAttribute("data", list); return "addrbook_list"; }
	
	@RequestMapping("addrbook_list.do")
	public String list(HttpSession session, HttpServletRequest req) throws Exception {
//		if(session.getAttribute("userId")==null) {
//			return "login";
//		}		
		List<AddrBookVO> list = dao.getDBList();
		req.setAttribute("data", list);
		return "addrbook_list";
	}
	
	@RequestMapping("/edit.do")
	public String edit(@RequestParam("abId") int abId, HttpServletRequest req)throws Exception {
		AddrBookVO vo = dao.getDB(abId);
		req.setAttribute("ab", vo);
		return "addrbook_form";// jsp file name
	}


}
