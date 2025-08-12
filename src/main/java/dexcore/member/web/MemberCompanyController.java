package dexcore.member.web;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import dexcore.member.vo.*;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import dexcore.cmmn.service.CodeService;
import dexcore.cmmn.service.FileService;
import dexcore.cmmn.service.HandlingItemService;
import dexcore.cmmn.vo.CodeVO;
import dexcore.cmmn.vo.FileVO;
import dexcore.cmmn.vo.HandlingItemVO;
import dexcore.common.config.properties.FileProp;
import dexcore.common.security.SecurityUser;
import dexcore.common.util.ValidatorUtil;
import dexcore.common.vo.PagingInfo;
import dexcore.member.service.UserCompanyCertifiedService;
import dexcore.member.service.UserCompanyConstructService;
import dexcore.member.service.UserCompanyCreditRatingService;
import dexcore.member.service.UserCompanyFacilitiesService;
import dexcore.member.service.UserCompanyLicenseService;
import dexcore.member.service.UserCompanyManagerService;
import dexcore.member.service.UserCompanySearchService;
import dexcore.member.service.UserCompanyService;
import dexcore.member.service.UserCompanyServiceService;
import dexcore.member.service.UserService;

@Controller
@Slf4j
public class MemberCompanyController {

	@Autowired
	private CodeService codeService;

	@Autowired
	private FileService fileService;

	@Autowired
	private HandlingItemService handlingItemService;

	@Autowired
	private UserCompanyCertifiedService userCompanyCertifiedService;

	@Autowired
	private UserCompanyConstructService userCompanyConstructService;

	@Autowired
	private UserCompanyCreditRatingService userCompanyCreditRatingService;

	@Autowired
	private UserCompanyFacilitiesService userCompanyFacilitiesService;

	@Autowired
	private UserCompanyLicenseService userCompanyLicenseService;

	@Autowired
	private UserCompanyManagerService userCompanyManagerService;

	@Autowired
	private UserCompanyService userCompanyService;

	@Autowired
	private UserCompanyServiceService userCompanyServiceService;

	@Autowired
	private UserCompanySearchService userCompanySearchService;

	@Autowired
	private UserService userService;

	@GetMapping("/popup/company/lst.do")
	public String popupMemberUserCompanyLst(UserCompanySearchVO _userCompanySearchVO, UserVO _userVO, ModelMap _model) {
		
		List<CodeVO> codeLst = codeService.codeLst(new CodeVO("USER".split(","), "APPROVAL,COMPANY_TYPE,COMPANY_FOREGIN,BIZ_STATE".split(",")));

		String[] arrApproval = null;
		
		if(StringUtils.defaultString(_userVO.getApproval()).equals("")) {
			arrApproval = new String[] {"03"};
		}else {
			arrApproval = new String[] {_userVO.getApproval()};
		}

		_userCompanySearchVO.setArrApproval(arrApproval);
		PagingInfo pagingInfo = new PagingInfo(_userCompanySearchVO);
		pagingInfo.setTotalRecord(userCompanySearchService.userCompanySearchCnt(_userCompanySearchVO));
		pagingInfo.setDataList(userCompanySearchService.userCompanySearchLst(_userCompanySearchVO));
//		pagingInfo.setAction("/member/user/company/lst.do");

		_model.addAttribute("codeLst",	codeLst);
		_model.addAttribute("pagingInfo", pagingInfo);
		
		return "popup.company.lst";
	}


