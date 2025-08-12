package dexcore.common.config.interceptor;


import java.util.Iterator;
import java.util.List;
import java.util.Optional;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dexcore.project.service.ProjectApiService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.ModelAndViewDefiningException;

import dexcore.cmmn.service.MenuRoleService;
import dexcore.cmmn.service.MenuService;
import dexcore.cmmn.vo.MenuRoleVO;
import dexcore.cmmn.vo.MenuVO;
import dexcore.common.util.HttpUtil;

@Service
@Slf4j
public class MenuInterceptor implements HandlerInterceptor {

	@Autowired
	private MenuService menuService;
	
	@Autowired
	private MenuRoleService menuRoleService;

	@Autowired
	private ProjectApiService projectApiService;

	@Override
	public boolean preHandle(HttpServletRequest _req, HttpServletResponse _res, Object _handler)
			throws Exception {

		/**
		 * 지정된 컨트롤러의 동작 이전에 수행할 동작 (사전 제어).
		 */

		String mnId = _req.getParameter("mnId");

		// spring security session을 체크하지 않을 url 리스트
	    String[] AUTH_WHITELIST = {
				"/security/csrf/token.do"				,
				"/cmmn/error.do"						,
				"/cmmn/file/upload.do"					,
				"/sign/loginForm.do"					,
				"/sign/denied.do"						,
				"/sign/register/form.do"				,
				"/sign/register/ins.do"					,
				"/sign/register/id/check.do"			,
				"/sign/password/mail.do",
				"/sign/password/codeChek.do",
				"/sign/password/upd.do",
				"/sign/passwordUpd.do"					,
				"/cmmn/file/download.do"				,
				"/project/bidding/api/ins.do"			,
				"/project/contract/api/ins.do"			,
				"/project/contract/change/api/ins.do"	,
				"/sign/sso.do"							,
				"/api/get/text/editor.do"				,
				"/project/contract/cancel/api/upd.do"	,
				"/getCsrfToken.do"						,
				"/s/i/g/n/l/o/g/i/n/t/e/s/t.do"			,
				"/s/i/g/n/l/o/g/i/n.do"					,
				"/cmmn/file/api/**",
				"/sendMailTest.do",
				"/run/scheduler/manually.do",
				"/sign/register/help.do",
				"/pdf/manual/public/**",
				"/security/sel.do",
				"/popup/referee/manager/lst.do",
        };

		if(StringUtils.isEmpty(mnId)) {
			/**
			 * 메뉴 아이디가 없을 경우 
			 */
			boolean check = false;
			for(int i=0;i<AUTH_WHITELIST.length;i++) {
				if(AUTH_WHITELIST[i].equals(_req.getRequestURI())) {
					check = true;
				}
				//TODO: 조건 수정 必
				if(AUTH_WHITELIST[i].contains("**")) {
					if(_req.getRequestURI().contains(AUTH_WHITELIST[i].replace("**", ""))) {
						check = true;
					}
				}
			}
			Authentication auth = SecurityContextHolder.getContext().getAuthentication();
			String reqURI = _req.getRequestURI().toString();

			// api요청 시 logincode 검증부 TODO: 조건 수정 必
			if (reqURI.contains("/api/") && !reqURI.contains("view.do")) {
				// api 요청일경우
				String logincode = _req.getHeader("logincode");
				String validateErrorCode = projectApiService.validateLogincode(logincode);

				if(Optional.ofNullable(validateErrorCode).isPresent()) {
					ModelAndView mav = new ModelAndView("jsonView");
					mav.addObject("ResultType", "Error");
					mav.addObject("ValueType", "String");

					switch (validateErrorCode) {
						case "over":
							mav.addObject("Value", "logincode is expired");
							break;
						case "notMatched":
							mav.addObject("Value", "logincode is invalid");
							break;
					}
					throw new ModelAndViewDefiningException(mav);
				}
			}

			if(!check) {
				
				/**
				 * 예외 사이트가 아닐 경우, 권한 없음(오류)
				 */
				ModelAndView modelAndView = null;
				if(_req.getMethod().toUpperCase().equals("GET")) {
					/*
					 * GET 방식
					 */
					modelAndView = new ModelAndView("redirect:/sign/denied.do");
				}else {
					/*
					 * POST 방식
					 */
					modelAndView = new ModelAndView("jsonView");
					modelAndView.addObject("ResultType", "Error");
					modelAndView.addObject("ValueType", "String");
					modelAndView.addObject("Value", "UnAuthorized User");
				}
				throw new ModelAndViewDefiningException(modelAndView);
			}
		}else {

			/**
			 * 메뉴 아이디가 있을 경우, 사용자 권한 체크
			 */
			int menuCmmnCnt = 0;
			String[] arrRoles = null;
			Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
	
			MenuRoleVO menuRoleVO = new MenuRoleVO();
			menuRoleVO.setMenuId(mnId);

			if(authentication!=null) {
				int index = 0;
				arrRoles = new String[authentication.getAuthorities().size()];
				Iterator<? extends GrantedAuthority> iter = authentication.getAuthorities().iterator(); 
				while (iter.hasNext()) { 
					GrantedAuthority auth = iter.next(); 
					arrRoles[index++] = auth.getAuthority().replace("ROLE_", "");
				}

				menuRoleVO.setArrRoles(arrRoles);

				menuCmmnCnt = menuRoleService.menuRoleCnt(menuRoleVO);

			}
			
			if(menuCmmnCnt == 0) {
				
				ModelAndView modelAndView = null;
				if(_req.getMethod().toUpperCase().equals("GET")) {
					/*
					 * GET 방식
					 */
					modelAndView = new ModelAndView("redirect:/sign/denied.do");
				}else {
					/*
					 * POST 방식
					 */
					modelAndView = new ModelAndView("jsonView");
					modelAndView.addObject("ResultType", "Error");
					modelAndView.addObject("ValueType", "String");
					modelAndView.addObject("Value", "UnAuthorized User");
				}
				/**
				 * Exception 호출하면 PreHandle 넘어가지 않음
				 */
				throw new ModelAndViewDefiningException(modelAndView);
			}
			
		}
		
		return HandlerInterceptor.super.preHandle(_req, _res, _handler);
	}

