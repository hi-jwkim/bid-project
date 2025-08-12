package dexcore.mypage.web;



import java.util.*;

import com.google.gson.Gson;
import dexcore.member.service.*;
import dexcore.member.vo.*;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import dexcore.cmmn.service.CodeService;
import dexcore.cmmn.service.FileService;
import dexcore.cmmn.service.HandlingItemService;
import dexcore.cmmn.vo.CodeVO;
import dexcore.cmmn.vo.FileTempVO;
import dexcore.cmmn.vo.FileVO;
import dexcore.cmmn.vo.HandlingItemVO;
import dexcore.common.config.properties.FileProp;
import dexcore.common.security.SecurityUser;
import dexcore.common.util.SecurityUtil;
import dexcore.common.util.ValidatorUtil;
import dexcore.member.validate.UserCompanyCertifiedValidator;
import dexcore.member.validate.UserCompanyConstructValidator;
import dexcore.member.validate.UserCompanyCreditRatingValidator;
import dexcore.member.validate.UserCompanyFacilitiesValidator;
import dexcore.member.validate.UserCompanyLicenseValidator;
import dexcore.member.validate.UserCompanyManagerValidator;
import dexcore.member.validate.UserCompanyServiceValidator;
import dexcore.member.validate.UserCompanyValidator;
import dexcore.member.validate.UserPasswdValidator;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

@Controller
@Slf4j
public class MypageController {

	@Autowired
	private FileProp fileProp;

    @Autowired
    private MessageSource messageSource;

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
	private UserService userService;