	/**
	 * 협력업체
	 * @param model
	 * @return
	 */
	@GetMapping("/member/user/company/application/lst.do")
	public String companyLst(UserCompanySearchVO _userCompanySearchVO, ModelMap _model, HttpServletRequest request, @AuthenticationPrincipal SecurityUser _securityUser) {
		// 일반직원(추천인)인지 관리자인지 체크
		boolean refereeCheck = false;
		for(int i=0;i<_securityUser.getUserInfoVO().getArrUserRole().length;i++) {
			if(_securityUser.getUserInfoVO().getArrUserRole()[i].equals("USER")) {
				refereeCheck = true;
			}
		}

		List<CodeVO> codeLst = codeService.codeLst(new CodeVO("USER".split(","), "APPROVAL,COMPANY_TYPE,COMPANY_FOREGIN,BIZ_STATE".split(",")));

		// 일반직원(추천인)은 approval 값이 05, 06, 07, 08 만 보이도록 설정
		String[] arrApproval;
		if(refereeCheck){
			arrApproval = new String[]{"05", "06", "07", "08"};
			_userCompanySearchVO.setRefUno(_securityUser.getUserInfoVO().getUno());
		}else{
			arrApproval = new String[]{"01", "02", "04", "05", "06", "07", "08"};
		}

		_userCompanySearchVO.setArrApproval(null);
		_userCompanySearchVO.setArrApproval(arrApproval);
		PagingInfo pagingInfo = new PagingInfo(_userCompanySearchVO);
		pagingInfo.setTotalRecord(userCompanySearchService.userCompanySearchCnt(_userCompanySearchVO));
		pagingInfo.setDataList(userCompanySearchService.userCompanySearchLst(_userCompanySearchVO));
		pagingInfo.setAction("/member/user/company/application/lst.do");

		_model.addAttribute("codeLst",	codeLst);
		_model.addAttribute("pagingInfo", pagingInfo);

		return "member.user.company.application.lst";
	}
	
	
	/**
	 * 협력업체 목록
	 * @param _userCompanySearchVO
	 * @param _model
	 * @return
	 */
	@GetMapping("/member/user/company/lst.do")
	public String memberUserCompanyLst(UserCompanySearchVO _userCompanySearchVO, UserVO _userVO, ModelMap _model) {
		
		List<CodeVO> codeLst = codeService.codeLst(new CodeVO("USER".split(","), "APPROVAL,COMPANY_TYPE,COMPANY_FOREGIN,BIZ_STATE".split(",")));

		String[] arrApproval = null;
		
		if(StringUtils.defaultString(_userVO.getApproval()).equals("")) {
			arrApproval = new String[] {"03"};
		}else {
			arrApproval = new String[] {_userVO.getApproval()};
		}
		
		_userCompanySearchVO.setArrApproval(arrApproval);
		PagingInfo pagingInfo = new PagingInfo(_userCompanySearchVO);
		pagingInfo.setTotalRecord(userCompanySearchService.userCompanySearchCnt(_userCompanySearchVO));
		pagingInfo.setDataList(userCompanySearchService.userCompanySearchLst(_userCompanySearchVO));
		pagingInfo.setAction("/member/user/company/lst.do");

		_model.addAttribute("codeLst",	codeLst);
		_model.addAttribute("pagingInfo", pagingInfo);
		
		return "member.user.company.lst";
	}
	
	
	/**
	 * 협력업체 상세
	 * @param _userVO
	 * @param _userCompanyVO
	 * @param _userRoleVO
	 * @param _model
	 * @return
	 */
	@GetMapping({"/member/user/company/sel.do","/member/user/company/application/sel.do"})
	public String memberUserCompanySel(UserVO _userVO, HttpServletRequest _request, ModelMap _model, @AuthenticationPrincipal SecurityUser _securityUser) {

		
		UserVO userVO = new UserVO();
		UserCompanyVO userCompanyVO = new UserCompanyVO();
		List<String> linkIdLst = new ArrayList<String>();
		List<CodeVO> codeLst = codeService.codeLst(new CodeVO("USER".split(","), "APPROVAL,COMPANY_TYPE,COMPANY_FOREGIN,BIZ_STATE,USER_STATE".split(",")));

		String userKey = _userVO.getUserKey();

		userVO.setUserKey(userKey);
		userCompanyVO.setUserKey(userKey);

		UserVO userSel = userService.userSel(userVO);
		UserCompanyVO userCompanySel = userCompanyService.userCompanySel(userCompanyVO);
		List<UserApprovalDenyVO> approvalDenyReasonList = new ArrayList<>();
		List<UserApprovalRefVO> approvalRefReasonList = new ArrayList<>();

		if(userCompanySel != null) {

			/**
			 * 반려 사유 조회
			 */
			if(userSel.getApproval().equals("04") || userSel.getApproval().equals("07") || userSel.getApproval().equals("08")) {
				UserApprovalDenyVO userApprovalDenySel = userService.userApprovalDenyReasonLatestSel(userVO);
				userSel.setDenyReason(userApprovalDenySel.getDenyReason());
				approvalDenyReasonList = userService.userApprovalDenyReasonLst(userVO);

			}

			/**
			 * 추천인 의견/검토 조회
			 */
			if(userSel.getApproval().equals("02") && userSel.getRefUno() != null) {
				UserApprovalRefVO userApprovalRefSel = userService.userApprovalRefReasonLatestSel(userVO);
				if (userApprovalRefSel != null) {
					userSel.setRefReason(userApprovalRefSel.getRefReason());
				} else {
					userSel.setRefReason("");
				}
			}

			/**
			 * 담당자 정보
			 */
			UserCompanyManagerVO userCompanyManagerVO = new UserCompanyManagerVO();
			userCompanyManagerVO.setUserKey(userKey);
			List<UserCompanyManagerVO> userCompanyManagerLst = userCompanyManagerService.userCompanyManagerLst(userCompanyManagerVO);
			_model.addAttribute("userCompanyManagerLst",	userCompanyManagerLst);

			/**
			 * 용역 관리
			 */
			UserCompanyServiceVO userCompanyServiceVO = new UserCompanyServiceVO();
			userCompanyServiceVO.setUserKey(userKey);
			
			HandlingItemVO handlingItemVO = new HandlingItemVO();
			handlingItemVO.setCtgrId("9bd05acd-a972-4b18-9201-fd57f2973bfb");
			List<HandlingItemVO> handlingItemServiceLst = (List<HandlingItemVO>)handlingItemService.handlingItemReverseEntiretyLst(handlingItemVO);
			
			List<UserCompanyServiceVO> userCompanyServiceLst	= userCompanyServiceService.userCompanyServiceLst(userCompanyServiceVO);
			
			_model.addAttribute("userCompanyServiceLst",	userCompanyServiceLst);
			_model.addAttribute("handlingItemServiceLst",	handlingItemServiceLst);


			/**
			 * 설비 관리
			 */
			UserCompanyFacilitiesVO userCompanyFacilitiesVO = new UserCompanyFacilitiesVO();
			userCompanyFacilitiesVO.setUserKey(userKey);
			
			HandlingItemVO handlingItemFacilitiesVO = new HandlingItemVO();
			handlingItemFacilitiesVO.setCtgrId("ce046307-3b78-42f5-b3f4-f728e5310691");
			List<HandlingItemVO> handlingItemFacilitiesLst = (List<HandlingItemVO>)handlingItemService.handlingItemReverseEntiretyLst(handlingItemFacilitiesVO);
			
			List<UserCompanyFacilitiesVO> userCompanyFacilitiesLst	= userCompanyFacilitiesService.userCompanyFacilitiesLst(userCompanyFacilitiesVO);
			
			if(userCompanyFacilitiesLst != null) {
				UserCompanyFacilitiesVO userCompanyFacilitiesSel = null;
				for(int i=0;i<userCompanyFacilitiesLst.size();i++) {
					userCompanyFacilitiesSel = (UserCompanyFacilitiesVO)userCompanyFacilitiesLst.get(i);
					linkIdLst.add(userCompanyFacilitiesSel.getLinkId());
				}
			}
			
			_model.addAttribute("userCompanyFacilitiesLst",		userCompanyFacilitiesLst);
			_model.addAttribute("handlingItemFacilitiesLst",	handlingItemFacilitiesLst);

			
			
			
			/**
			 * 공사 관리
			 */

			UserCompanyConstructVO userCompanyConstructVO = new UserCompanyConstructVO();
			userCompanyConstructVO.setUserKey(userKey);
			
			HandlingItemVO handlingItemConstructVO = new HandlingItemVO();
			handlingItemConstructVO.setCtgrId("c2e97e4f-14b2-42ff-9318-5e8b7ac1b50e");
			List<HandlingItemVO> handlingItemConstructLst = (List<HandlingItemVO>)handlingItemService.handlingItemReverseEntiretyLst(handlingItemConstructVO);
			
			List<UserCompanyConstructVO> userCompanyConstructLst	= userCompanyConstructService.userCompanyConstructLst(userCompanyConstructVO);
			
			if(userCompanyConstructLst != null) {
				UserCompanyConstructVO userCompanyConstructSel = null;
				for(int i=0;i<userCompanyConstructLst.size();i++) {
					userCompanyConstructSel = (UserCompanyConstructVO)userCompanyConstructLst.get(i);
					linkIdLst.add(userCompanyConstructSel.getLinkId());
				}
			}
			
			_model.addAttribute("userCompanyConstructLst",	userCompanyConstructLst);
			_model.addAttribute("handlingItemConstructLst",	handlingItemConstructLst);

			
			
			/**
			 * 신용 평가
			 */
			UserCompanyCreditRatingVO userCompanyCreditRatingVO = new UserCompanyCreditRatingVO();
			userCompanyCreditRatingVO.setUserKey(userKey);
			List<UserCompanyCreditRatingVO> userCompanyCreditRatingLst	= userCompanyCreditRatingService.userCompanyCreditRatingLst(userCompanyCreditRatingVO);
			
			if(userCompanyCreditRatingLst != null) {
				UserCompanyCreditRatingVO userCompanyCreditRatingSel = null;
				for(int i=0;i<userCompanyCreditRatingLst.size();i++) {
					userCompanyCreditRatingSel = (UserCompanyCreditRatingVO)userCompanyCreditRatingLst.get(i);
					linkIdLst.add(userCompanyCreditRatingSel.getLinkId());
				}
	
			}
			
			_model.addAttribute("userCompanyCreditRatingLst",	userCompanyCreditRatingLst);


			
			/**
			 * 보유면허
			 */
			
			UserCompanyLicenseVO userCompanyLicenseVO = new UserCompanyLicenseVO();
			userCompanyLicenseVO.setUserKey(userKey);
			List<UserCompanyLicenseVO> userCompanyLicenseLst	= userCompanyLicenseService.userCompanyLicenseLst(userCompanyLicenseVO);
			
			if(userCompanyLicenseLst != null) {
				UserCompanyLicenseVO userCompanyLicenseSel = null;
				for(int i=0;i<userCompanyLicenseLst.size();i++) {
					userCompanyLicenseSel = (UserCompanyLicenseVO)userCompanyLicenseLst.get(i);
					linkIdLst.add(userCompanyLicenseSel.getLinkId());
				}
			}
			
			_model.addAttribute("userCompanyLicenseLst",	userCompanyLicenseLst);
	

			
			/**
			 * 인증 및 기타
			 */
			
			UserCompanyCertifiedVO userCompanyCertifiedVO = new UserCompanyCertifiedVO();
			userCompanyCertifiedVO.setUserKey(userKey);
			List<UserCompanyCertifiedVO> userCompanyCertifiedLst	= userCompanyCertifiedService.userCompanyCertifiedLst(userCompanyCertifiedVO);
			
			if(userCompanyCertifiedLst != null) {
				UserCompanyCertifiedVO userCompanyCertifiedSel = null;
				for(int i=0;i<userCompanyCertifiedLst.size();i++) {
					userCompanyCertifiedSel = (UserCompanyCertifiedVO)userCompanyCertifiedLst.get(i);
					linkIdLst.add(userCompanyCertifiedSel.getLinkId());
				}
			}
			
			_model.addAttribute("userCompanyCertifiedLst",	userCompanyCertifiedLst);
			
			/**
			 * 전체 첨부 파일
			 */
			if(StringUtils.isNotEmpty(userCompanySel.getLinkId())) {
				linkIdLst.add(userCompanySel.getLinkId());
			}
			
			if(linkIdLst.size() > 0) {
			
				String[] linkId = linkIdLst.toArray(new String[linkIdLst.size()]);
				
				FileVO fileVO = new FileVO();
				fileVO.setArrLinkId(linkId);
				List<FileVO> fileLst = fileService.fileLst(fileVO);
	
				_model.addAttribute("fileLst",	fileLst);
			}

		}

		boolean refereeCheck = false;
//		for(int i=0;i<_securityUser.getUserInfoVO().getArrUserRole().length;i++) {
//			if(_securityUser.getUserInfoVO().getArrUserRole()[i].equals("USER")) {
//				refereeCheck = true;
//			}
//		}
		if(_securityUser.getUserInfoVO().getUno().equals(userSel.getRefUno())) {
			refereeCheck = true;
		}

		_model.addAttribute("approvalDenyReasonList", approvalDenyReasonList);
		_model.addAttribute("approvalRefReasonList", approvalRefReasonList);
		_model.addAttribute("codeLst",			codeLst);
		_model.addAttribute("userCompanySel",	userCompanySel);
		_model.addAttribute("userSel",			userSel);
		_model.addAttribute("isReferee",		refereeCheck);

		
		if(_request.getRequestURI().equals("/member/user/company/application/sel.do")) {
			return "member.user.company.application.sel";
		}else {
			return "member.user.company.sel";
		}
		
	}

	
	
	
	
	
	
	
	
