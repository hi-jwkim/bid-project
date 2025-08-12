package dexcore.main.web;


import java.util.HashMap;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import dexcore.bbs.service.BbsService;
import dexcore.bbs.vo.BbsSearchVO;
import dexcore.cmmn.service.CodeService;
import dexcore.cmmn.vo.CodeVO;
import dexcore.common.security.SecurityUser;
import dexcore.common.util.ValidatorUtil;
import dexcore.member.service.UserCompanySearchService;
import dexcore.member.vo.UserCompanySearchVO;
import dexcore.project.service.ProjectBidService;
import dexcore.project.service.ProjectContractService;
import dexcore.project.vo.ProjectBidSearchVO;
import dexcore.project.vo.ProjectContractSearchVO;

@Slf4j
@Controller
public class MainController {

	@Autowired
	private BbsService bbsService;

	@Autowired
	private CodeService codeService;

	@Autowired
	private ProjectBidService projectBidService;

	@Autowired
	private ProjectContractService projectContractService;

	@Autowired
	private UserCompanySearchService userCompanySearchService;

	/**
	 * 메인 페이지
	 * @param model
	 * @return
	 */
	@GetMapping("/main/main.do")
	public String mainMain(HttpServletRequest _request, ModelMap _model, @AuthenticationPrincipal SecurityUser _securityUser) {
		
		
		HttpSession session		= _request.getSession();

		/**
		 * 협력업체 신청 내역
		 */
		List<CodeVO> codeLst = codeService.codeLst(new CodeVO("PROJECT,USER".split(","), "APPROVAL,COMPANY_TYPE,COMPANY_FOREGIN,BIZ_STATE,BID_TYPE,BID_STATE,MONETARY_UNIT".split(",")));

		UserCompanySearchVO userCompanySearchVO = new UserCompanySearchVO();

		// 일반직원(추천인)인지 관리자인지 체크
		boolean refereeCheck = false;
		for(int i=0;i<_securityUser.getUserInfoVO().getArrUserRole().length;i++) {
			if(_securityUser.getUserInfoVO().getArrUserRole()[i].equals("USER")) {
				refereeCheck = true;
			}
		}
		String[] arrApproval;
		if(refereeCheck){
			arrApproval = new String[]{"05", "06", "07", "08"};
			userCompanySearchVO.setRefUno(_securityUser.getUserInfoVO().getUno());
		}else{
			arrApproval = new String[]{"01", "02", "04", "05", "06", "07", "08"};
		}
//		String[] arrApproval = {"01","02","04"};

		userCompanySearchVO.setFirstIndex(1);
		userCompanySearchVO.setLastIndex(3);
		userCompanySearchVO.setArrApproval(null);
		userCompanySearchVO.setArrApproval(arrApproval);
		List<UserCompanySearchVO> userCompanySearchLst = userCompanySearchService.userCompanySearchLst(userCompanySearchVO);
		

		/**
		 * 나의 진행중인 입찰
		 */
		ProjectBidSearchVO projectBidSearchVO			= new ProjectBidSearchVO();
		ProjectContractSearchVO projectContractSearchVO = new ProjectContractSearchVO();

		
		boolean authCheck = false;
		boolean managerCheck = false;
		boolean companyCheck = false;
		if(_securityUser.getUserInfoVO().getArrUserRole() != null) {
			for(int i=0;i<_securityUser.getUserInfoVO().getArrUserRole().length;i++) {
				if(_securityUser.getUserInfoVO().getArrUserRole()[i].equals("SUPERADMIN") || _securityUser.getUserInfoVO().getArrUserRole()[i].equals("ADMIN")) {
					authCheck = true;
					projectBidSearchVO.setUno(_securityUser.getUserInfoVO().getUno());
					projectContractSearchVO.setUno(_securityUser.getUserInfoVO().getUno());
				}
				if(_securityUser.getUserInfoVO().getArrUserRole()[i].equals("MANAGER")) {
					managerCheck = true;
					projectBidSearchVO.setUno(_securityUser.getUserInfoVO().getUno());
					projectContractSearchVO.setUno(_securityUser.getUserInfoVO().getUno());
				}
				if(_securityUser.getUserInfoVO().getArrUserRole()[i].equals("COMPANY")) {
					companyCheck = true;
					projectBidSearchVO.setCno(_securityUser.getUserInfoVO().getCno());
					projectContractSearchVO.setCno(_securityUser.getUserInfoVO().getCno());
				}
			}
		}

		
		/**
		 * 진행중인 입찰
		 * admin, manager 는 자기가 작성한 것만 나와야함
		 * company는 업체 등록한것만 나와야함
		 */
		projectBidSearchVO.setSearchBidStateType("ongoing");
		projectBidSearchVO.setSearchAuthCheck(authCheck);
		projectBidSearchVO.setSearchManagerCheck(managerCheck);
		projectBidSearchVO.setSearchCompanyCheck(companyCheck);
		projectBidSearchVO.setLeUno(_securityUser.getUserInfoVO().getUno());
		projectBidSearchVO.setCreateUno(_securityUser.getUserInfoVO().getUno());
		if(session.getAttribute("mainProjectJno")!=null) {
			projectBidSearchVO.setSettingJno(Integer.parseInt(String.valueOf(session.getAttribute("mainProjectJno"))));
		}
			
		projectBidSearchVO.setFirstIndex(1);
		projectBidSearchVO.setLastIndex(3);
		List<ProjectBidSearchVO> projectBidSearchLst = projectBidService.projectBidSearchLst(projectBidSearchVO);			

		
		
		/**
		 * 공지사항
		 */
		BbsSearchVO bbsSearchVO = new BbsSearchVO();
		bbsSearchVO.setFirstIndex(1);
		bbsSearchVO.setLastIndex(3);
		bbsSearchVO.setTbl("352bfcd9-e062-451b-8a37-69f74cab7187");
		List<BbsSearchVO> bbsSearchLst = bbsService.bbsSearchLst(bbsSearchVO);
		
		
		/**
		 * 진행중인 계약
		 * admin, manager 는 자기가 작성한 것만 나와야함
		 * company는 업체 등록한것만 나와야함
		 */
		projectContractSearchVO.setSearchAuthCheck(authCheck);
		projectContractSearchVO.setSearchManagerCheck(managerCheck);
		projectContractSearchVO.setSearchCompanyCheck(companyCheck);
		projectContractSearchVO.setSearchContractStateType("ongoing");
		if(session.getAttribute("mainProjectJno")!=null) {
			projectContractSearchVO.setSettingJno(Integer.parseInt(String.valueOf(session.getAttribute("mainProjectJno"))));
		}

		projectContractSearchVO.setFirstIndex(1);
		projectContractSearchVO.setLastIndex(3);
		List<ProjectContractSearchVO> projectContractSearchLst = projectContractService.projectContractSearchLst(projectContractSearchVO);
		
		_model.addAttribute("codeLst",					codeLst);
		_model.addAttribute("userCompanySearchLst",		userCompanySearchLst);
		_model.addAttribute("projectBidSearchLst",		projectBidSearchLst);
		_model.addAttribute("projectContractSearchLst",	projectContractSearchLst);
		_model.addAttribute("bbsSearchLst",				bbsSearchLst);
		
		return "main.main";
	}

	
	
	
	/******************************************************************
	 ******************************************************************
	 ******************************************************************
	 ******************************************************************
	 *** RestController 
	 ******************************************************************
	 ******************************************************************
	 ******************************************************************
	 ******************************************************************/
	