	@Autowired private UserAuthService userAuthService;

	
	/**
	 * 마이 페이지
	 * @param _model
	 * @param _securityUser
	 * @return
	 */
	@GetMapping("/mypage/company/info.do")
	public String myageInfo(ModelMap _model, HttpServletRequest _request, @AuthenticationPrincipal SecurityUser _securityUser) {
		
		UserVO userVO = new UserVO();
		UserCompanyVO userCompanyVO = new UserCompanyVO();
		List<String> linkIdLst = new ArrayList<String>();
		List<CodeVO> codeLst = codeService.codeLst(new CodeVO("USER".split(","), "APPROVAL,COMPANY_TYPE,COMPANY_FOREGIN,BIZ_STATE,USER_STATE".split(",")));

		String userKey = _securityUser.getUserInfoVO().getUserKey();
		
		userVO.setUserKey(userKey);
		userCompanyVO.setUserKey(userKey);
		UserVO userSel = userService.userSel(userVO);
		UserCompanyVO userCompanySel = userCompanyService.userCompanySel(userCompanyVO);

		if(userCompanySel != null) {

			/**
			 * 반려 사유 조회
			 */
			if(userSel.getApproval().equals("04") || userSel.getApproval().equals("07")) {
				UserApprovalDenyVO userApprovalDenySel = userService.userApprovalDenyReasonLatestSel(userVO);
				userSel.setDenyReason(userApprovalDenySel.getDenyReason());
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
			userCompanyServiceVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
			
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
			userCompanyFacilitiesVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
			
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
			userCompanyConstructVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
			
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

			/**
			 * 윤리경영 실천 서약서 조회
			 */
			HttpSession session = _request.getSession();
			Boolean ethicalAgree = (Boolean) session.getAttribute("userEthicalAgree");

			if (ethicalAgree == null || !ethicalAgree) {
				String ethicalOath = userAuthService.userEthicalOath();
				_model.addAttribute("ethicalOath",			ethicalOath);
			}

			/**
			 * 개인정보 방침 조회
			 */
			Boolean privacyPolicyAgree = (Boolean) session.getAttribute("userPrivacyPolicyAgree");
			if (privacyPolicyAgree == null || !privacyPolicyAgree) {
				String privacyPolicy = userAuthService.userPrivacyPolicy();
				_model.addAttribute("privacyPolicy",			privacyPolicy);
			}
		}		
		
		_model.addAttribute("codeLst",			codeLst);
		_model.addAttribute("userCompanySel",	userCompanySel);
		_model.addAttribute("userSel",			userSel);
		
		return "mypage.company.info";
	}
	
	
	/**
	 * 협력업체 수정
	 * @param _model
	 * @param _securityUser
	 * @return
	 */
	@GetMapping("/mypage/company/upd.do")
	public String mypageCompanyUpd(ModelMap _model, @AuthenticationPrincipal SecurityUser _securityUser) {

		String userKey = _securityUser.getUserInfoVO().getUserKey();

		UserVO userVO = new UserVO();
		UserCompanyVO userCompanyVO = new UserCompanyVO();
		userVO.setUserKey(userKey);
		userCompanyVO.setUserKey(userKey);

		
		UserVO userSel = userService.userSel(userVO);
		UserCompanyVO userCompanySel = userCompanyService.userCompanySel(userCompanyVO);
		List<CodeVO> codeLst = codeService.codeLst(new CodeVO("USER".split(","), "COMPANY_TYPE,COMPANY_FOREGIN,BIZ_STATE,USER_STATE".split(",")));
		
		if(StringUtils.isNotEmpty(userCompanySel.getLinkId())) {
			
			FileVO fileVO = new FileVO();
			fileVO.setLinkId(userCompanySel.getLinkId());
			List<FileVO> fileLst = fileService.fileLst(fileVO);

			_model.addAttribute("fileLst", fileLst);

		}
		
		_model.addAttribute("codeLst",				codeLst);
		_model.addAttribute("userSel",				userSel);
		_model.addAttribute("userCompanySel",		userCompanySel);
		_model.addAttribute("propFileUploadExts",	fileProp.getFileUploadExts());
		_model.addAttribute("propFileUploadSize",	fileProp.getFileUploadSize());

		return "mypage.company.upd";
	}

	
	/**
	 * 담당자 정보
	 * @param _userCompanyManagerVO
	 * @param _model
	 * @param _securityUser
	 * @return
	 */
	@GetMapping("/mypage/company/manager/lst.do")
	public String mypageCompanyManagerLst(UserCompanyManagerVO _userCompanyManagerVO, ModelMap _model, @AuthenticationPrincipal SecurityUser _securityUser) {
		
		UserVO userVO = new UserVO();
		userVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
		_userCompanyManagerVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
		
		List<UserCompanyManagerVO> userCompanyManagerLst = userCompanyManagerService.userCompanyManagerLst(_userCompanyManagerVO);
		UserVO userSel = userService.userSel(userVO);
		
		_model.addAttribute("userCompanyManagerLst",	userCompanyManagerLst);
		_model.addAttribute("userSel",					userSel);
		
		return "mypage.company.manager.lst";
	}
	

	/**
	 * 품목 & 공종 & 주요거래처(용역)
	 * @param _userCompanyServiceVO
	 * @param _model
	 * @param _securityUser
	 * @return
	 */
	@GetMapping("/mypage/company/service/lst.do")
	public String mypageCompanyServiceLst(UserCompanyServiceVO _userCompanyServiceVO, ModelMap _model, @AuthenticationPrincipal SecurityUser _securityUser) {

		UserVO userVO = new UserVO();
		userVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
		UserVO userSel = userService.userSel(userVO);

		_userCompanyServiceVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
		
		HandlingItemVO handlingItemVO = new HandlingItemVO();
		handlingItemVO.setCtgrId("9bd05acd-a972-4b18-9201-fd57f2973bfb");
		
		List<UserCompanyServiceVO> userCompanyServiceLst	= userCompanyServiceService.userCompanyServiceLst(_userCompanyServiceVO);
		List<HandlingItemVO> handlingItemReverseLst = handlingItemService.handlingItemReverseEntiretyLst(handlingItemVO);
		
		_model.addAttribute("userSel",					userSel);
		_model.addAttribute("userCompanyServiceLst",	userCompanyServiceLst);
		_model.addAttribute("handlingItemReverseLst",	handlingItemReverseLst);
		
		return "mypage.company.service.lst";
	}
	
	
	/**
	 * 품목 & 공종 & 주요거래처(설비) 목록
	 * @param _userCompanyFacilitiesVO
	 * @param _model
	 * @param _securityUser
	 * @return
	 */
	@GetMapping("/mypage/company/facilities/lst.do")
	public String mypageCompanyFacilitiesLst(UserCompanyFacilitiesVO _userCompanyFacilitiesVO, ModelMap _model, @AuthenticationPrincipal SecurityUser _securityUser) {

		UserVO userVO = new UserVO();
		userVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
		UserVO userSel = userService.userSel(userVO);

		_userCompanyFacilitiesVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
		
		HandlingItemVO handlingItemVO = new HandlingItemVO();
		handlingItemVO.setCtgrId("ce046307-3b78-42f5-b3f4-f728e5310691");
		
		List<UserCompanyFacilitiesVO> userCompanyFacilitiesLst	= userCompanyFacilitiesService.userCompanyFacilitiesLst(_userCompanyFacilitiesVO);
		List<HandlingItemVO> handlingItemReverseLst = handlingItemService.handlingItemReverseEntiretyLst(handlingItemVO);
		
		if(userCompanyFacilitiesLst != null) {

			UserCompanyFacilitiesVO userCompanyFacilitiesSel = null;
			
			List<String> linkIdLst = new ArrayList<String>();
			for(int i=0;i<userCompanyFacilitiesLst.size();i++) {
				userCompanyFacilitiesSel = (UserCompanyFacilitiesVO)userCompanyFacilitiesLst.get(i);
				linkIdLst.add(userCompanyFacilitiesSel.getLinkId());
			}
			
			if(linkIdLst.size() > 0) {
			
				String[] linkId = linkIdLst.toArray(new String[linkIdLst.size()]);
	
				FileVO fileVO = new FileVO();
				fileVO.setArrLinkId(linkId);
				List<FileVO> fileLst = fileService.fileLst(fileVO);
	
				_model.addAttribute("fileLst",	fileLst);
			}

		}
		
		_model.addAttribute("userSel",					userSel);
		_model.addAttribute("userCompanyFacilitiesLst",	userCompanyFacilitiesLst);
		_model.addAttribute("handlingItemReverseLst",	handlingItemReverseLst);
		_model.addAttribute("propFileUploadExts",		fileProp.getFileUploadExts());
		_model.addAttribute("propFileUploadSize",		fileProp.getFileUploadSize());

		
		return "mypage.company.facilities.lst";
	}
	

	/**
	 * 품목 & 공종 & 주요거래처(공사) 목록
	 * @param _userCompanyConstructVO
	 * @param _model
	 * @param _securityUser
	 * @return
	 */
	@GetMapping("/mypage/company/construct/lst.do")
	public String mypageCompanyConstructLst(UserCompanyConstructVO _userCompanyConstructVO, ModelMap _model, @AuthenticationPrincipal SecurityUser _securityUser) {
		

		UserVO userVO = new UserVO();
		userVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
		UserVO userSel = userService.userSel(userVO);

		_userCompanyConstructVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
		
		HandlingItemVO handlingItemVO = new HandlingItemVO();
		handlingItemVO.setCtgrId("c2e97e4f-14b2-42ff-9318-5e8b7ac1b50e");
		
		List<UserCompanyConstructVO> userCompanyConstructLst	= userCompanyConstructService.userCompanyConstructLst(_userCompanyConstructVO);
		List<HandlingItemVO> handlingItemReverseLst = handlingItemService.handlingItemReverseEntiretyLst(handlingItemVO);
		
		if(userCompanyConstructLst != null) {

			UserCompanyConstructVO userCompanyConstructSel = null;
			
			List<String> linkIdLst = new ArrayList<String>();
			for(int i=0;i<userCompanyConstructLst.size();i++) {
				userCompanyConstructSel = (UserCompanyConstructVO)userCompanyConstructLst.get(i);
				linkIdLst.add(userCompanyConstructSel.getLinkId());
			}
			
			if(linkIdLst.size() > 0) {
			
				String[] linkId = linkIdLst.toArray(new String[linkIdLst.size()]);
	
				FileVO fileVO = new FileVO();
				fileVO.setArrLinkId(linkId);
				List<FileVO> fileLst = fileService.fileLst(fileVO);
	
				_model.addAttribute("fileLst",	fileLst);
			}

		}
		
		_model.addAttribute("userSel",					userSel);
		_model.addAttribute("userCompanyConstructLst",	userCompanyConstructLst);
		_model.addAttribute("handlingItemReverseLst",	handlingItemReverseLst);
		_model.addAttribute("propFileUploadExts",		fileProp.getFileUploadExts());
		_model.addAttribute("propFileUploadSize",		fileProp.getFileUploadSize());

		return "mypage.company.construct.lst";
	}

	
	/**
	 * 신용평가(용역,설비,공사)
	 * @param _userCompanyCreditRatingVO
	 * @param _model
	 * @param _securityUser
	 * @return
	 */
	@GetMapping("/mypage/company/credit/rating/lst.do")
	public String mypageCompanyCreditRatingLst(UserCompanyCreditRatingVO _userCompanyCreditRatingVO, ModelMap _model, @AuthenticationPrincipal SecurityUser _securityUser) {

		UserVO userVO = new UserVO();
		userVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
		UserVO userSel = userService.userSel(userVO);

		UserCompanyVO userCompanyVO = new UserCompanyVO();
		userCompanyVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
		_userCompanyCreditRatingVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());

		UserCompanyVO userCompanySel = userCompanyService.userCompanySel(userCompanyVO);

		List<UserCompanyCreditRatingVO> userCompanyCreditRatingLst	= userCompanyCreditRatingService.userCompanyCreditRatingLst(_userCompanyCreditRatingVO);
		
		if(userCompanyCreditRatingLst != null) {
			UserCompanyCreditRatingVO userCompanyCreditRatingSel = null;
			
			List<String> linkIdLst = new ArrayList<String>();
			for(int i=0;i<userCompanyCreditRatingLst.size();i++) {
				userCompanyCreditRatingSel = (UserCompanyCreditRatingVO)userCompanyCreditRatingLst.get(i);
				linkIdLst.add(userCompanyCreditRatingSel.getLinkId());
			}

			if(linkIdLst.size() > 0) {

				String[] linkId = linkIdLst.toArray(new String[linkIdLst.size()]);
	
				FileVO fileVO = new FileVO();
				fileVO.setArrLinkId(linkId);
				List<FileVO> fileLst = fileService.fileLst(fileVO);
	
				_model.addAttribute("fileLst",	fileLst);
			}
		}
		
		List<String> creditYearList = null;
		if(userCompanyCreditRatingLst.size() > 0) {
			creditYearList = new ArrayList<String>();
			UserCompanyCreditRatingVO userCompanyCreditRatingSel = null;
			for(int i=0;i<userCompanyCreditRatingLst.size();i++) {
				userCompanyCreditRatingSel = userCompanyCreditRatingLst.get(i);
				creditYearList.add(userCompanyCreditRatingSel.getCreditYear());
			}
		}

		_model.addAttribute("userSel",					userSel);
		_model.addAttribute("userCompanySel",				userCompanySel);
		_model.addAttribute("userCompanyCreditRatingLst",	userCompanyCreditRatingLst);
		_model.addAttribute("propFileUploadExts",			fileProp.getFileUploadExts());
		_model.addAttribute("propFileUploadSize",			fileProp.getFileUploadSize());
		_model.addAttribute("propFileUploadSize",			fileProp.getFileUploadSize());
		_model.addAttribute("CalendarYear",					Calendar.getInstance().get(Calendar.YEAR));
		_model.addAttribute("creditYearList",				creditYearList);
		
		return "mypage.company.credit.rating.lst";
	}
	