	/************************************************************
	 ************************************************************
	 ** REST API
	 ************************************************************
	 ************************************************************/
	@RestController
	public class RestMypageController {
	
	
		/**
		 * 처리완료 및 반려
		 * @param _userVO
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/member/user/company/approval/upd.do")
		public HashMap<String, Object> userCompanyApprovalUpdAJAX(UserVO _userVO, @AuthenticationPrincipal SecurityUser _securityUser) {

			int result = 0;
			boolean authCheck = false;

			for(int i=0;i<_securityUser.getUserInfoVO().getArrUserRole().length;i++) {
				if(_userVO.getApproval().equals("04") || _userVO.getApproval().equals("08") || _userVO.getApproval().equals("03")){
					if(_securityUser.getUserInfoVO().getArrUserRole()[i].equals("SUPERADMIN") || _securityUser.getUserInfoVO().getArrUserRole()[i].equals("ADMIN") || _securityUser.getUserInfoVO().getArrUserRole()[i].equals("MANAGER")) {
						/**
						 * 관리자만 처리 완료
						 */
						authCheck = true;
					}
				}else if(_userVO.getApproval().equals("07") || _userVO.getApproval().equals("02")){
					if(_securityUser.getUserInfoVO().getUno().equals(_userVO.getRefUno())) {
						/**
						 * 추천인만 처리 완료
						 */
						authCheck = true;
					}
				}
			}

			_userVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());

			if(authCheck) {

				// 처리완료 와 반려만 처리할 수 있음
				if(_userVO.getApproval().equals("03") || _userVO.getApproval().equals("04") || _userVO.getApproval().equals("02") || _userVO.getApproval().equals("07") || _userVO.getApproval().equals("08")) {
					/**
					 * 승인/반려/추천인승인(요청)/추천인반려/최종승인
					 */

					try {
						result = userService.userApprovalUpd(_userVO, _securityUser.getUserInfoVO().getUserKey(), _securityUser.getUserInfoVO().getUsernm(), _securityUser.getUserInfoVO().getTel());
					} catch (Exception e) {
						e.printStackTrace();
					}

				
				}
			
			}

			return ValidatorUtil.resultSuccess(result);
		}

	}
	
}