	@Override
	public void postHandle(HttpServletRequest _req, HttpServletResponse _res, Object _handler, ModelAndView modelAndView) throws Exception {

		/**
		 * 지정된 컨트롤러의 동작 이후에 처리할 동작 (사후 제어).
		 */

		String mnId = _req.getParameter("mnId");

		// spring security session을 체크하지 않을 url 리스트
	    String[] AUTH_WHITELIST = {
				"/sign/login.do"						,
				"/sign/loginForm.do"					,
				"/sign/register/form.do"				,
				"/sign/register/ins.do"					,
				"/sign/register/id/check.do"			,
				"/sign/password/mail.do",
				"/sign/password/codeChek.do",
				"/sign/password/upd.do",
				"/sign/passwordUpd.do"					,
				"/cmmn/file/upload.do"					,
				"/cmmn/file/download.do"				,
				"/project/bidding/api/ins.do"			,
				"/project/contract/api/ins.do"			,
				"/project/contract/change/api/ins.do"	,
				"/sign/sso.do"							,
				"/api/get/text/editor.do"				,
				"/project/contract/cancel/api/upd.do"   ,
				"/getCsrfToken.do"						,
				"/s/i/g/n/l/o/g/i/n/t/e/s/t.do"			,
				"/s/i/g/n/l/o/g/i/n.do"					,
				"/cmmn/file/api/**",
				"/sendMailTest.do",
				"/run/scheduler/manually.do",
				"/sign/register/help.do",
				"/pdf/manual/public/**",
				"/security/sel.do",
				"/popup/referee/manager/lst.do",
        };
	    
		String[] arrRoles = null;
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

		if(authentication!=null) {
			int index = 0;
			arrRoles = new String[authentication.getAuthorities().size()];
			Iterator<? extends GrantedAuthority> iter = authentication.getAuthorities().iterator(); 
			while (iter.hasNext()) { 
				GrantedAuthority auth = iter.next(); 
				arrRoles[index++] = auth.getAuthority().replace("ROLE_", "");
			}
		}
		
		if(_req.getMethod().toUpperCase().equals("GET")) {

			boolean check = false;
			for(int i=0;i<AUTH_WHITELIST.length;i++) {
				if(AUTH_WHITELIST[i].equals(_req.getRequestURI())) {
					check = true;
				}
			}			
			
			if(!check) {
			
				/**
				 * 레이아웃 메뉴 조회
				 */
				
				MenuVO menuVO = new MenuVO();
				menuVO.setArrRoles(arrRoles);
	
				List<MenuVO> menuCmmnLst = null;
				
				if(arrRoles !=null ) {
					menuCmmnLst = (List<MenuVO>)menuService.menuCmmnLst(menuVO);
				}
				
				// Menu ID가 있을 경우 하위 레벨 조회
				if(StringUtils.isNotEmpty(mnId)) {
					menuVO.setMnId(mnId);
					List<MenuVO> menuCmmnDepthLst = (List<MenuVO>)menuService.menuCmmnDepthLst(menuVO);
					modelAndView.addObject("menuCmmnDepthLst", menuCmmnDepthLst);
				}
				
				modelAndView.addObject("menuCmmnLst", menuCmmnLst);
				modelAndView.addObject("commonParam", HttpUtil.getCommonParam(_req));
			
			}
		}
		
		
		HandlerInterceptor.super.postHandle(_req, _res, _handler, modelAndView);
	}
	
}