	/**
	 * 보유면허(공사)
	 * @param _userCompanyLicenseVO
	 * @param _model
	 * @param _securityUser
	 * @return
	 */
	@GetMapping("/mypage/company/license/lst.do")
	public String mypageCompanyLicenseLst(UserCompanyLicenseVO _userCompanyLicenseVO, ModelMap _model, @AuthenticationPrincipal SecurityUser _securityUser) {

		UserVO userVO = new UserVO();
		userVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
		UserVO userSel = userService.userSel(userVO);

		_userCompanyLicenseVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
		
		List<UserCompanyLicenseVO> userCompanyLicenseLst	= userCompanyLicenseService.userCompanyLicenseLst(_userCompanyLicenseVO);
		
		if(userCompanyLicenseLst != null) {
			UserCompanyLicenseVO userCompanyLicenseSel = null;
			
			List<String> linkIdLst = new ArrayList<String>();
			for(int i=0;i<userCompanyLicenseLst.size();i++) {
				userCompanyLicenseSel = (UserCompanyLicenseVO)userCompanyLicenseLst.get(i);
				linkIdLst.add(userCompanyLicenseSel.getLinkId());
			}
			
			if(linkIdLst.size() > 0) {

				String[] linkId = linkIdLst.toArray(new String[linkIdLst.size()]);
	
				FileVO fileVO = new FileVO();
				fileVO.setArrLinkId(linkId);
				List<FileVO> fileLst = fileService.fileLst(fileVO);

				_model.addAttribute("fileLst",	fileLst);
			}
		}
		

		_model.addAttribute("userSel",					userSel);
		_model.addAttribute("userCompanyLicenseLst",	userCompanyLicenseLst);
		_model.addAttribute("propFileUploadExts",		fileProp.getFileUploadExts());
		_model.addAttribute("propFileUploadSize",		fileProp.getFileUploadSize());

		return "mypage.company.license.lst";
	}
	