	@RestController
	public class RestMainController {

		/**
		 * 프로젝트 설정
		 *
		 * @param _request
		 * @return
		 */
		@PostMapping("/main/project/setting.do")
		public HashMap<String, Object> mainProjectSettingAJAX(HttpServletRequest _request){
			try {
				String mainProjectJno		= _request.getParameter("mainProjectJno");
				String mainProjectNm		= _request.getParameter("mainProjectNm");
				String mainProjectCancel	= _request.getParameter("mainProjectCancel");

				HttpSession session = _request.getSession();

				if(StringUtils.defaultString(mainProjectCancel).equals("Y")) {
					session.removeAttribute("mainProjectJno");
					session.removeAttribute("mainProjectNm");
				}else {
					if(StringUtils.defaultString(mainProjectJno).equals("") && StringUtils.defaultString(mainProjectNm).equals("")) {
						session.removeAttribute("mainProjectJno");
						session.removeAttribute("mainProjectNm");
					}else {
						session.setAttribute("mainProjectJno",	StringUtils.defaultString(mainProjectJno));
						session.setAttribute("mainProjectNm",	StringUtils.defaultString(mainProjectNm));
					}
				}

			} catch (Exception e) {
				e.printStackTrace();
			}

			return ValidatorUtil.resultSuccess(1);
		}

	}
	
}