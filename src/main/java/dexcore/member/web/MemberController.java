
package dexcore.member.web;

import java.util.HashMap;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import dexcore.cmmn.service.RoleService;
import dexcore.cmmn.vo.RoleVO;
import dexcore.common.security.SecurityUser;
import dexcore.common.util.SecurityUtil;
import dexcore.common.util.ValidatorUtil;
import dexcore.common.vo.PagingInfo;
import dexcore.member.service.UserAuthService;
import dexcore.member.service.UserRoleService;
import dexcore.member.service.UserService;
import dexcore.member.validate.UserPasswdValidator;
import dexcore.member.vo.UserAuthVO;
import dexcore.member.vo.UserRoleVO;
import dexcore.member.vo.UserVO;

@Controller
public class MemberController {

    @Autowired
    private MessageSource messageSource;

	@Autowired
	private RoleService roleService;
	
	@Autowired
	private UserService userService;

	@Autowired
	private UserRoleService userRoleService;

	@Autowired
	private UserAuthService userAuthService;

	/**
	 * 본사직원(구매,기술) 목록 조회 (협력업체 가입 추천인 조회 용도)
	 * @param _userAuthVO
	 * @param _request
	 * @param _model
	 * @return
	 */
	@GetMapping("/popup/referee/manager/lst.do")
	public String popupRefereeLst(UserAuthVO _userAuthVO, HttpServletRequest _request, ModelMap _model) {

		PagingInfo pagingInfo = new PagingInfo(_userAuthVO);
		pagingInfo.setTotalRecord(userAuthService.userAuthCnt(_userAuthVO));
		pagingInfo.setDataList(userAuthService.userAuthSearchLst(_userAuthVO));
		pagingInfo.setAction("/popup/referee/manager/lst.do");

		_model.addAttribute("pagingInfo", pagingInfo);

		return "popup.auth.le.lst";
	}

	/**
	 * 본사직원(구매,기술) 목록 조회
	 * @param _userAuthVO
	 * @param _request
	 * @param _model
	 * @return
	 */
	@GetMapping({"/popup/auth/manager/lst.do","/popup/auth/le/lst.do"})
	public String popupAuthLst(UserAuthVO _userAuthVO, HttpServletRequest _request, ModelMap _model) {

		String listPath = "popup.auth.le.lst";

		if(_request.getRequestURI().equals("/popup/auth/manager/lst.do")) {
			// 구매담당자 검색일경우 "MANAGER", "ADMIN", "SUPERADMIN" 검색
			_userAuthVO.setAuth("PROC");
			listPath = "popup.auth.manager.lst";
		}
		
		PagingInfo pagingInfo = new PagingInfo(_userAuthVO);
		pagingInfo.setTotalRecord(userAuthService.userAuthCnt(_userAuthVO));
		pagingInfo.setDataList(userAuthService.userAuthSearchLst(_userAuthVO));
		pagingInfo.setAction("/member/user/auth/lst.do");

		_model.addAttribute("pagingInfo", pagingInfo);

		return listPath;
		
	}
	
	
	/**
	 * 본사 직원 조회
	 * @param _userAuthVO
	 * @param _model
	 * @return
	 */
	@GetMapping("/member/user/auth/lst.do")
	public String memberUserAuthLst(UserAuthVO _userAuthVO, ModelMap _model) {
		
		PagingInfo pagingInfo = new PagingInfo(_userAuthVO);
		pagingInfo.setTotalRecord(userAuthService.userAuthCnt(_userAuthVO));
		pagingInfo.setDataList(userAuthService.userAuthSearchLst(_userAuthVO));
		pagingInfo.setAction("/member/user/auth/lst.do");

		_model.addAttribute("pagingInfo", pagingInfo);
		
		return "member.user.auth.lst";
	}

	
	/**
	 * 비밀번호 수정 화면
	 * @param _userVO
	 * @param _model
	 * @return
	 */
	@GetMapping("/member/cmmn/passwd/upd.do")
	public String passwdUpd(UserVO _userVO, ModelMap _model) {

		UserVO userSel = userService.userSel(_userVO);
		
		_model.addAttribute("userSel",	userSel);
		
		return "member.cmmn.passwd.upd";
	}

	
	
	/************************************************************
	** REST API
	*************************************************************/
	@RestController
	public class RestMemberController {

		/**
		 * 사용자 Role 조회
		 * @param _userRoleVO
		 * @param _model
		 * @return
		 */
		@PostMapping("/member/user/role/lst.do")
		public HashMap<String, Object> userRoleLst(UserRoleVO _userRoleVO, ModelMap _model) {
			
			HashMap<String, Object> data = new HashMap<String, Object>();
			
			List<RoleVO> roleLst = (List<RoleVO>)roleService.roleLst(null);
			List<UserRoleVO> userRoleLst = (List<UserRoleVO>)userRoleService.userRoleLst(_userRoleVO);

			data.put("roleLst",			roleLst);
			data.put("userRoleLst",		userRoleLst);
			
			return ValidatorUtil.resultSuccess(1, data);
		}

		/**
		 * 사용자 Role 저장
		 * @param _userRoleVO
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/member/user/role/save.do")
		public HashMap<String, Object> userRoleSaveAJAX(UserRoleVO _userRoleVO, @AuthenticationPrincipal SecurityUser _securityUser) {
			_userRoleVO.setReguser(_securityUser.getUserInfoVO().getUserKey());
			int result = userRoleService.userRoleSave(_userRoleVO);
			return ValidatorUtil.resultSuccess(result);
		}

		
		/**
		 * 비밀번호 변경
		 * @param _userVO
		 * @param _bindingResult
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/member/cmmn/user/passwd.do")
		public HashMap<String, Object> userPasswdAJAX(UserVO _userVO, BindingResult _bindingResult, @AuthenticationPrincipal SecurityUser _securityUser){
			new UserPasswdValidator(messageSource).validate(_userVO, _bindingResult);
			if (_bindingResult.hasErrors()) {
				return ValidatorUtil.resultError(_bindingResult);
			}else{

				int result = 0;
				UserVO userSel = userService.userSel(_userVO);
				if(userSel!=null) {
					_userVO.setPasswd(StringUtils.lowerCase(SecurityUtil.getSecurityMd5(_userVO.getPasswd())));
					_userVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
					result = userService.userPasswdUpd(_userVO);
				}
				
				return ValidatorUtil.resultSuccess(result);
			}
		}

		
		/**
		 * 사용자 로그인 실패 횟수 초기화
		 * @param _userVO
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/member/user/login/number/init.do")
		public HashMap<String, Object> userLoginNumberInitAJAX(UserVO _userVO, @AuthenticationPrincipal SecurityUser _securityUser) {
			_userVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
			int result = userService.userLoginNumberInitUpd(_userVO);
			return ValidatorUtil.resultSuccess(result);
		}

	}

	
}