	/**
	 * 인증 및 기타
	 * @param _userCompanyCertifiedVO
	 * @param _model
	 * @param _securityUser
	 * @return
	 */
	@GetMapping("/mypage/company/certified/lst.do")
	public String mypageCompanyCertifiedLst(UserCompanyCertifiedVO _userCompanyCertifiedVO, ModelMap _model, @AuthenticationPrincipal SecurityUser _securityUser) {

		UserVO userVO = new UserVO();
		userVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
		UserVO userSel = userService.userSel(userVO);

		_userCompanyCertifiedVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
		
		List<UserCompanyCertifiedVO> userCompanyCertifiedLst	= userCompanyCertifiedService.userCompanyCertifiedLst(_userCompanyCertifiedVO);
		
		if(userCompanyCertifiedLst != null) {
			UserCompanyCertifiedVO userCompanyCertifiedSel = null;
			
			List<String> linkIdLst = new ArrayList<String>();
			for(int i=0;i<userCompanyCertifiedLst.size();i++) {
				userCompanyCertifiedSel = (UserCompanyCertifiedVO)userCompanyCertifiedLst.get(i);
				linkIdLst.add(userCompanyCertifiedSel.getLinkId());
			}

			if(linkIdLst.size() > 0) {

				String[] linkId = linkIdLst.toArray(new String[linkIdLst.size()]);
	
				FileVO fileVO = new FileVO();
				fileVO.setArrLinkId(linkId);
				List<FileVO> fileLst = fileService.fileLst(fileVO);
	
				_model.addAttribute("fileLst",	fileLst);
			}
		}

		_model.addAttribute("userSel",					userSel);
		_model.addAttribute("userCompanyCertifiedLst",	userCompanyCertifiedLst);
		_model.addAttribute("propFileUploadExts",		fileProp.getFileUploadExts());
		_model.addAttribute("propFileUploadSize",		fileProp.getFileUploadSize());

		return "mypage.company.certified.lst";
	}
	
	
	
	/**
	 * 비밀번호 수정 화면
	 * @param _userVO
	 * @param _model
	 * @return
	 */
	@GetMapping("/mypage/company/passwd/upd.do")
	public String mypageCompanyPasswdUpd(ModelMap _model, @AuthenticationPrincipal SecurityUser _securityUser) {

		UserVO userVO = new UserVO();
		userVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
		
		UserVO userSel = userService.userSel(userVO);
		
		_model.addAttribute("userSel",	userSel);
		
		return "mypage.company.passwd.upd";
	}

		
	/************************************************************
	 ************************************************************
	 ** REST API
	 ************************************************************
	 ************************************************************/
	@RestController
	public class RestMypageController {
		/**
		 * 윤리경영 실천 서약서 재동의
		 */
		@PostMapping("/mypage/company/ethical/oath/agree.do")
		public HashMap<String, Object> mypageCompanyEthicalOathAgree(@RequestParam("userKey") String userKey, HttpSession session) {
			int result = 0;
			result = userAuthService.userEthicalAgreeIns(userKey);
			// 0이면 미동의, 1 이상이면 동의
			boolean userEthicalAgree = result > 0;
			session.setAttribute("userEthicalAgree", userEthicalAgree);

			return ValidatorUtil.resultSuccess(result);
		}

		/**
		 * 개인정보 취급 및 처리방침 재동의
		 */
		@PostMapping("/mypage/company/privacy/policy/agree.do")
		public HashMap<String, Object> mypageCompanyPrivacyPolicyAgree(@RequestParam("userKey") String userKey, HttpSession session) {
			int result = 0;
			result = userAuthService.userPrivacyAgreeIns(userKey);
			boolean userPrivacyAgree = result > 0;
			session.setAttribute("userPrivacyAgree", userPrivacyAgree);

			return ValidatorUtil.resultSuccess(result);
		}

		/**
		 * 협력업체 수정
		 * @param _userCompanyVO
		 * @param _fileTempVO
		 * @param _fileVO
		 * @param _result
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/mypage/company/upd.do")
		public HashMap<String, Object> mypageCompanyUpdAJAX(UserCompanyVO _userCompanyVO, FileTempVO _fileTempVO, FileVO _fileVO, BindingResult _result, @AuthenticationPrincipal SecurityUser _securityUser) {
			new UserCompanyValidator().validate(_userCompanyVO, _result); 
			if (_result.hasErrors()) {
				return ValidatorUtil.resultError(_result);
			}else{
				_userCompanyVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
				_userCompanyVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
				int result = userCompanyService.userCompanyUpd(_userCompanyVO, _fileTempVO, _fileVO);
				return ValidatorUtil.resultSuccess(result);
			}
		}

		
		
		/**
		 * 담당자 등록
		 * @param _userCompanyManagerVO
		 * @param _result
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/mypage/company/manager/ins.do")
		public HashMap<String, Object> mypageCompanyManagerInsAJAX(UserCompanyManagerVO _userCompanyManagerVO, BindingResult _result, @AuthenticationPrincipal SecurityUser _securityUser) {
			new UserCompanyManagerValidator().validate(_userCompanyManagerVO, _result);
			if (_result.hasErrors()) {
				return ValidatorUtil.resultError(_result);
			}else{

				try {
					
				} catch (Exception e) {

				}
				_userCompanyManagerVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
				_userCompanyManagerVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
				_userCompanyManagerVO.setReguser(_securityUser.getUserInfoVO().getUserKey());
				
				int result = userCompanyManagerService.userCompanyManagerIns(_userCompanyManagerVO);
				
				return ValidatorUtil.resultSuccess(result);
			}
		}

		
		/**
		 * 담당자 수정
		 * @param _userCompanyManagerVO
		 * @param _result
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/mypage/company/manager/upd.do")
		public HashMap<String, Object> mypageCompanyManagerUpdAJAX(UserCompanyManagerVO _userCompanyManagerVO, BindingResult _result, @AuthenticationPrincipal SecurityUser _securityUser) {
			new UserCompanyManagerValidator().validate(_userCompanyManagerVO, _result); 
			if (_result.hasErrors()) {
				return ValidatorUtil.resultError(_result);
			}else{
				_userCompanyManagerVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
				_userCompanyManagerVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
				
				int result = userCompanyManagerService.userCompanyManagerUpd(_userCompanyManagerVO);
				
				return ValidatorUtil.resultSuccess(result);
			}
		}
		
		
		/**
		 * 담당자 삭제
		 * @param _userCompanyManagerVO
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/mypage/company/manager/del.do")
		public HashMap<String, Object> mypageCompanyManagerDelAJAX(UserCompanyManagerVO _userCompanyManagerVO, @AuthenticationPrincipal SecurityUser _securityUser) {
			_userCompanyManagerVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
			int result = userCompanyManagerService.userCompanyManagerDel(_userCompanyManagerVO);
			return ValidatorUtil.resultSuccess(result);
		}
		
		
		/**
		 * 담당자 상세
		 * @param _userCompanyManagerVO
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/mypage/company/manager/sel.do")
		public UserCompanyManagerVO mypageCompanyManagerSelAJAX(UserCompanyManagerVO _userCompanyManagerVO, @AuthenticationPrincipal SecurityUser _securityUser) {
			_userCompanyManagerVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
			return userCompanyManagerService.userCompanyManagerSel(_userCompanyManagerVO);
		}

		
		/**
		 * 품목 & 공종 & 주요거래처(용역) 상세
		 * @param _userCompanyServiceVO
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/mypage/company/service/sel.do")
		public UserCompanyServiceVO mypageCompanyServiceSelAJAX(UserCompanyServiceVO _userCompanyServiceVO, @AuthenticationPrincipal SecurityUser _securityUser) {
			_userCompanyServiceVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
			UserCompanyServiceVO userCompanyServiceSel = userCompanyServiceService.userCompanyServiceSel(_userCompanyServiceVO);
			if(userCompanyServiceSel != null) {
				return userCompanyServiceSel;
			}else {
				return new UserCompanyServiceVO(); 
			}
		}

		/**
		 * 품목 & 공종 & 주요거래처(용역) 저장
		 * @param _userCompanyServiceVO
		 * @param _result
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/mypage/company/service/save.do")
		public HashMap<String, Object> mypageCompanyServiceSaveAJAX(UserCompanyServiceVO _userCompanyServiceVO, BindingResult _result, @AuthenticationPrincipal SecurityUser _securityUser) {
			new UserCompanyServiceValidator().validate(_userCompanyServiceVO, _result); 
			if (_result.hasErrors()) {
				return ValidatorUtil.resultError(_result);
			}else{
				_userCompanyServiceVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
				_userCompanyServiceVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
				_userCompanyServiceVO.setReguser(_securityUser.getUserInfoVO().getUserKey());
				int result = userCompanyServiceService.userCompanyServiceSave(_userCompanyServiceVO);
				return ValidatorUtil.resultSuccess(result);
			}
		}
		
		/**
		 * 품목 & 공종 & 주요거래처(용역) 삭제
		 * @param _userCompanyServiceVO
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/mypage/company/service/del.do")
		public HashMap<String, Object> mypageCompanyServiceDelAJAX(UserCompanyServiceVO _userCompanyServiceVO, @AuthenticationPrincipal SecurityUser _securityUser) {
			_userCompanyServiceVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
			_userCompanyServiceVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
			int result = userCompanyServiceService.userCompanyServiceDel(_userCompanyServiceVO);
			return ValidatorUtil.resultSuccess(result);
		}

		
		/**
		 * 품목 & 공종 & 주요거래처(설비) 상세
		 * @param _userCompanyFacilitiesVO
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/mypage/company/facilities/sel.do")
		public HashMap<String, Object> mypageCompanyFacilitiesSelAJAX(UserCompanyFacilitiesVO _userCompanyFacilitiesVO, @AuthenticationPrincipal SecurityUser _securityUser) {
			
			_userCompanyFacilitiesVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
			
			HashMap<String, Object> map = new HashMap<String, Object>();
			
			UserCompanyFacilitiesVO userCompanyFacilitiesSel = userCompanyFacilitiesService.userCompanyFacilitiesSel(_userCompanyFacilitiesVO);
			
			if(userCompanyFacilitiesSel != null) {
				map.put("sel1",	userCompanyFacilitiesSel);

				if(StringUtils.isNotEmpty(userCompanyFacilitiesSel.getLinkId())) {
					
					FileVO fileVO = new FileVO();
					fileVO.setLinkId(userCompanyFacilitiesSel.getLinkId());
					List<FileVO> fileLst = fileService.fileLst(fileVO);
		
					map.put("fileLst", fileLst);
		
				}
			}else {
				map.put("sel1",	new UserCompanyFacilitiesVO());
				map.put("fileLst", new ArrayList<FileVO>());
			}
			
			return map;
		}

		
		/**
		 * 품목 & 공종 & 주요거래처(용역) 저장
		 * @param _userCompanyFacilitiesVO
		 * @param _fileTempVO
		 * @param _fileVO
		 * @param _result
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/mypage/company/facilities/save.do")
		public HashMap<String, Object> mypageCompanyFacilitiesSaveAJAX(UserCompanyFacilitiesVO _userCompanyFacilitiesVO, FileTempVO _fileTempVO, FileVO _fileVO, BindingResult _result, @AuthenticationPrincipal SecurityUser _securityUser) {
			new UserCompanyFacilitiesValidator().validate(_userCompanyFacilitiesVO, _result); 
			if (_result.hasErrors()) {
				return ValidatorUtil.resultError(_result);
			}else{
				_userCompanyFacilitiesVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
				_userCompanyFacilitiesVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
				_userCompanyFacilitiesVO.setReguser(_securityUser.getUserInfoVO().getUserKey());
				int result = userCompanyFacilitiesService.userCompanyFacilitiesSave(_userCompanyFacilitiesVO, _fileTempVO, _fileVO);
				return ValidatorUtil.resultSuccess(result);
			}
		}

		
		/**
		 * 품목 & 공종 & 주요거래처(설비) 삭제
		 * @param _userCompanyFacilitiesVO
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/mypage/company/facilities/del.do")
		public HashMap<String, Object> mypageCompanyFacilitiesDelAJAX(UserCompanyFacilitiesVO _userCompanyFacilitiesVO, @AuthenticationPrincipal SecurityUser _securityUser) {
			_userCompanyFacilitiesVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
			_userCompanyFacilitiesVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
			int result = userCompanyFacilitiesService.userCompanyFacilitiesDel(_userCompanyFacilitiesVO);
			return ValidatorUtil.resultSuccess(result);
		}

		
		/**
		 * 품목 & 공종 & 주요거래처(공사) 상세
		 * @param _userCompanyConstructVO
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/mypage/company/construct/sel.do")
		public HashMap<String, Object> mypageCompanyConstructSelAJAX(UserCompanyConstructVO _userCompanyConstructVO, @AuthenticationPrincipal SecurityUser _securityUser) {
			
			_userCompanyConstructVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
			
			HashMap<String, Object> map = new HashMap<String, Object>();
			
			UserCompanyConstructVO userCompanyConstructSel = userCompanyConstructService.userCompanyConstructSel(_userCompanyConstructVO);
			
			if(userCompanyConstructSel != null) {
				map.put("sel1",	userCompanyConstructSel);

				if(StringUtils.isNotEmpty(userCompanyConstructSel.getLinkId())) {
					
					FileVO fileVO = new FileVO();
					fileVO.setLinkId(userCompanyConstructSel.getLinkId());
					List<FileVO> fileLst = fileService.fileLst(fileVO);
		
					map.put("fileLst", fileLst);
		
				}
			}else {
				map.put("sel1",	new UserCompanyConstructVO());
				map.put("fileLst", new ArrayList<FileVO>());
			}
			
			return map;
		}


		/**
		 * 품목 & 공종 & 주요거래처(공사) 저장
		 * @param _userCompanyConstructVO
		 * @param _fileTempVO
		 * @param _fileVO
		 * @param _result
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/mypage/company/construct/save.do")
		public HashMap<String, Object> mypageCompanyConstructSaveAJAX(UserCompanyConstructVO _userCompanyConstructVO, FileTempVO _fileTempVO, FileVO _fileVO, BindingResult _result, @AuthenticationPrincipal SecurityUser _securityUser) {
			new UserCompanyConstructValidator().validate(_userCompanyConstructVO, _result); 
			if (_result.hasErrors()) {
				return ValidatorUtil.resultError(_result);
			}else{
				_userCompanyConstructVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
				_userCompanyConstructVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
				_userCompanyConstructVO.setReguser(_securityUser.getUserInfoVO().getUserKey());
				int result = userCompanyConstructService.userCompanyConstructSave(_userCompanyConstructVO, _fileTempVO, _fileVO);
				return ValidatorUtil.resultSuccess(result);
			}
		}

		/**
		 * 품목 & 공종 & 주요거래처(설비) 삭제
		 * @param _userCompanyFacilitiesVO
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/mypage/company/construct/del.do")
		public HashMap<String, Object> mypageCompanyConstructDelAJAX(UserCompanyConstructVO _userCompanyConstructVO, @AuthenticationPrincipal SecurityUser _securityUser) {
			_userCompanyConstructVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
			_userCompanyConstructVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
			int result = userCompanyConstructService.userCompanyConstructDel(_userCompanyConstructVO);
			return ValidatorUtil.resultSuccess(result);
		}

		
		/**
		 * 신용평가 상세
		 * @param _userCompanyCreditRatingVO
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/mypage/company/credit/rating/sel.do")
		public HashMap<String, Object> mypageCompanyCreditRatingSelAJAX(UserCompanyCreditRatingVO _userCompanyCreditRatingVO, @AuthenticationPrincipal SecurityUser _securityUser) {
			
			
			
			HashMap<String, Object> map = new HashMap<String, Object>();

			_userCompanyCreditRatingVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());

			UserCompanyCreditRatingVO userCompanyCreditRatingSel = userCompanyCreditRatingService.userCompanyCreditRatingSel(_userCompanyCreditRatingVO); 

			map.put("sel1",	userCompanyCreditRatingSel);

			
			if(StringUtils.isNotEmpty(userCompanyCreditRatingSel.getLinkId())) {

				FileVO fileVO = new FileVO();
				fileVO.setLinkId(userCompanyCreditRatingSel.getLinkId());
				List<FileVO> fileLst = fileService.fileLst(fileVO);

				map.put("fileLst", fileLst);

			}
			
			return map; 
		}

		/**
		 * 신용평가 등록
		 * @param _userCompanyCreditRatingVO
		 * @param _result
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/mypage/company/credit/rating/ins.do")
		public HashMap<String, Object> mypageCompanyCreditRatingInsAJAX(FileTempVO _fileTempVO, UserCompanyCreditRatingVO _userCompanyCreditRatingVO, BindingResult _result, @AuthenticationPrincipal SecurityUser _securityUser) {
			new UserCompanyCreditRatingValidator().validate(_userCompanyCreditRatingVO, _result);
			_userCompanyCreditRatingVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
			int yearCnt = userCompanyCreditRatingService.userCompanyCreditYearCnt(_userCompanyCreditRatingVO);
			if( yearCnt > 0) {
				_result.rejectValue("creditYear", "creditYearDup");
			}
			if (_result.hasErrors()) {
				return ValidatorUtil.resultError(_result);
			}else{
				//_userCompanyCreditRatingVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
				_userCompanyCreditRatingVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
				_userCompanyCreditRatingVO.setReguser(_securityUser.getUserInfoVO().getUserKey());
				int result = userCompanyCreditRatingService.userCompanyCreditRatingIns(_userCompanyCreditRatingVO, _fileTempVO);
				return ValidatorUtil.resultSuccess(result);
			}
		}
		
		/**
		 * 신용평가 수정
		 * @param _userCompanyCreditRatingVO
		 * @param _result
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/mypage/company/credit/rating/upd.do")
		public HashMap<String, Object> mypageCompanyCreditRatingUpdAJAX(UserCompanyCreditRatingVO _userCompanyCreditRatingVO, FileTempVO _fileTempVO, FileVO _fileVO, BindingResult _result, @AuthenticationPrincipal SecurityUser _securityUser) {
			new UserCompanyCreditRatingValidator().validate(_userCompanyCreditRatingVO, _result); 
			if (_result.hasErrors()) {
				return ValidatorUtil.resultError(_result);
			}else{
				_userCompanyCreditRatingVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
				_userCompanyCreditRatingVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
				int result = userCompanyCreditRatingService.userCompanyCreditRatingUpd(_userCompanyCreditRatingVO, _fileTempVO, _fileVO);
				return ValidatorUtil.resultSuccess(result);
			}
		}

		
		/**
		 * 신용평가 삭제
		 * @param _userCompanyCreditRatingVO
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/mypage/company/credit/rating/del.do")
		public HashMap<String, Object> mypageCompanyCreditRatingDelAJAX(UserCompanyCreditRatingVO _userCompanyCreditRatingVO, @AuthenticationPrincipal SecurityUser _securityUser) {
			_userCompanyCreditRatingVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
			_userCompanyCreditRatingVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
			int result = userCompanyCreditRatingService.userCompanyCreditRatingDel(_userCompanyCreditRatingVO);
			return ValidatorUtil.resultSuccess(result);
		}
		

		/**
		 * 보유면허(공사) 상세
		 * @param _userCompanyLicenseVO
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/mypage/company/license/sel.do")
		public HashMap<String, Object> mypageCompanyLicenseSelAJAX(UserCompanyLicenseVO _userCompanyLicenseVO, @AuthenticationPrincipal SecurityUser _securityUser) {
			
			HashMap<String, Object> map = new HashMap<String, Object>();
			
			_userCompanyLicenseVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
			UserCompanyLicenseVO userCompanyLicenseSel = userCompanyLicenseService.userCompanyLicenseSel(_userCompanyLicenseVO); 
			
			map.put("sel1", userCompanyLicenseSel);
			
			if(StringUtils.isNotEmpty(userCompanyLicenseSel.getLinkId())) {
				
				FileVO fileVO = new FileVO();
				fileVO.setLinkId(userCompanyLicenseSel.getLinkId());
				List<FileVO> fileLst = fileService.fileLst(fileVO);

				map.put("fileLst", fileLst);
			}
			
			return map;
		}

		
		/**
		 * 보유면허(공사) 등록
		 * @param _userCompanyLicenseVO
		 * @param _fileTempVO
		 * @param _result
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/mypage/company/license/ins.do")
		public HashMap<String, Object> mypageCompanyLicenseInsAJAX(UserCompanyLicenseVO _userCompanyLicenseVO, FileTempVO _fileTempVO, BindingResult _result, @AuthenticationPrincipal SecurityUser _securityUser) {
			new UserCompanyLicenseValidator().validate(_userCompanyLicenseVO, _result); 
			if (_result.hasErrors()) {
				return ValidatorUtil.resultError(_result);
			}else{
				_userCompanyLicenseVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
				_userCompanyLicenseVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
				_userCompanyLicenseVO.setReguser(_securityUser.getUserInfoVO().getUserKey());
				
				int result = userCompanyLicenseService.userCompanyLicenseIns(_userCompanyLicenseVO, _fileTempVO);
				
				return ValidatorUtil.resultSuccess(result);
			}
		}


		/**
		 * 보유면허(공사) 수정
		 * @param _userCompanyLicenseVO
		 * @param _fileTempVO
		 * @param _fileVO
		 * @param _result
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/mypage/company/license/upd.do")
		public HashMap<String, Object> mypageCompanyLicenseUpdAJAX(UserCompanyLicenseVO _userCompanyLicenseVO, FileTempVO _fileTempVO, FileVO _fileVO, BindingResult _result, @AuthenticationPrincipal SecurityUser _securityUser) {
			new UserCompanyLicenseValidator().validate(_userCompanyLicenseVO, _result); 
			if (_result.hasErrors()) {
				return ValidatorUtil.resultError(_result);
			}else{
				_userCompanyLicenseVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
				_userCompanyLicenseVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
				int result = userCompanyLicenseService.userCompanyLicenseUpd(_userCompanyLicenseVO, _fileTempVO, _fileVO);
				return ValidatorUtil.resultSuccess(result);
			}
		}


		/**
		 * 보유면허(공사) 삭제
		 * @param _userCompanyLicenseVO
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/mypage/company/license/del.do")
		public HashMap<String, Object> mypageCompanyLicenseDelAJAX(UserCompanyLicenseVO _userCompanyLicenseVO, @AuthenticationPrincipal SecurityUser _securityUser) {
			_userCompanyLicenseVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
			_userCompanyLicenseVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
			int result = userCompanyLicenseService.userCompanyLicenseDel(_userCompanyLicenseVO);
			return ValidatorUtil.resultSuccess(result);
		}

		
		/**
		 * 인증 및 기타 상세
		 * @param _userCompanyCertifiedVO
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/mypage/company/certified/sel.do")
		public HashMap<String, Object> mypageCompanyCertifiedSelAJAX(UserCompanyCertifiedVO _userCompanyCertifiedVO, @AuthenticationPrincipal SecurityUser _securityUser) {
			
			HashMap<String, Object> map = new HashMap<String, Object>();
			
			_userCompanyCertifiedVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
			UserCompanyCertifiedVO userCompanyCertifiedSel = userCompanyCertifiedService.userCompanyCertifiedSel(_userCompanyCertifiedVO); 
			
			map.put("sel1",userCompanyCertifiedSel);
			
			if(StringUtils.isNotEmpty(userCompanyCertifiedSel.getLinkId())) {
				
				FileVO fileVO = new FileVO();
				fileVO.setLinkId(userCompanyCertifiedSel.getLinkId());
				List<FileVO> fileLst = fileService.fileLst(fileVO);

				map.put("fileLst", fileLst);

			}

			return map;
		}


		/**
		 * 인증 및 기타 등록
		 * @param _userCompanyCertifiedVO
		 * @param _fileTempVO
		 * @param _result
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/mypage/company/certified/ins.do")
		public HashMap<String, Object> mypageCompanyCertifiedInsAJAX(UserCompanyCertifiedVO _userCompanyCertifiedVO, FileTempVO _fileTempVO, BindingResult _result, @AuthenticationPrincipal SecurityUser _securityUser) {
			new UserCompanyCertifiedValidator().validate(_userCompanyCertifiedVO, _result); 
			if (_result.hasErrors()) {
				return ValidatorUtil.resultError(_result);
			}else{
				_userCompanyCertifiedVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
				_userCompanyCertifiedVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
				_userCompanyCertifiedVO.setReguser(_securityUser.getUserInfoVO().getUserKey());
				
				int result = userCompanyCertifiedService.userCompanyCertifiedIns(_userCompanyCertifiedVO, _fileTempVO);
				
				return ValidatorUtil.resultSuccess(result);
			}
		}

		
		/**
		 * 인증 및 기타 수정
		 * @param _userCompanyCertifiedVO
		 * @param _fileTempVO
		 * @param _fileVO
		 * @param _result
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/mypage/company/certified/upd.do")
		public HashMap<String, Object> mypageCompanyCertifiedUpdAJAX(UserCompanyCertifiedVO _userCompanyCertifiedVO, FileTempVO _fileTempVO, FileVO _fileVO, BindingResult _result, @AuthenticationPrincipal SecurityUser _securityUser) {
			new UserCompanyCertifiedValidator().validate(_userCompanyCertifiedVO, _result); 
			if (_result.hasErrors()) {
				return ValidatorUtil.resultError(_result);
			}else{
				_userCompanyCertifiedVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
				_userCompanyCertifiedVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
				
				int result = userCompanyCertifiedService.userCompanyCertifiedUpd(_userCompanyCertifiedVO, _fileTempVO, _fileVO);
				
				return ValidatorUtil.resultSuccess(result);
			}
		}

		
		/**
		 * 인증 및 기타 삭제
		 * @param _userCompanyCertifiedVO
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/mypage/company/certified/del.do")
		public HashMap<String, Object> mypageCompanyCertifiedDelAJAX(UserCompanyCertifiedVO _userCompanyCertifiedVO, @AuthenticationPrincipal SecurityUser _securityUser) {
			_userCompanyCertifiedVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
			_userCompanyCertifiedVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
			int result = userCompanyCertifiedService.userCompanyCertifiedDel(_userCompanyCertifiedVO);
			return ValidatorUtil.resultSuccess(result);
		}

		
		
		/*********************************************************************
		 *** 취급항목 조회
		 *********************************************************************/
				
		/**
		 * 취급항목 목록
		 * @param _handlingItemVO
		 * @return
		 */
		@PostMapping("/mypage/handling/item/lst.do")
		public List<HandlingItemVO> mypageHandlingItemLstAJAX(HandlingItemVO _handlingItemVO) {
			return handlingItemService.handlingItemReverseEntiretyLst(_handlingItemVO);
		}

		
		/*********************************************************************
		 *** 비밀번호
		 *********************************************************************/
		
		/**
		 * 비밀번호 변경
		 * @param _userVO
		 * @param _bindingResult
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/mypage/company/passwd/upd.do")
		public HashMap<String, Object> userPasswdAJAX(UserVO _userVO, BindingResult _bindingResult, @AuthenticationPrincipal SecurityUser _securityUser){
			new UserPasswdValidator(messageSource).validate(_userVO, _bindingResult);
			if (_bindingResult.hasErrors()) {
				return ValidatorUtil.resultError(_bindingResult);
			}else{

				int result = 0;
				_userVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
				UserVO userSel = userService.userSel(_userVO);
				if(userSel!=null) {
					_userVO.setPasswd(StringUtils.lowerCase(SecurityUtil.getSecurityMd5(_userVO.getPasswd())));
					_userVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
					result = userService.userPasswdUpd(_userVO);
				}
				
				return ValidatorUtil.resultSuccess(result);
			}
		}

		/*********************************************************************
		 *** 요청 처리 : 승인 요청
		 *********************************************************************/
		@PostMapping("/mypage/company/approval/upd.do")
		public HashMap<String, Object> mypageCompanyApprovalUpdAJAX(UserVO _userVO, @AuthenticationPrincipal SecurityUser _securityUser) {

			int result = 0;
			boolean authCheck = false;

			_userVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
			for(int i=0;i<_securityUser.getUserInfoVO().getArrUserRole().length;i++) {
				if(_securityUser.getUserInfoVO().getArrUserRole()[i].equals("GUEST")) {
					/**
					 * 협력업체 : 해당 사용자만 권한이 있을 경우 요청
					 */
					authCheck = true;
				}
			}
			
			if(authCheck) {
				try {
					result = userService.userApprovalUpd(_userVO, _securityUser.getUserInfoVO().getUserKey(), _securityUser.getUserInfoVO().getUsernm(), _securityUser.getUserInfoVO().getTel());
				} catch (Exception e) {
					e.printStackTrace();
				}
			}

			return ValidatorUtil.resultSuccess(result);
		}


		@PostMapping("/mypage/company/approval/cancel/upd.do")
		public HashMap<String, Object> mypageCompanyApprovalCancelUpdAJAX(UserVO _userVO, @AuthenticationPrincipal SecurityUser _securityUser) {

			int result = 0;
			boolean authCheck = false;

			_userVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
			for(int i=0;i<_securityUser.getUserInfoVO().getArrUserRole().length;i++) {
				if(_securityUser.getUserInfoVO().getArrUserRole()[i].equals("GUEST")) {
					/**
					 * 협력업체 : 해당 사용자만 권한이 있을 경우 요청
					 */
					authCheck = true;
				}
			}
			
			if(authCheck) {
				try {
					result = userService.userApprovalCancelUpd(_userVO);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}

			return ValidatorUtil.resultSuccess(result);
		}

		/*******************************
		 * new rest controller
		 *******************************/
		@GetMapping("/mypage/company/handling/item/lst.do")
		public HashMap<String, Object> mypageCompanyHandlingItemLstAJAX(String ctgrCd) {

			List<HandlingItemVO> handlingItemVOList = handlingItemService.handlingItemHierLst(ctgrCd);
			return ValidatorUtil.resultSuccess(1, handlingItemVOList);
		}

	}
	
}
