package dexcore.project.web;

import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.*;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.google.gson.Gson;
import dexcore.common.config.loader.PropertyLoader;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ktnet.ets.hub.common.util.JsonUtil;
import com.ktnet.ets.hub.exception.EtsConfigurationException;
import com.ktnet.ets.hub.inf.manager.EtsHubManager;

import dexcore.cmmn.service.CodeService;
import dexcore.cmmn.service.FileService;
import dexcore.cmmn.vo.CodeVO;
import dexcore.cmmn.vo.FileTempVO;
import dexcore.cmmn.vo.FileVO;
import dexcore.common.config.properties.FileProp;
import dexcore.common.security.SecurityUser;
import dexcore.common.util.ValidatorUtil;
import dexcore.common.vo.PagingInfo;
import dexcore.member.service.UserAuthService;
import dexcore.member.service.UserCompanyManagerService;
import dexcore.member.vo.UserAuthVO;
import dexcore.member.vo.UserCompanyManagerVO;
import dexcore.project.service.EbidManaAssiProjService;
import dexcore.project.service.ProjectBidCnoEstimateService;
import dexcore.project.service.ProjectBidCnoService;
import dexcore.project.service.ProjectBidService;
import dexcore.project.service.ProjectContractService;
import dexcore.project.service.ProjectService;
import dexcore.project.validate.ProjectBidCnoEstimateValidator;
import dexcore.project.validate.ProjectBidCnoValidator;
import dexcore.project.validate.ProjectBidValidator;
import dexcore.project.validate.ProjectContractValidator;
import dexcore.project.vo.EbidManaAssiProjVO;
import dexcore.project.vo.ProjectBidCnoEstimateVO;
import dexcore.project.vo.ProjectBidCnoVO;
import dexcore.project.vo.ProjectBidSearchVO;
import dexcore.project.vo.ProjectBidVO;
import dexcore.project.vo.ProjectContractSearchVO;
import dexcore.project.vo.ProjectContractVO;
import dexcore.project.vo.ProjectSearchVO;
import dexcore.project.vo.ProjectVO;

@Controller
@Slf4j
public class ProjectController {

	@Autowired private CodeService codeService;
	@Autowired private EbidManaAssiProjService ebidManaAssiProjService;
	@Autowired private FileProp fileProp;
	@Autowired private FileService fileService;
	@Autowired private ProjectBidService projectBidService;
	@Autowired private ProjectContractService projectContractService;
	@Autowired private ProjectBidCnoService projectBidCnoService;
	@Autowired private ProjectBidCnoEstimateService projectBidCnoEstimateService;
	@Autowired private ProjectService projectService;
	@Autowired private UserAuthService userAuthService;
	@Autowired private UserCompanyManagerService userCompanyManagerService;

	/**
	 * 입찰 등록 화면
	 * @param _projectBidSearchVO
	 * @param _model
	 * @return
	 */
	@GetMapping("/project/bidding/ins.do")
	public String projectOngoingBiddingIns(ProjectBidSearchVO _projectBidSearchVO, ModelMap _model, @AuthenticationPrincipal SecurityUser _securityUser) {
		
		List<CodeVO> codeLst = codeService.codeLst(new CodeVO("PROJECT".split(","), "BID_TYPE".split(",")));

		/**
		 * 구매담당자 권한 확인
		 */
		boolean managerCheck = false;
		if(_securityUser.getUserInfoVO().getArrUserRole() != null) {
			for(int i=0;i<_securityUser.getUserInfoVO().getArrUserRole().length;i++) {
				if(_securityUser.getUserInfoVO().getArrUserRole()[i].equals("MANAGER")) {
					managerCheck = true;
				}
			}
		}

		if(managerCheck) {
			/**
			 * 할당된 프로젝트 확인 : 구매담당자에게 할당된 프로젝트 카운트 조회
			 */
			EbidManaAssiProjVO ebidManaAssiProjVO = new EbidManaAssiProjVO();
			ebidManaAssiProjVO.setUno(_securityUser.getUserInfoVO().getUno());
			
			int ebidManaAssiProjCnt = ebidManaAssiProjService.ebidManaAssiProjCnt(ebidManaAssiProjVO);
			
			_model.addAttribute("ebidManaAssiProjCnt",	ebidManaAssiProjCnt);
		}
		
		_model.addAttribute("codeLst",				codeLst);
		_model.addAttribute("propFileUploadExts",	fileProp.getFileUploadExts());
		_model.addAttribute("propFileUploadSize",	fileProp.getFileUploadSize());

		return "project.bidding.ins";
	}

	
	/**
	 * 입찰 상세
	 *
	 * @param _projectBidVO
	 * @param _req
	 * @param _res
	 * @param _model
	 * @param _securityUser
	 * @return
	 */
	@GetMapping("/project/bidding/sel.do")
	public String projectBiddingSel(ProjectBidVO _projectBidVO, HttpServletRequest _req, HttpServletResponse _res, ModelMap _model, @AuthenticationPrincipal SecurityUser _securityUser) {

		boolean authCheck		= false;
		boolean managerCheck	= false;
		boolean companyCheck	= false;
		boolean leCheck			= false;
		if(_securityUser.getUserInfoVO().getArrUserRole() != null) {
			for(int i=0;i<_securityUser.getUserInfoVO().getArrUserRole().length;i++) {
				if(_securityUser.getUserInfoVO().getArrUserRole()[i].equals("COMPANY")) {
					companyCheck = true;
				}
			}
		}		

		ProjectVO projectVO = new ProjectVO();
		projectVO.setJno(_projectBidVO.getProjectNo());
		
		String mnId					= _req.getParameter("mnId");
		String url					= null;
		ProjectBidVO projectBidSel	= projectBidService.projectBidSel(_projectBidVO);
	
		if(_securityUser.getUserInfoVO().getUno() != null) {
			if(projectBidSel.getReguser().equals(String.valueOf(_securityUser.getUserInfoVO().getUno()))) {
				/**
				 * 해당 입찰 정보의 작성자인지 확인
				 */
				authCheck		= true;
			}
		}
		
		/**
		 * 해당하는 권한 체크
		 * 해당 프로젝트 : 협력업체인지 확인
		 * 해당 프로젝트 : 구매담당자 인지 확
		 * 해당 프로젝트 : 기술담당자 인지 확인
		 */

		if(projectBidSel.getCreateUno()!=null) {
			if(_securityUser.getUserInfoVO().getUno() != null) {
				if(projectBidSel.getCreateUno().equals(_securityUser.getUserInfoVO().getUno())) {
					/**
					 * 해당 입찰 정보의 참여자(구매담당자) 인지 확인
					 */
					managerCheck	= true;
				}
			}
		}
		
		if(projectBidSel.getLeUno()!=null) {
			if(_securityUser.getUserInfoVO().getUno() != null) {
				if(projectBidSel.getLeUno().equals(_securityUser.getUserInfoVO().getUno())) {

					/**
					 * 담당자가 Manager 일 수도 있지만, Le로 등록도 했을 경우 우선 순위로 le로 한다.
					 */
					managerCheck = false;

					/**
					 * 해당 입찰 정보의 참여자(기술담당자) 인지 확인
					 */
					leCheck = true;
				}
			}
		}
		
		try {

			if(authCheck || managerCheck) {
				/**
				 * 관리자 및 구매담당자 권한 일 경우
				 */
				url = "/project/bidding/manager/lst.do?projectNo="+projectBidSel.getProjectNo()+"&bidNo="+projectBidSel.getBidNo()+"&mnId="+mnId;
			}else if(leCheck) {
				/**
				 * 기술담당자 권한 일 경우
				 */
				url = "/project/bidding/le/lst.do?projectNo="+projectBidSel.getProjectNo()+"&bidNo="+projectBidSel.getBidNo()+"&mnId="+mnId;
			}else if(companyCheck) {
				/**
				 * 협력업체 권한 일 경우
				 */
				url = "/project/bidding/company/ins.do?projectNo="+projectBidSel.getProjectNo()+"&bidNo="+projectBidSel.getBidNo()+"&mnId="+mnId;
			}else {
				/**
				 * 권한이 아무것도 없을 때, 입찰 정보만 보여줌
				 */
				url = "/project/bidding/anyone/sel.do?projectNo="+projectBidSel.getProjectNo()+"&bidNo="+projectBidSel.getBidNo()+"&mnId="+mnId;
			}

			_req.getRequestDispatcher(url).forward(_req, _res);
			
		} catch (ServletException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		return "project.bidding.sel";
	}
	
	/**
	 * 전자계약 편집
	 * @param _projectContractSearchVO
	 * @param _model
	 * @param _securityUser
	 * @return
	 */
	@GetMapping({"/project/contract/upd.do","/project/contract/change/upd.do"})
	public String projectContractUpd(ProjectContractSearchVO _projectContractSearchVO, HttpServletRequest _request, ModelMap _model, @AuthenticationPrincipal SecurityUser _securityUser) {

		String stateCode = projectContractService.projectContractStateCode(_projectContractSearchVO);

		if("C".equals(stateCode)) {
			return "sign.denied";
		}

		List<String> linkIdLst = new ArrayList<String>();
		List<CodeVO> codeLst = codeService.codeLst(new CodeVO("PROJECT".split(","), "MONETARY_UNIT,REVENUE_STAMP".split(",")));

		ProjectContractSearchVO projectContractSel = projectContractService.projectContractFinalSel(_projectContractSearchVO);

		if(projectContractSel!=null) {

			UserCompanyManagerVO userCompanyManagerVO = new UserCompanyManagerVO();
			userCompanyManagerVO.setUserKey(projectContractSel.getUserKey());

			List<UserCompanyManagerVO> userCompanyManagerLst = userCompanyManagerService.userCompanyManagerLst(userCompanyManagerVO);

			_model.addAttribute("userCompanyManagerLst",	userCompanyManagerLst);

			if(_request.getRequestURI().equals("/project/contract/upd.do")) {

				linkIdLst.add(projectContractSel.getFiles());
				if(linkIdLst.size() > 0) {

					String[] linkId = linkIdLst.toArray(new String[linkIdLst.size()]);

					FileVO fileVO = new FileVO();
					fileVO.setArrLinkId(linkId);
					List<FileVO> fileLst = fileService.fileLst(fileVO);

					_model.addAttribute("fileLst",	fileLst);
				}

			}
		}

		_model.addAttribute("codeLst",				codeLst);
		_model.addAttribute("projectContractSel",	projectContractSel);
		_model.addAttribute("propFileUploadExts",	fileProp.getFileUploadExts());
		_model.addAttribute("propFileUploadSize",	fileProp.getFileUploadSize());

		if(_request.getRequestURI().equals("/project/contract/upd.do")) {
			// 계약 편집
			return "project.contract.upd";
		}else {
			// 변경 계약
			return "project.contract.change.upd";
		}
	}
	
	/**
	 * 입찰 정보
	 * @param _projectBidVO
	 * @param _model
	 * @return
	 */
	@GetMapping("/project/bidding/info.do")
	public String projectBiddingInfo(ProjectBidVO _projectBidVO, ModelMap _model) {

		List<String> linkIdLst = new ArrayList<String>();

		ProjectVO projectVO = new ProjectVO();
		projectVO.setJno(_projectBidVO.getProjectNo());
		
		ProjectVO projectSel		= projectService.projectSel(projectVO);
		ProjectBidVO projectBidSel	= projectBidService.projectBidSel(_projectBidVO);

		
		if(projectBidSel.getCreateUno()!=null) {
			/**
			 * 구매담당자 정보를 가져 온다.
			 */
			UserAuthVO _userAuthVO = new UserAuthVO();
			_userAuthVO.setUno(projectBidSel.getCreateUno());
			UserAuthVO userAuthSel = userAuthService.userAuthUnoSel(_userAuthVO);
			if(userAuthSel!=null) {
				_model.addAttribute("createUnoSel",	userAuthSel);
			}
		}
		
		if(projectBidSel.getLeUno()!=null) {
			/**
			 * 기술담당자 정보를 가져 온다.
			 */
			UserAuthVO _userAuthVO = new UserAuthVO();
			_userAuthVO.setUno(projectBidSel.getLeUno());
			UserAuthVO userAuthSel = userAuthService.userAuthUnoSel(_userAuthVO);
			if(userAuthSel!=null) {
				_model.addAttribute("leUnoSel",	userAuthSel);
			}
		}

		
		/**
		 * 입찰 참여가 있는지 확인
		 */
		ProjectBidCnoEstimateVO projectBidEstimateCnoVO = new ProjectBidCnoEstimateVO();
		projectBidEstimateCnoVO.setProjectNo(_projectBidVO.getProjectNo());
		projectBidEstimateCnoVO.setBidNo(_projectBidVO.getBidNo());
		
		List<CodeVO> codeLst = codeService.codeLst(new CodeVO("PROJECT".split(","), "BID_TYPE,BID_STATE,MONETARY_UNIT,REVENUE_STAMP".split(",")));

		linkIdLst.add(projectBidSel.getFiles());
		
		if(linkIdLst.size() > 0) {
			
			String[] linkId = linkIdLst.toArray(new String[linkIdLst.size()]);
			
			FileVO fileVO = new FileVO();
			fileVO.setArrLinkId(linkId);
			List<FileVO> fileLst = fileService.fileLst(fileVO);

			_model.addAttribute("fileLst",	fileLst);
		}

		
		if(StringUtils.defaultString(projectBidSel.getBidState()).equals("SB")) {
			/**
			 * 낙찰일 경우, 낙찰 업체를 조회
			 */
			ProjectBidCnoEstimateVO projectBidCnoEstimateVO = new ProjectBidCnoEstimateVO();
			projectBidCnoEstimateVO.setProjectNo(_projectBidVO.getProjectNo());
			projectBidCnoEstimateVO.setBidNo(_projectBidVO.getBidNo());
			
			ProjectBidCnoEstimateVO projectBidCnoEstimateSbSel = projectBidCnoEstimateService.projectBidCnoEstimateSbSel(projectBidCnoEstimateVO);

			if(projectBidCnoEstimateSbSel!=null) {
				
				UserCompanyManagerVO userCompanyManagerVO = new UserCompanyManagerVO();
				userCompanyManagerVO.setUserKey(projectBidCnoEstimateSbSel.getUserKey());
				
				List<UserCompanyManagerVO> userCompanyManagerLst = userCompanyManagerService.userCompanyManagerLst(userCompanyManagerVO);
				
				_model.addAttribute("userCompanyManagerLst",	userCompanyManagerLst);
			}
			
			/**
			 * 전자계약 작성 내역이 있는지 확인
			 */
			ProjectContractVO projectContractVO = new ProjectContractVO();
			projectContractVO.setBidNo(projectBidSel.getBidNo());
			
			int projectContractBidNoCnt = projectContractService.projectContractBidNoCnt(projectContractVO);
			
			_model.addAttribute("projectContractBidNoCnt",		projectContractBidNoCnt);
			_model.addAttribute("projectBidCnoEstimateSbSel",	projectBidCnoEstimateSbSel);
		}
		
		_model.addAttribute("codeLst",					codeLst);
		_model.addAttribute("projectSel",				projectSel);
		_model.addAttribute("projectBidSel",			projectBidSel);
		
		return "project.bidding.info";
	}
	
	
	@GetMapping("/project/bidding/anyone/sel.do")
	public String projectBiddingAnyoneSel() {
		return "project.bidding.anyone.sel";
	}
	
	@GetMapping("/project/contract/sel.do")
	public String projectContractSel(ProjectContractSearchVO _projectContractSearchVO, ModelMap _model, @AuthenticationPrincipal SecurityUser _securityUser) {
	
		
		boolean companyCheck	= false;
		if(_securityUser.getUserInfoVO().getArrUserRole() != null) {
			for(int i=0;i<_securityUser.getUserInfoVO().getArrUserRole().length;i++) {
				if(_securityUser.getUserInfoVO().getArrUserRole()[i].equals("COMPANY")) {
					companyCheck = true;
				}
			}
		}		

		List<String> linkIdLst = new ArrayList<String>();
		ProjectContractSearchVO projectContractSel = projectContractService.projectContractFinalSel(_projectContractSearchVO);
		if(projectContractSel!=null) {


			if(companyCheck) {

				if(StringUtils.defaultString(projectContractSel.getRevenueStamp()).equals("Y")) {
					
					Map<String, String> taxResultMap	= null;
					Map<String, String> resultMap		= new HashMap<String, String>();
					Map<String, String> taxParamMap		= new HashMap<String, String>();
					
					String targetUrl			= "";
					String root_path			= fileProp.getDocumentRootAttach();;
					String etsClientConfigPath	= root_path + "/data/config/ets-client-config.properties";
					String logConfigPath		= root_path + "/data/config/tinylog.properties";
					String szResultCode			= "";
					String szResultMessage		= "";
					
					String issueBizNo			= projectContractSel.getUserId().replaceAll("-", "");		// 업체 사업자 번호			****************
					String issueReqNo			= "";				// 발급신청 번호이며 unique_id같은 존재임 ->>> skip 처리
					String issueAmount			= "";				//전자수입인지 금액 ->>> skip 처리
					String mobileNumber			= projectContractSel.getCnoManagerHp();	//연락처 ->>> 업체 담당자 연락처
					String email				= projectContractSel.getCnoManagerEmail();        //이메일 ->>> 업체 담당자 이메일
					
					String contractTitle		= "";
					String contractParties		= "";
					String contractDate			= projectContractSel.getContractDay();	// 전자계약일
					String contractNo			= projectContractSel.getContractDay().replaceAll("-","").concat("-").concat(String.valueOf(projectContractSel.getContractNo()));	//계약 번호 ->>> 전자계약일-contractNo
					String contractNoSeq		= "001";	//계약 번호 차수 ->>> skip 처리
					//String contractAmount		= "650000000";	// 계약 금액

					String contractAmount		= String.valueOf(Math.round(projectContractSel.getDownPayment() * 1.1));	// 계약 금액

					String contractType			= "030";	//계약 타입 ->>> skip 처리
		
					//String inAmtDisable			= "Y";  //N 결제금액 수정가능 , Y 결제금액 수정 불가능 ->>> skip 처리
					//String individualYn			= "Y"; // N 사업자결제 우선  Y  개인결제 우선 ->>> skip 처리
		
					try {
						contractTitle			= URLEncoder.encode(projectContractSel.getTitle(),		"UTF-8");	// 계약명 ->>> 전자계약서 제목
						contractParties			= URLEncoder.encode(projectContractSel.getCompanyKor(),	"UTF-8");	// 기업명 ->>> 업체명
					} catch (UnsupportedEncodingException e) {
						e.printStackTrace();
					}       
					
					/**********************추가될 사항 인지세 절반값 구하기 ****************************************************************/
					//EtsHubManager etsHubManager = new EtsHubManager();
					EtsHubManager etsHubManager = null;
					try {
						etsHubManager	= new EtsHubManager(etsClientConfigPath, logConfigPath);
					} catch (EtsConfigurationException e) {
						e.printStackTrace();
					} catch (IOException e) {
						e.printStackTrace();
					}
					
					taxParamMap.put("contractType",		contractType);		// 거래(계약)종류코드 - 과세종류코드
					taxParamMap.put("contractAmount",	contractAmount);	// 계약금액
					
					try {
						taxResultMap = etsHubManager.getIssueTaxAmount(taxParamMap);
					} catch (Exception e) {
						e.printStackTrace();
					} //인지세 금액 구하기
		
					/*********************
					 * 인지세 금액 확인 필요
					 *********************/
					int iTaxAmount = 0;  //계약금액에 따른 인지세 금액
		
					if(taxResultMap.get("taxAmount") != null && !StringUtils.defaultString(taxResultMap.get("taxAmount")).equals("")) {
						iTaxAmount = Integer.parseInt(taxResultMap.get("taxAmount"));
					}
		
					//real 테스트시 최소 10원
					issueAmount = Integer.toString(iTaxAmount);//전자수입인지 결제 금액 세팅
					/**********************추가될 사항 인지세 절반값 구하기 ****************************************************************/
					
					// 1단계
					taxParamMap.put("contractNo", contractNo);            //계약번호
		
					try {
						resultMap = etsHubManager.getIssueReqNumber(taxParamMap);
					} catch (Exception e) {
						e.printStackTrace();
					}
					
					szResultCode		= (String) resultMap.get("resultCode");
					szResultMessage		= (String) resultMap.get("resultMessage");
		
					// 2단계
					if (szResultCode.equals("900")) {
					
					    String szPurchaseUrl			= (String) resultMap.get("purchaseUrl");
					    String szIssueDivisionCode		= (String) resultMap.get("issueDivisionCode");
					    issueReqNo = (String) resultMap.get("issueReqNo");
					
					    targetUrl = szPurchaseUrl + "?infToolMngNo=" + resultMap.get("infToolMngNo") + "&infToolBizNo=" + resultMap.get("infToolBizNo") + "&issueBizNo=" + issueBizNo + "&issueDivisionCode=" + szIssueDivisionCode + "&issueReqNo=" + issueReqNo + "&contractTitle=" + contractTitle + "&contractDate=" + contractDate + "&contractNo=" + contractNo + "&contractNoSeq=" + contractNoSeq + "&contractParties=" + contractParties + "&contractAmount=" + contractAmount + "&contractType=" + contractType + "&mobileNumber=" + mobileNumber + "&email=" + email + "&issueAmount=" + issueAmount;	
					}
		
					_model.addAttribute("targetUrl",		targetUrl);
					_model.addAttribute("contractNo",		contractNo);
					_model.addAttribute("contractAmount",	contractAmount);
					_model.addAttribute("contractTitle",	contractTitle);
					_model.addAttribute("contractDate",		contractDate);
					
				}else {
					
					_model.addAttribute("targetUrl",		"");
					_model.addAttribute("contractNo",		"");
					_model.addAttribute("contractAmount",	"");
					_model.addAttribute("contractTitle",	"");
					_model.addAttribute("contractDate",		"");

				}
			
			}else {

				_model.addAttribute("targetUrl",		"");
				_model.addAttribute("contractNo",		"");
				_model.addAttribute("contractAmount",	"");
				_model.addAttribute("contractTitle",	"");
				_model.addAttribute("contractDate",		"");

			}

			linkIdLst.add(projectContractSel.getFiles());
		}

		List<ProjectContractSearchVO> projectContractLst = projectContractService.projectContractLst(_projectContractSearchVO);
		if(projectContractLst.size() > 0) {
			ProjectContractSearchVO projectContractSearchVO = null;
			for(int i=0;i<projectContractLst.size();i++) {
				projectContractSearchVO = projectContractLst.get(i);
				if(projectContractSearchVO!=null) {
					linkIdLst.add(projectContractSearchVO.getFiles());
				}
			}
		}
		
		List<CodeVO> codeLst = codeService.codeLst(new CodeVO("PROJECT".split(","), "MONETARY_UNIT,REVENUE_STAMP".split(",")));

		if(linkIdLst.size() > 0) {
			
			String[] linkId = linkIdLst.toArray(new String[linkIdLst.size()]);
			
			FileVO fileVO = new FileVO();
			fileVO.setArrLinkId(linkId);
			List<FileVO> fileLst = fileService.fileLst(fileVO);

			_model.addAttribute("fileLst",	fileLst);
		}
		
		_model.addAttribute("codeLst",				codeLst);
		_model.addAttribute("projectContractSel",	projectContractSel);
		_model.addAttribute("projectContractLst",	projectContractLst);
		
		return "project.contract.sel";
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	/**
	 * 입찰 내역
	 * @param _projectBidSearchVO
	 * @param _model
	 * @param _securityUser
	 * @return
	 */
	@GetMapping("/project/bidding/lst.do")
	public String projectBiddingLst(ProjectBidSearchVO _projectBidSearchVO, HttpServletRequest _request, ModelMap _model, @AuthenticationPrincipal SecurityUser _securityUser) {

		boolean authCheck		= false;
		boolean managerCheck	= false;
		boolean companyCheck	= false;
		
		HttpSession session		= _request.getSession();

		if(_securityUser.getUserInfoVO().getArrUserRole() != null) {
			for(int i=0;i<_securityUser.getUserInfoVO().getArrUserRole().length;i++) {
				if(_securityUser.getUserInfoVO().getArrUserRole()[i].equals("SUPERADMIN") || _securityUser.getUserInfoVO().getArrUserRole()[i].equals("ADMIN")) {
					authCheck = true;
					_projectBidSearchVO.setUno(_securityUser.getUserInfoVO().getUno());
				}
				if(_securityUser.getUserInfoVO().getArrUserRole()[i].equals("MANAGER")) {
					managerCheck = true;
					_projectBidSearchVO.setUno(_securityUser.getUserInfoVO().getUno());
				}
				if(_securityUser.getUserInfoVO().getArrUserRole()[i].equals("COMPANY")) {
					companyCheck = true;
					_projectBidSearchVO.setCno(_securityUser.getUserInfoVO().getCno());
				}
			}
		}

		List<CodeVO> codeLst = codeService.codeLst(new CodeVO("PROJECT".split(","), "BID_TYPE,BID_STATE".split(",")));

		if(_projectBidSearchVO.getMnId().equals("ecf9e969-fccb-4191-91eb-48c631698cd3")) {
			/**
			 * 공개 중인 입찰
			 */
			_projectBidSearchVO.setBidType("01");
			_projectBidSearchVO.setSearchBidStateType("public");
		}else if(_projectBidSearchVO.getMnId().equals("cb9476de-8f5a-4714-8210-7b40f803ef52")) {
			/**
			 * 나의 진행중인 입찰
			 */
			_projectBidSearchVO.setSearchBidStateType("ongoing");
			_projectBidSearchVO.setSearchAuthCheck(authCheck);
			_projectBidSearchVO.setSearchManagerCheck(managerCheck);
			_projectBidSearchVO.setSearchCompanyCheck(companyCheck);
			_projectBidSearchVO.setLeUno(_securityUser.getUserInfoVO().getUno());
			_projectBidSearchVO.setCreateUno(_securityUser.getUserInfoVO().getUno());
		}else if(_projectBidSearchVO.getMnId().equals("349e3b90-4c33-4688-92b4-c83305d02431")) {
			/**
			 * 종료된 입찰
			 */
			_projectBidSearchVO.setSearchCompanyCheck(companyCheck);
			_projectBidSearchVO.setSearchBidStateType("complete");
		}

		if(session.getAttribute("mainProjectJno")!=null) {
			_projectBidSearchVO.setSettingJno(Integer.parseInt(String.valueOf(session.getAttribute("mainProjectJno"))));
		}
		
		PagingInfo pagingInfo = new PagingInfo(_projectBidSearchVO);
		pagingInfo.setTotalRecord(projectBidService.projectBidSearchCnt(_projectBidSearchVO));
		pagingInfo.setDataList(projectBidService.projectBidSearchLst(_projectBidSearchVO));
		pagingInfo.setAction("/project/bidding/lst.do");
		//pagingInfo.setParameter(HttpUtil.getParameter("grpCd,grpNm,code,codeNm", _projectSearchVO));
		
		_model.addAttribute("pagingInfo",	pagingInfo);
		_model.addAttribute("codeLst",		codeLst);

		
		return "project.bidding.lst";
	}

	@GetMapping("/project/contract/lst.do")
	public String projectContractLst(ProjectContractSearchVO _projectContractSearchVO, HttpServletRequest _request, ModelMap _model, @AuthenticationPrincipal SecurityUser _securityUser) {

		boolean authCheck		= false;
		boolean managerCheck	= false;
		boolean companyCheck	= false;

		HttpSession session		= _request.getSession();

		if(_securityUser.getUserInfoVO().getArrUserRole() != null) {
			for(int i=0;i<_securityUser.getUserInfoVO().getArrUserRole().length;i++) {
				
				if(_securityUser.getUserInfoVO().getArrUserRole()[i].equals("SUPERADMIN") || _securityUser.getUserInfoVO().getArrUserRole()[i].equals("ADMIN")) {
					authCheck = true;
					_projectContractSearchVO.setUno(_securityUser.getUserInfoVO().getUno());
				}
				if(_securityUser.getUserInfoVO().getArrUserRole()[i].equals("MANAGER")) {
					managerCheck = true;
					_projectContractSearchVO.setUno(_securityUser.getUserInfoVO().getUno());
				}
				if(_securityUser.getUserInfoVO().getArrUserRole()[i].equals("COMPANY")) {
					companyCheck = true;
					_projectContractSearchVO.setCno(_securityUser.getUserInfoVO().getCno());
				}
			}
		}

		_projectContractSearchVO.setSearchAuthCheck(authCheck);
		_projectContractSearchVO.setSearchManagerCheck(managerCheck);
		_projectContractSearchVO.setSearchCompanyCheck(companyCheck);
		
		if(_projectContractSearchVO.getMnId().equals("bbda97d2-4fe1-4413-9180-8e94c3cbe8c5")) {
			// 진행 중인 계약 
			_projectContractSearchVO.setSearchContractStateType("ongoing");
		}else if(_projectContractSearchVO.getMnId().equals("df78789b-c34c-48a8-b0f1-dc7f90f28b77")) {
			// 종료된 계약 
			_projectContractSearchVO.setSearchContractStateType("complete");
		}
		
		List<CodeVO> codeLst = codeService.codeLst(new CodeVO("PROJECT".split(","), "MONETARY_UNIT".split(",")));

		if(session.getAttribute("mainProjectJno")!=null) {
			_projectContractSearchVO.setSettingJno(Integer.parseInt(String.valueOf(session.getAttribute("mainProjectJno"))));
		}

		PagingInfo pagingInfo = new PagingInfo(_projectContractSearchVO);
		pagingInfo.setTotalRecord(projectContractService.projectContractSearchCnt(_projectContractSearchVO));
		pagingInfo.setDataList(projectContractService.projectContractSearchLst(_projectContractSearchVO));
		pagingInfo.setAction("/project/contract/lst.do");
		//pagingInfo.setParameter(HttpUtil.getParameter("grpCd,grpNm,code,codeNm", _projectSearchVO));
		
		_model.addAttribute("pagingInfo",	pagingInfo);
		_model.addAttribute("codeLst",		codeLst);

		return "project.contract.lst";
	}

	@GetMapping("/project/contract/ins.do")
	public String projectContractIns(ProjectContractVO _projectContractVO, ModelMap _model, @AuthenticationPrincipal SecurityUser _securityUser) {
		
		List<CodeVO> codeLst = codeService.codeLst(new CodeVO("PROJECT".split(","), "MONETARY_UNIT,REVENUE_STAMP".split(",")));
		
		_model.addAttribute("codeLst",				codeLst);
		_model.addAttribute("propFileUploadExts",	fileProp.getFileUploadExts());
		_model.addAttribute("propFileUploadSize",	fileProp.getFileUploadSize());
		
		return "project.contract.ins";
	}

	
	
	
	/**
	 * 입찰 내역 : 구매담당자
	 * @param _projectVO
	 * @param _projectBidVO
	 * @param _model
	 * @param _securityUser
	 * @return
	 */
	@GetMapping("/project/bidding/manager/lst.do")
	public String projectBiddingManagerLst(ProjectBidVO _projectBidVO, ModelMap _model, @AuthenticationPrincipal SecurityUser _securityUser) {

		List<String> linkIdLst = new ArrayList<String>();

		ProjectVO projectVO = new ProjectVO();
		projectVO.setJno(_projectBidVO.getProjectNo());

		ProjectBidCnoVO projectBidCnoVO = new ProjectBidCnoVO();
		projectBidCnoVO.setProjectNo(_projectBidVO.getProjectNo());
		projectBidCnoVO.setBidNo(_projectBidVO.getBidNo());
				
		ProjectVO projectSel = projectService.projectSel(projectVO);
		ProjectBidVO projectBidSel = projectBidService.projectBidSel(_projectBidVO);
		
		/**
		 * 권한 체크
		 */
		boolean authCheck		= false;
		boolean managerCheck	= false;
		
		if(_securityUser.getUserInfoVO().getArrUserRole() != null) {
			for(int i=0;i<_securityUser.getUserInfoVO().getArrUserRole().length;i++) {
				if(_securityUser.getUserInfoVO().getArrUserRole()[i].equals("SUPERADMIN") || _securityUser.getUserInfoVO().getArrUserRole()[i].equals("ADMIN")) {
					authCheck = true;
				}
			}
		}

		if(projectBidSel.getCreateUno()!=null) {
			if(_securityUser.getUserInfoVO().getUno() != null) {
				if(projectBidSel.getCreateUno().equals(_securityUser.getUserInfoVO().getUno())) {
					/**
					 * 해당 입찰 정보의 참여자(구매담당자) 인지 확인
					 */
					managerCheck = true;
				}
			}
		}
		
		if(authCheck || managerCheck) {
			/**
			 * 권한이 있는 사용자 : SUPERADMIN, ADMIN, MANAGER
			 */

			ProjectBidCnoEstimateVO projectBidCnoEstimateVO = new ProjectBidCnoEstimateVO();
			projectBidCnoEstimateVO.setProjectNo(_projectBidVO.getProjectNo());
			projectBidCnoEstimateVO.setBidNo(_projectBidVO.getBidNo());

			List<ProjectBidCnoEstimateVO> projectBidCnoEstimateLst = projectBidCnoEstimateService.projectBidCnoEstimateLst(projectBidCnoEstimateVO);

			projectBidCnoEstimateLst.forEach(projectBidCnoEstimate -> {
				Optional.ofNullable(projectBidCnoEstimate).ifPresent(estData -> {
					UserCompanyManagerVO userCompanyManagerSearch = new UserCompanyManagerVO();
					userCompanyManagerSearch.setCode(estData.getCnoManagerCode());
					UserCompanyManagerVO userCompanyManagerVO = userCompanyManagerService.userCompanyManagerSel(userCompanyManagerSearch);
					Optional.ofNullable(userCompanyManagerVO).ifPresent(manager -> {
						projectBidCnoEstimate.setCnoManager(manager);
					});

					Optional.ofNullable(estData).ifPresent(data -> {
						linkIdLst.add(data.getEstimateId());
						linkIdLst.add(data.getResultId());
					});
				});
			});

			if(projectBidSel.getBidType().equals("02")) {
				/**
				 * 지명입찰 일 경우 업체 내역 조회
				 */
				List<ProjectBidCnoVO> projectBidCnoLst = projectBidCnoService.projectBidCnoLst(projectBidCnoVO);
				_model.addAttribute("projectBidCnoLst",	projectBidCnoLst);
			}

			if(projectBidSel.getBidType().equals("01")) {
				
				/**
				 * 견적서를 제출할 수 있는 업체 정보
				 */
				List<ProjectBidCnoEstimateVO> projectBidCnoEstimateAvailableLst = null;
				if(projectBidSel.getEstimateOrder() != null) {
					projectBidCnoEstimateAvailableLst = projectBidCnoEstimateService.projectBidCnoEstimateAvailableLst(projectBidCnoEstimateVO);
				}else{
					if(projectBidSel.getBidOrder() > 0) {
						projectBidCnoEstimateAvailableLst = projectBidCnoEstimateService.projectBidCnoEstimateAvailableLst(projectBidCnoEstimateVO);
					}
				}
				_model.addAttribute("projectBidCnoEstimateAvailableLst",	projectBidCnoEstimateAvailableLst);
				
			}else if(projectBidSel.getBidType().equals("02")) {
				
				/**
				 * 견적서를 제출할 수 있는 업체 정보
				 */
				List<ProjectBidCnoVO> projectBidCnoAvailableLst = projectBidCnoService.projectBidCnoAvailableLst(projectBidCnoVO);

				_model.addAttribute("projectBidCnoAvailableLst",	projectBidCnoAvailableLst);
				
			}

			/**
			 * 현재 차수에 견적서를 제출한 업체
			 */
			List<ProjectBidCnoEstimateVO> projectBidCnoEstimateOrderLst = projectBidCnoEstimateService.projectBidCnoEstimateOrderLst(projectBidCnoEstimateVO);

			_model.addAttribute("projectBidCnoEstimateOrderLst",		projectBidCnoEstimateOrderLst);
			_model.addAttribute("projectBidCnoEstimateLst",				projectBidCnoEstimateLst);
			
		}

		if(linkIdLst.size() > 0) {
			
			String[] linkId = linkIdLst.toArray(new String[linkIdLst.size()]);
			
			FileVO fileVO = new FileVO();
			fileVO.setArrLinkId(linkId);
			List<FileVO> fileLst = fileService.fileLst(fileVO);

			_model.addAttribute("fileLst",	fileLst);
		}
		
		
		List<CodeVO> codeLst = codeService.codeLst(new CodeVO("PROJECT".split(","), "BID_STATE".split(",")));

		
		_model.addAttribute("codeLst",				codeLst);
		_model.addAttribute("projectSel",			projectSel);
		_model.addAttribute("projectBidSel",		projectBidSel);
		_model.addAttribute("propFileUploadExts",	fileProp.getFileUploadExts());
		_model.addAttribute("propFileUploadSize",	fileProp.getFileUploadSize());

		return "project.bidding.manager.lst";
	}
	
	
	/**
	 * 프로젝트 입찰 참여 : 협력업체 일 경우
	 * @param _projectBidVO
	 * @param _model
	 * @param _securityUser
	 * @return
	 */
	@GetMapping("/project/bidding/company/ins.do")
	public String projectBiddingCompanyIns(ProjectBidVO _projectBidVO, ModelMap _model, @AuthenticationPrincipal SecurityUser _securityUser) {

		/**
		 * 참여한 입찰 정보를 조회
		 */
		
		List<String> linkIdLst = new ArrayList<String>();
		
		boolean companyCheck = false;
		if(_securityUser.getUserInfoVO().getArrUserRole() != null) {
			for(int i=0;i<_securityUser.getUserInfoVO().getArrUserRole().length;i++) {
				if(_securityUser.getUserInfoVO().getArrUserRole()[i].equals("COMPANY")) {
					companyCheck = true;
				}
			}
		}

		
		if(companyCheck) {
			
			/**
			 * 업체로 로그인 했을 경우
			 * 최소 영업이 한명 있는지 확인
			 */
			
			UserCompanyManagerVO userCompanyManagerVO = new UserCompanyManagerVO();
			userCompanyManagerVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
			
			int salesGubunCnt = userCompanyManagerService.userCompanyManagerSalesGubunCnt(userCompanyManagerVO);
			
			_model.addAttribute("salesGubunCnt",	salesGubunCnt);
			
		}
		
		
		ProjectVO projectVO = new ProjectVO();
		projectVO.setJno(_projectBidVO.getProjectNo());

		ProjectBidCnoVO projectBidCnoVO = new ProjectBidCnoVO();
		projectBidCnoVO.setProjectNo(_projectBidVO.getProjectNo());
		projectBidCnoVO.setBidNo(_projectBidVO.getBidNo());
				
		ProjectVO projectSel = projectService.projectSel(projectVO);
		ProjectBidVO projectBidSel = projectBidService.projectBidSel(_projectBidVO);
		
		// 지명 입찰 일 경우 / 
		if(projectBidSel.getBidType().equals("02")) {
			List<ProjectBidCnoVO> projectBidCnoLst = projectBidCnoService.projectBidCnoLst(projectBidCnoVO);
			_model.addAttribute("projectBidCnoLst",	projectBidCnoLst);
		}	
		
		
		
		
		
		
		
		
		
		
		
		
		
		/**
		 * 협력업체 일 경우, 견적서 제출 정보를 조회
		 */

		ProjectBidCnoEstimateVO projectBidCnoEstimateVO = new ProjectBidCnoEstimateVO();
		projectBidCnoEstimateVO.setProjectNo(_projectBidVO.getProjectNo());
		projectBidCnoEstimateVO.setBidNo(_projectBidVO.getBidNo());
		projectBidCnoEstimateVO.setBidOrder(projectBidSel.getBidOrder());
		projectBidCnoEstimateVO.setEstimateOrder(projectBidSel.getEstimateOrder());
		projectBidCnoEstimateVO.setCno(_securityUser.getUserInfoVO().getCno());
		
		
		/**
		 * 현재 차수에서 참여 여부 
		 */
		ProjectBidCnoEstimateVO projectBidCnoEstimateUniqueSel = projectBidCnoEstimateService.projectBidCnoEstimateUniqueSel(projectBidCnoEstimateVO);

		if(projectBidCnoEstimateUniqueSel != null) {
			linkIdLst.add(projectBidCnoEstimateUniqueSel.getEstimateId());
		}
		
		_model.addAttribute("projectBidCnoEstimateUniqueSel",	projectBidCnoEstimateUniqueSel);


		/**
		 * 제출된 견적서 목록
		 */
		List<ProjectBidCnoEstimateVO> projectBidCnoEstimateLst = projectBidCnoEstimateService.projectBidCnoEstimateLst(projectBidCnoEstimateVO);

		projectBidCnoEstimateLst.forEach(projectBidCnoEstimate -> {
			Optional.ofNullable(projectBidCnoEstimate).ifPresent(estData -> {
				UserCompanyManagerVO userCompanyManagerSearch = new UserCompanyManagerVO();
				userCompanyManagerSearch.setCode(estData.getCnoManagerCode());
				UserCompanyManagerVO userCompanyManagerVO = userCompanyManagerService.userCompanyManagerSel(userCompanyManagerSearch);
				Optional.ofNullable(userCompanyManagerVO).ifPresent(manager -> {
					projectBidCnoEstimate.setCnoManager(manager);
				});

				Optional.ofNullable(estData).ifPresent(data -> {
					linkIdLst.add(data.getEstimateId());
					linkIdLst.add(data.getResultId());
				});
			});
		});

		_model.addAttribute("projectBidCnoEstimateLst",	projectBidCnoEstimateLst);
				
		linkIdLst.add(projectBidSel.getFiles());
		
		if(linkIdLst.size() > 0) {
			
			String[] linkId = linkIdLst.toArray(new String[linkIdLst.size()]);
			
			FileVO fileVO = new FileVO();
			fileVO.setArrLinkId(linkId);
			List<FileVO> fileLst = fileService.fileLst(fileVO);

			_model.addAttribute("fileLst",	fileLst);
		}
		
		_model.addAttribute("projectSel",			projectSel);
		_model.addAttribute("projectBidSel",		projectBidSel);
		_model.addAttribute("propFileUploadExts",	fileProp.getFileUploadExts());
		_model.addAttribute("propFileUploadSize",	fileProp.getFileUploadSize());
		
		return "project.bidding.company.ins";
	}

	
	
	
	
	
	@GetMapping("/project/bidding/le/lst.do")
	public String projectBiddingLeLst(ProjectVO _projectVO, ProjectBidVO _projectBidVO, ModelMap _model, @AuthenticationPrincipal SecurityUser _securityUser) {

		
		List<String> linkIdLst = new ArrayList<String>();
		
		ProjectVO projectVO = new ProjectVO();
		projectVO.setJno(_projectBidVO.getProjectNo());

		ProjectBidCnoVO projectBidCnoVO = new ProjectBidCnoVO();
		projectBidCnoVO.setProjectNo(_projectBidVO.getProjectNo());
		projectBidCnoVO.setBidNo(_projectBidVO.getBidNo());
				
		ProjectVO projectSel = projectService.projectSel(projectVO);
		ProjectBidVO projectBidSel = projectBidService.projectBidSel(_projectBidVO);

		
		/**
		 * 권한 체크
		 */
		boolean authCheck = false;
		if(_securityUser.getUserInfoVO().getArrUserRole() != null) {
			for(int i=0;i<_securityUser.getUserInfoVO().getArrUserRole().length;i++) {
				if(_securityUser.getUserInfoVO().getArrUserRole()[i].equals("SUPERADMIN") || _securityUser.getUserInfoVO().getArrUserRole()[i].equals("ADMIN")) {
					authCheck = true;
				}
			}
		}

		boolean leCheck = false;
		if(projectBidSel.getLeUno()!=null) {
			if(_securityUser.getUserInfoVO().getUno() != null) {
				if(projectBidSel.getLeUno().equals(_securityUser.getUserInfoVO().getUno())) {
					/**
					 * 입찰 정보에 등록된 LE와 로그인한 사용자 비교
					 */
					leCheck = true;
				}
			}
		}

		
		/**
		 * 지명입찰 일 경우 조회
		 */
		if(projectBidSel.getBidType().equals("02")) {
			List<ProjectBidCnoVO> projectBidCnoLst = projectBidCnoService.projectBidCnoLst(projectBidCnoVO);
			_model.addAttribute("projectBidCnoLst",	projectBidCnoLst);
		}		
		
		
		if(authCheck || leCheck) {
			/**
			 * 권한이 있는 사용자 : SUPERADMIN, ADMIN, LE
			 */

			ProjectBidCnoEstimateVO projectBidCnoEstimateVO = new ProjectBidCnoEstimateVO();
			projectBidCnoEstimateVO.setProjectNo(_projectBidVO.getProjectNo());
			projectBidCnoEstimateVO.setBidNo(_projectBidVO.getBidNo());

			List<ProjectBidCnoEstimateVO> projectBidCnoEstimateLst = projectBidCnoEstimateService.projectBidCnoEstimateLst(projectBidCnoEstimateVO);

			projectBidCnoEstimateLst.forEach(projectBidCnoEstimate -> {
				Optional.ofNullable(projectBidCnoEstimate).ifPresent(estData -> {
					UserCompanyManagerVO userCompanyManagerSearch = new UserCompanyManagerVO();
					userCompanyManagerSearch.setCode(estData.getCnoManagerCode());
					UserCompanyManagerVO userCompanyManagerVO = userCompanyManagerService.userCompanyManagerSel(userCompanyManagerSearch);
					Optional.ofNullable(userCompanyManagerVO).ifPresent(manager -> {
						projectBidCnoEstimate.setCnoManager(manager);
					});

					Optional.ofNullable(estData).ifPresent(data -> {
						linkIdLst.add(data.getEstimateId());
						linkIdLst.add(data.getResultId());
					});
				});
			});

			_model.addAttribute("projectBidCnoEstimateLst",	projectBidCnoEstimateLst);
			
			
		}

		if(linkIdLst.size() > 0) {
			
			String[] linkId = linkIdLst.toArray(new String[linkIdLst.size()]);
			
			FileVO fileVO = new FileVO();
			fileVO.setArrLinkId(linkId);
			List<FileVO> fileLst = fileService.fileLst(fileVO);

			_model.addAttribute("fileLst",	fileLst);
		}
		
		_model.addAttribute("projectSel",			projectSel);
		_model.addAttribute("projectBidSel",		projectBidSel);
		_model.addAttribute("propFileUploadExts",	fileProp.getFileUploadExts());
		_model.addAttribute("propFileUploadSize",	fileProp.getFileUploadSize());

		return "project.bidding.le.lst";
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	/**
	 * 팝업 : 프로젝트 목록
	 * @param _projectSearchVO
	 * @param _model
	 * @return
	 */
	@GetMapping("/popup/project/lst.do")
	public String popupProjectLst(ProjectSearchVO _projectSearchVO, ModelMap _model, @AuthenticationPrincipal SecurityUser _securityUser) {

		if(_securityUser.getUserInfoVO().getArrUserRole() != null) {
			for(int i=0;i<_securityUser.getUserInfoVO().getArrUserRole().length;i++) {
				switch (_securityUser.getUserInfoVO().getArrUserRole()[i]) {
					case "SUPERADMIN":
					case "ADMIN":
						_projectSearchVO.setSearchAdminProject("Y");
						_projectSearchVO.setUno(_securityUser.getUserInfoVO().getUno());
						break;
					case "MANAGER":
						// 매니저일 경우
						_projectSearchVO.setSearchManagerProject("Y");
						_projectSearchVO.setUno(_securityUser.getUserInfoVO().getUno());
						break;
					case "COMPANY":
						// 협력업체일 경우
						_projectSearchVO.setSearchCompanyProject("Y");
						_projectSearchVO.setCno(_securityUser.getUserInfoVO().getCno());
						break;
				}
			}
		}

		PagingInfo pagingInfo = new PagingInfo(_projectSearchVO);
		
		pagingInfo.setTotalRecord(projectService.projectSearchCnt(_projectSearchVO));
		pagingInfo.setDataList(projectService.projectSearchLst(_projectSearchVO));

		_model.addAttribute("pagingInfo",	pagingInfo);
		
		return "popup.project.lst";
	}

	
	
	
	
	
	
	/**
	 * 프로젝트 목록
	 * @param _projectSearchVO
	 * @param _model
	 * @return
	 */
	@GetMapping("/project/lst.do")
	public String projectLst(ProjectSearchVO _projectSearchVO, ModelMap _model) {

		PagingInfo pagingInfo = new PagingInfo(_projectSearchVO);
		
		pagingInfo.setTotalRecord(projectService.projectSearchCnt(_projectSearchVO));
		pagingInfo.setDataList(projectService.projectSearchLst(_projectSearchVO));
		pagingInfo.setAction("/project/lst.do");
		//pagingInfo.setParameter(HttpUtil.getParameter("grpCd,grpNm,code,codeNm", _projectSearchVO));
		
		_model.addAttribute("pagingInfo",	pagingInfo);
		
		return "project.lst";
	}

	
	
	

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	/**
	 * 입찰 수정
	 * @param _projectBidVO
	 * @param _model
	 * @return
	 */
	@GetMapping({"/project/public/bidding/upd.do","/project/bidding/upd.do"})
	public String projectOngoingBiddingUpd(ProjectBidVO _projectBidVO, HttpServletRequest _request, ModelMap _model) {

		ProjectVO projectVO = new ProjectVO();
		ProjectBidCnoVO projectBidCnoVO = new ProjectBidCnoVO();
		List<String> linkIdLst = new ArrayList<String>();
		List<CodeVO> codeLst = codeService.codeLst(new CodeVO("PROJECT".split(","), "BID_TYPE".split(",")));
		
		projectVO.setJno(_projectBidVO.getProjectNo());
		projectBidCnoVO.setProjectNo(_projectBidVO.getProjectNo());
		projectBidCnoVO.setBidNo(_projectBidVO.getBidNo());
		
		ProjectVO projectSel = projectService.projectSel(projectVO);
		ProjectBidVO projectBidSel = projectBidService.projectBidSel(_projectBidVO);
		
		if(projectBidSel.getCreateUno()!=null) {
			/**
			 * 구매담당자 정보를 가져 온다.
			 */
			UserAuthVO _userAuthVO = new UserAuthVO();
			_userAuthVO.setUno(projectBidSel.getCreateUno());
			UserAuthVO userAuthSel = userAuthService.userAuthUnoSel(_userAuthVO);
			if(userAuthSel!=null) {
				_model.addAttribute("createUnoSel",	userAuthSel);
			}
		}
		
		if(projectBidSel.getLeUno()!=null) {
			/**
			 * 기술담당자 정보를 가져 온다.
			 */

			UserAuthVO _userAuthVO = new UserAuthVO();
			_userAuthVO.setUno(projectBidSel.getLeUno());
			UserAuthVO userAuthSel = userAuthService.userAuthUnoSel(_userAuthVO);
			if(userAuthSel!=null) {
				_model.addAttribute("leUnoSel",	userAuthSel);
			}
			
		}

		
		List<ProjectBidCnoVO> projectBidCnoLst = projectBidCnoService.projectBidCnoLst(projectBidCnoVO);
		
		linkIdLst.add(projectBidSel.getFiles());
		
		if(linkIdLst.size() > 0) {
			
			String[] linkId = linkIdLst.toArray(new String[linkIdLst.size()]);
			
			FileVO fileVO = new FileVO();
			fileVO.setArrLinkId(linkId);
			List<FileVO> fileLst = fileService.fileLst(fileVO);

			_model.addAttribute("fileLst",	fileLst);
		}
		
		
		_model.addAttribute("codeLst",			codeLst);
		_model.addAttribute("projectSel",		projectSel);
		_model.addAttribute("projectBidSel",	projectBidSel);
		_model.addAttribute("projectBidCnoLst",	projectBidCnoLst);
		_model.addAttribute("propFileUploadExts",	fileProp.getFileUploadExts());
		_model.addAttribute("propFileUploadSize",	fileProp.getFileUploadSize());

		
		if(_request.getRequestURI().equals("/project/public/bidding/upd.do")) {
			_model.addAttribute("pageUri",		"/project/public/bidding/sel.do");
		}else {
			_model.addAttribute("pageUri",		"/project/ongoing/bidding/sel.do");
		}
		
		return "project.bidding.upd";
	}

	
	
	
	
	
	

	@GetMapping("/project/contract/revenuestamp/purchase/check.do")
	public String projectContractRevenuestampPurchaseCheck(ProjectContractVO _projectContractVO, HttpServletRequest _request, ModelMap _model) {
		
		
		//설정한 config 경로
		//String root_path = "D:/Workspace3/.metadata/.plugins/org.eclipse.wst.server.core/tmp0/wtpwebapps/ktnet_new2/";
		String root_path			= fileProp.getDocumentRootAttach();
		String etsClientConfigPath	= root_path + "/data/config/ets-client-config.properties";
		String logConfigPath		= root_path + "/data/config/tinylog.properties";
		
		//get param
		String contractNo			= _request.getParameter("issueContractNo");
		String contractAmount		= _request.getParameter("issueContractAmount");
//		String contractTitle		= _request.getParameter("issueContractTitle");
//		String contractDate			= _request.getParameter("issueContractDate");
				
		Map<String, String> paramMap = new HashMap<String, String>();
		String sContractNoSeq = "all";      //계약번호차수
		
		paramMap.put("contractNo", contractNo);        //계약번호

		int sum = 0;
		int listNum = 0;
		
		EtsHubManager etsHubManager = null;
		try {
			etsHubManager = new EtsHubManager(etsClientConfigPath, logConfigPath);
		} catch (EtsConfigurationException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	       
		Map<String, String> taxParamMap = new HashMap<String, String>();
		taxParamMap.put("contractType", "030");                       //거래(계약)종류코드 - 과세종류코드
	    taxParamMap.put("contractAmount", contractAmount);    //계약금액

		Map<String, String> taxResultMap = null;
		try {
			taxResultMap = etsHubManager.getIssueTaxAmount(taxParamMap);
		} catch (Exception e) {
			e.printStackTrace();
		} //인지세 금액 구하기
		String taxAmount = (String)  taxResultMap.get("taxAmount") ;  //계약금액에 따른 인지세 금액
		
		paramMap.put("contractNoSeq", sContractNoSeq);         
		Map<String, String> resultMap = null;
		try {
			resultMap = etsHubManager.getIssueCfrmPayList(paramMap);
		} catch (Exception e) {
			e.printStackTrace();
		} //납부내역 조회하기
		
		
		ArrayList resultList = null;
		try {
			resultList = JsonUtil.toObject(resultMap.get("resultList"), ArrayList.class);
		} catch (IOException e) {
			e.printStackTrace();
		}

		Map map = null;
		for(int i = 0 ; i < resultList.size() ; i++){
			
			map = (Map)resultList.get(i);
			sum = sum + Integer.parseInt((String) map.get("paymentAmount"));
			listNum++;

		}
		
		_model.addAttribute("sum",			sum);
		_model.addAttribute("taxAmount",	taxAmount);
		
		return "project.contract.revenuestamp.purchase.check";
	}

	@GetMapping("/project/contract/revenuestamp/purchase/issue.do")
	public String projectContractRevenuestampPurchaseIssue(ProjectContractVO _projectContractVO, HttpServletRequest _request, ModelMap _model) {

		ProjectContractSearchVO projectContractSearchVO = new ProjectContractSearchVO();
		projectContractSearchVO.setProjectNo(_projectContractVO.getProjectNo());
		projectContractSearchVO.setContractNo(_projectContractVO.getContractNo());
		
		ProjectContractSearchVO projectContractSel = projectContractService.projectContractFinalSel(projectContractSearchVO);
		
		
		if(projectContractSel!=null) {
			
			List<String> linkIdLst = new ArrayList<String>();

			String root_path	= fileProp.getDocumentRootAttach();
			String upload_path	= root_path + "/sign/";
//			String pdfFileName	= "원본.pdf";
			String pdfFileName	= "";
					
			linkIdLst.add(projectContractSel.getFiles());
			
			if(linkIdLst.size() > 0) {
				
				String[] linkId = linkIdLst.toArray(new String[linkIdLst.size()]);
				
				FileVO fileVO = new FileVO();
				fileVO.setArrLinkId(linkId);
				List<FileVO> fileLst = fileService.fileLst(fileVO);
				if(fileLst.size()>0) {
					for(int i=0;i<fileLst.size();i++) {
						fileVO = fileLst.get(i);
						if(fileVO!=null) {
							if(fileVO.getGubun().equals("02")) {
								upload_path = fileVO.getFileRealPath();
								pdfFileName = fileVO.getPfile();
							}
						}
					}
				}
				
			}
			
			File f = new File(root_path+upload_path, pdfFileName);

			Map<String, String> paramMap = new HashMap<String, String>();
	        
	        paramMap.put("contractNo",		_projectContractVO.getIssueContractNo());	// 계약번호
			paramMap.put("contractTitle",	_projectContractVO.getIssueContractTitle());
	        paramMap.put("contractDate",	_projectContractVO.getIssueContractDate().replaceAll("-", ""));	// 거래(계약)체결일
	        paramMap.put("contractAmount",	_projectContractVO.getIssueContractAmount());	// 거래(계약)금액
	        paramMap.put("contractType",	"030"); // 거래(계약) 타입, 하도급 계약 기본값 030으로 고정
	        
	        
	        // 계약 원본파일 경로
	        //paramMap.put("contractFilePath", "D:\\workspace3\\ktnet\\data\\test\\2차서명.pdf");
	        paramMap.put("contractFilePath",	f.toString());
	        // 전자수입인지 발급 전자문서 파일 경로
	        //paramMap.put("stampPdfPath", "D:\\workspace3\\ktnet\\data\\test\\2차서명.pdf");
	        paramMap.put("stampPdfPath",		f.toString());

	        String etsClientConfigPath	= root_path+"/data/config/ets-client-config.properties";
	    	String logConfigPath		= root_path+"/data/config/tinylog.properties";
			
	    	EtsHubManager etsHubManager		= null;
	        Map<String, String> resultMap	= null;
			try {
				etsHubManager	= new EtsHubManager(etsClientConfigPath, logConfigPath);
				resultMap		= etsHubManager.pdfFormStampIssueChange(paramMap);
			} catch (Exception e) {
				e.printStackTrace();
			}
				
			ProjectContractVO projectContractVO = new ProjectContractVO();
			projectContractVO.setProjectNo(projectContractSel.getProjectNo());
			projectContractVO.setContractNo(projectContractSel.getContractNo());
			projectContractVO.setRevenueStamp("Y");
			projectContractVO.setContractState("F");
			projectContractService.projectContractStateUpd(projectContractVO);
			
		}
		
		return "project.contract.revenuestamp.purchase.issue";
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
	public class RestProjectController {

		/**
		 * 전자입찰 생성
		 * @param _projectBidVO
		 * @param _projectBidCnoVO
		 * @param _fileTempVO
		 * @param _bindingResult
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/project/bidding/ins.do")
		public HashMap<String, Object> projectBiddingInsAJAX(FileTempVO _fileTempVO, ProjectBidCnoVO _projectBidCnoVO, ProjectBidVO _projectBidVO, BindingResult _bindingResult, @AuthenticationPrincipal SecurityUser _securityUser){
			new ProjectBidValidator().validate(_projectBidVO, _bindingResult);
			if (_bindingResult.hasErrors()) {
				return ValidatorUtil.resultError(_bindingResult);
			}else{
				_projectBidVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
				_projectBidVO.setReguser(_securityUser.getUserInfoVO().getUserKey());
				int result = projectBidService.projectBidIns(_projectBidVO, _projectBidCnoVO, _fileTempVO);
				return ValidatorUtil.resultSuccess(result);
			}
		}
		
		/**
		 * 견적서 제출한 업체가 없을 경우 전자입찰 수정
		 *
		 * @param _projectBidVO
		 * @param _projectBidCnoVO
		 * @param _fileTempVO
		 * @param _fileVO
		 * @param _bindingResult
		 * @param _securityUser
		 */
		@PostMapping("/project/bidding/upd.do")
		public HashMap<String, Object> projectOngoingBiddingUpdAJAX(ProjectBidVO _projectBidVO, ProjectBidCnoVO _projectBidCnoVO, FileTempVO _fileTempVO, FileVO _fileVO, BindingResult _bindingResult, @AuthenticationPrincipal SecurityUser _securityUser){
			new ProjectBidValidator().validate(_projectBidVO, _bindingResult);
			if (_bindingResult.hasErrors()) {
				return ValidatorUtil.resultError(_bindingResult);
			}else{
				
				_projectBidVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
				_projectBidVO.setReguser(_securityUser.getUserInfoVO().getUserKey());
				int result = projectBidService.projectBidUpd(_projectBidVO, _projectBidCnoVO, _fileTempVO, _fileVO);
				
				return ValidatorUtil.resultSuccess(result);
			}
		}

		/**
		 * 견적서제출한 업체가 있을 경우 전자입찰 수정
		 *
		 * @param _projectBidVO
		 * @param _bindingResult
		 * @param _securityUser
		 */
		@PostMapping("/project/bidding/summary/upd.do")
		public HashMap<String, Object> projectOngoingBiddingSummaryUpdAJAX(ProjectBidVO _projectBidVO, BindingResult _bindingResult, @AuthenticationPrincipal SecurityUser _securityUser){
			new ProjectBidValidator().validate(_projectBidVO, _bindingResult);
			if (_bindingResult.hasErrors()) {
				return ValidatorUtil.resultError(_bindingResult);
			}else{

				_projectBidVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
				int result = projectBidService.projectBidUpd(_projectBidVO);
				
				return ValidatorUtil.resultSuccess(result);
			}
		}
		
		/**
		 * 견적 종료
		 * @param _projectBidVO
		 * @param _bindingResult
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/project/bidding/estimate/termination/upd.do")
		public HashMap<String, Object> projectBiddingEstimateTerminationUpdAJAX(ProjectBidVO _projectBidVO, BindingResult _bindingResult, @AuthenticationPrincipal SecurityUser _securityUser){

			_projectBidVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
			int result = projectBidService.projectBidEstimateTerminationUpd(_projectBidVO);
			
			return ValidatorUtil.resultSuccess(result);
		}
			
		/**
		 * TBE 시작
		 * @param _projectBidVO
		 * @param _bindingResult
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/project/bidding/le/start/upd.do")
		public HashMap<String, Object> projectBiddingLeStartAJAX(ProjectBidVO _projectBidVO, BindingResult _bindingResult, @AuthenticationPrincipal SecurityUser _securityUser){

			_projectBidVO.setReguser(_securityUser.getUserInfoVO().getUserKey());

			int result = projectBidService.projectBidLeStartUpd(_projectBidVO);
			
			return ValidatorUtil.resultSuccess(result);
		}
		
		/**
		 * TBE 저장 : 기술담당자 처리
		 * @param _projectBidCnoEstimateVO
		 * @param _fileTempVO
		 * @param _fileVO
		 * @param _bindingResult
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/project/bidding/estimate/result/ins.do")
		public HashMap<String, Object> projectOngoingBiddingEstimateResultInsAJAX(ProjectBidCnoEstimateVO _projectBidCnoEstimateVO, FileTempVO _fileTempVO, FileVO _fileVO, BindingResult _bindingResult, @AuthenticationPrincipal SecurityUser _securityUser){

			_projectBidCnoEstimateVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
			_projectBidCnoEstimateVO.setReguser(_securityUser.getUserInfoVO().getUserKey());
			int result = projectBidCnoEstimateService.projectBidCnoEstimateResultIns(_projectBidCnoEstimateVO, _fileTempVO, _fileVO);
			
			return ValidatorUtil.resultSuccess(result);
		}
		
		/**
		 * TBE 종료
		 *
		 * @param _bindingResult
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/project/bidding/le/end/upd.do")
		public HashMap<String, Object> projectBiddingLeEndAJAX(ProjectBidVO _projectBidVO, BindingResult _bindingResult, @AuthenticationPrincipal SecurityUser _securityUser){

			_projectBidVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
			int result = projectBidService.projectBidLeEndUpd(_projectBidVO);

			return ValidatorUtil.resultSuccess(result);
		}

		/**
		 * 견적 제외 처리
		 * @param _projectBidCnoEstimateVO
		 * @param _bindingResult
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/project/bidding/eliminate/upd.do")
		public HashMap<String, Object> projectBiddingEliminateUpdAJAX(ProjectBidCnoEstimateVO _projectBidCnoEstimateVO, BindingResult _bindingResult, @AuthenticationPrincipal SecurityUser _securityUser){

			_projectBidCnoEstimateVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
			int result = projectBidCnoEstimateService.projectBidCnoEliminateUpd(_projectBidCnoEstimateVO);
			
			return ValidatorUtil.resultSuccess(result);
		}
		
		/**
		 * 견적 제외 취소 처리
		 * @param _projectBidCnoEstimateVO
		 * @param _bindingResult
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/project/bidding/eliminate/cancel/upd.do")
		public HashMap<String, Object> projectBiddingEliminateCancelUpdAJAX(ProjectBidCnoEstimateVO _projectBidCnoEstimateVO, BindingResult _bindingResult, @AuthenticationPrincipal SecurityUser _securityUser){

			_projectBidCnoEstimateVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
			int result = projectBidCnoEstimateService.projectBidCnoEliminateCancelUpd(_projectBidCnoEstimateVO);
			
			return ValidatorUtil.resultSuccess(result);
		}

		/**
		 * 재견적 요청
		 * @param _projectBidVO
		 * @param _bindingResult
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/project/bidding/reestimate/ins.do")
		public HashMap<String, Object> projectBiddingReestimateInsAJAX(ProjectBidVO _projectBidVO, BindingResult _bindingResult, @AuthenticationPrincipal SecurityUser _securityUser){

			_projectBidVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
			int result = projectBidService.projectBidReestimateUpd(_projectBidVO);
			
			return ValidatorUtil.resultSuccess(result);
		}
		
		/**
		 * 업체 추가 : 재견적일 경우와 업체가 한개만 존재할 경우에만 등록 가능
		 * @param _projectBidCnoVO
		 * @param _bindingResult
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/project/bidding/compnay/ins.do")
		public HashMap<String, Object> projectOngoingBiddingCompanyInsAJAX(ProjectBidCnoVO _projectBidCnoVO, BindingResult _bindingResult, @AuthenticationPrincipal SecurityUser _securityUser){

			_projectBidCnoVO.setUpduser(String.valueOf(_securityUser.getUserInfoVO().getUno()));
			_projectBidCnoVO.setReguser(String.valueOf(_securityUser.getUserInfoVO().getUno()));
			int result = projectBidCnoService.projectBidCnoIns(_projectBidCnoVO);
			
			return ValidatorUtil.resultSuccess(result);
		}
		
		

		/**
		 * 최종견적 요청
		 * @param _projectBidCnoVO
		 * @param _bindingResult
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/project/bidding/final/estimate/ins.do")
		public HashMap<String, Object> projectBiddingFinalEliminateInsAJAX(ProjectBidCnoEstimateVO _projectBidCnoEstimateVO, @AuthenticationPrincipal SecurityUser _securityUser){

			_projectBidCnoEstimateVO.setUpduser(String.valueOf(_securityUser.getUserInfoVO().getUno()));
			int result = projectBidCnoEstimateService.projectBidCnoFinalEstimateUpd(_projectBidCnoEstimateVO);
			
			return ValidatorUtil.resultSuccess(result);
		}
		
		/**
		 * 최종견적 종료
		 * @param _projectBidVO
		 * @param _bindingResult
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/project/bidding/final/estimate/termination/upd.do")
		public HashMap<String, Object> projectBiddingFinalEstimateTerminationUpdAJAX(ProjectBidVO _projectBidVO, BindingResult _bindingResult, @AuthenticationPrincipal SecurityUser _securityUser){

			_projectBidVO.setUpduser(String.valueOf(_securityUser.getUserInfoVO().getUno()));
			int result = projectBidService.projectBidFinalEstimateTerminationUpd(_projectBidVO);
			
			return ValidatorUtil.resultSuccess(result);
		}
			
		/**
		 * 유찰
		 * @param _projectBidCnoEstimateVO
		 * @param _bindingResult
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/project/bidding/reserved/ticket/upd.do")
		public HashMap<String, Object> projectBiddingReservedTickerUpdAJAX(ProjectBidVO _projectBidVO, BindingResult _bindingResult, @AuthenticationPrincipal SecurityUser _securityUser){

			
			_projectBidVO.setUpduser(String.valueOf(_securityUser.getUserInfoVO().getUno()));
			int result = projectBidService.projectBidReservedTickerUpd(_projectBidVO);
			
			return ValidatorUtil.resultSuccess(result);
		}
		
		/**
		 * 낙찰
		 * @param _projectBidCnoEstimateVO
		 * @param _bindingResult
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/project/bidding/successful/upd.do")
		public HashMap<String, Object> projectBiddingSuccessfulUpdAJAX(ProjectBidCnoEstimateVO _projectBidCnoEstimateVO, BindingResult _bindingResult, @AuthenticationPrincipal SecurityUser _securityUser){

			_projectBidCnoEstimateVO.setUpduser(String.valueOf(_securityUser.getUserInfoVO().getUno()));
			int result = projectBidCnoEstimateService.projectBidCnoEstimateSuccessfulUpd(_projectBidCnoEstimateVO);
			
			return ValidatorUtil.resultSuccess(result);
		}
		
		
		
		/******************************************************************
		 ******************************************************************
		 *** 업체 기능 
		 ******************************************************************
		 ******************************************************************/
		
		/**
		 * 견적서 제출
		 * @param _projectBidCnoEstimateVO
		 * @param _fileTempVO
		 * @param _fileVO
		 * @param _bindingResult
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/project/bidding/estimate/ins.do")
		public HashMap<String, Object> projectOngoingBiddingEstimateInsAJAX(ProjectBidCnoEstimateVO _projectBidCnoEstimateVO, FileTempVO _fileTempVO, FileVO _fileVO, BindingResult _bindingResult, @AuthenticationPrincipal SecurityUser _securityUser){
			new ProjectBidCnoEstimateValidator().validate(_projectBidCnoEstimateVO, _bindingResult);
			if (_bindingResult.hasErrors()) {
				return ValidatorUtil.resultError(_bindingResult);
			}else{

				_projectBidCnoEstimateVO.setCno(_securityUser.getUserInfoVO().getCno());
				_projectBidCnoEstimateVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
				_projectBidCnoEstimateVO.setReguser(_securityUser.getUserInfoVO().getUserKey());
				int result = projectBidCnoEstimateService.projectBidCnoEstimateIns(_projectBidCnoEstimateVO, _fileTempVO);
				
				return ValidatorUtil.resultSuccess(result);
			}
		}
		
		
		/******************************************************************
		 ******************************************************************
		 *** 전자계약 기능
		 ******************************************************************
		 ******************************************************************/
		
		/**
		 * 전자계약 등록
		 * @param _projectContractVO
		 * @param _fileTempVO
		 * @param _bindingResult
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/project/contract/ins.do")
		public HashMap<String, Object> projectContractInsAJAX(ProjectContractVO _projectContractVO, FileTempVO _fileTempVO, BindingResult _bindingResult, @AuthenticationPrincipal SecurityUser _securityUser){
			new ProjectContractValidator().validate(_projectContractVO, _bindingResult);
			if (_bindingResult.hasErrors()) {
				// 입력항목에 오류가 있을경우
				return ValidatorUtil.resultError(_bindingResult);
			} else if(_projectContractVO.getDownPayment() * 1.1 <= 10000000 && _projectContractVO.getRevenueStamp().equals("Y")) {
				// 기재금액(계약금 + VAT)이 1000만원 이하일 경우 수입인지 불가능
				return ValidatorUtil.resultSuccess(0);
			} else {
				_projectContractVO.setUpduser(Integer.parseInt(_securityUser.getUserInfoVO().getUserKey()));
				_projectContractVO.setReguser(Integer.parseInt(_securityUser.getUserInfoVO().getUserKey()));
				int result = projectContractService.projectContractIns(_projectContractVO, _fileTempVO);
				return ValidatorUtil.resultSuccess(result);
			}
		}
		
		/**
		 * 전자계약 수정
		 * @param _projectContractVO
		 * @param _fileTempVO
		 * @param _bindingResult
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/project/contract/upd.do")
		public HashMap<String, Object> projectContractUpdAJAX(ProjectContractVO _projectContractVO, FileTempVO _fileTempVO, FileVO _fileVO, BindingResult _bindingResult, @AuthenticationPrincipal SecurityUser _securityUser){
			new ProjectContractValidator().validate(_projectContractVO, _bindingResult);
			if (_bindingResult.hasErrors()) {
				// 입력항목에 오류가 있을경우
				return ValidatorUtil.resultError(_bindingResult);
			} else if(_projectContractVO.getDownPayment() * 1.1 <= 10000000 && _projectContractVO.getRevenueStamp().equals("Y")) {
				// 기재금액(계약금 + VAT)이 1000만원 이하일 경우 수입인지 불가능
				return ValidatorUtil.resultSuccess(0);
			} else {
				_projectContractVO.setUpduser(Integer.parseInt(_securityUser.getUserInfoVO().getUserKey()));
				_projectContractVO.setReguser(Integer.parseInt(_securityUser.getUserInfoVO().getUserKey()));
				int result = projectContractService.projectContractUpd(_projectContractVO, _fileTempVO, _fileVO);
				return ValidatorUtil.resultSuccess(result);
			}
		}

		/**
		 * 전자계약 취소 / 복원
		 *
		 * 완료된 계약contractState 값에 따라 계약취소 또는 계약 복원
		 *
		 * @param _projectContractVO
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/project/contract/cancel/upd.do")
		public HashMap<String, Object> projectContractCancelUpdAJAX(ProjectContractVO _projectContractVO, @AuthenticationPrincipal SecurityUser _securityUser) {

			return ValidatorUtil.resultSuccess(projectContractService.projectContractCancelUpd(_projectContractVO));
		}
		
		/**
		 * 변경 계약 등록
		 * @param _projectContractVO
		 * @param _fileTempVO
		 * @param _bindingResult
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/project/contract/change/ins.do")
		public HashMap<String, Object> projectContractChangeInsAJAX(ProjectContractVO _projectContractVO, FileTempVO _fileTempVO, BindingResult _bindingResult, @AuthenticationPrincipal SecurityUser _securityUser) {

			new ProjectContractValidator().validate(_projectContractVO, _bindingResult);
			if (_bindingResult.hasErrors()) {
				// 입력항목에 오류가 있을경우
				return ValidatorUtil.resultError(_bindingResult);
			} else if(_projectContractVO.getDownPayment() * 1.1 <= 10000000 && _projectContractVO.getRevenueStamp().equals("Y")) {
				// 기재금액(계약금 + VAT)이 1000만원 이하일 경우 수입인지 불가능
				return ValidatorUtil.resultSuccess(0);
			} else {
				_projectContractVO.setUpduser(Integer.parseInt(_securityUser.getUserInfoVO().getUserKey()));
				_projectContractVO.setReguser(Integer.parseInt(_securityUser.getUserInfoVO().getUserKey()));
				int result = projectContractService.projectContractChangeIns(_projectContractVO, _fileTempVO);
				return ValidatorUtil.resultSuccess(result);
			}
		}

		
		/**
		 * 견적 포기
		 * @param _projectBidCnoVO
		 * @param _bindingResult
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/project/bidding/cno/giveup/upd.do")
		public HashMap<String, Object> projectBiddingCnoGiveupUpdAJAX(ProjectBidCnoVO _projectBidCnoVO, BindingResult _bindingResult, @AuthenticationPrincipal SecurityUser _securityUser){
			new ProjectBidCnoValidator().validate(_projectBidCnoVO, _bindingResult);
			if (_bindingResult.hasErrors()) {
				return ValidatorUtil.resultError(_bindingResult);
			}else{
				_projectBidCnoVO.setReguser(_securityUser.getUserInfoVO().getUserKey());
				_projectBidCnoVO.setCno(_securityUser.getUserInfoVO().getCno());
				
				int result = projectBidCnoService.projectBidCnoGiveupUpd(_projectBidCnoVO);
				return ValidatorUtil.resultSuccess(result);
			}
		}
		
		/**
		 * 견적 포기 상세
		 * @param _projectBidCnoVO
		 * @return
		 */
		@PostMapping("/project/bidding/cno/giveup/sel.do")
		public ProjectBidCnoVO projectBiddingCnoGiveupSelAJAX(ProjectBidCnoVO _projectBidCnoVO) {
			return projectBidCnoService.projectBidCnoSel(_projectBidCnoVO);
		}
		
		/**
		 * 전자계약 수입인지 전자서명
		 * @param _projectContractVO
		 * @param _request
		 * @return
		 */
		@PostMapping("/project/contract/digital/sign.do")
		public HashMap<String, Object> projectContractDigitalSignAJAX(ProjectContractVO _projectContractVO, HttpServletRequest _request){
			return projectContractService.projectContractDigitalSign(_projectContractVO, _request);
		}

		/**
		 * 전자계약 수입인지 전자서명 오류파일 생성
		 *
		 * @param code			: 오류코드
		 * @param msg			: 오류 메시지
		 * @param userId		: 사용자 ID
		 * @param projectNo		: 프로젝트 번호
		 * @param contractNo	: 전자계약 번호
		 */
		@PostMapping("/project/contract/digital/error.do")
		public void projectContractDigitalErrorAJAX(String code, String msg, String userId, String projectNo, String contractNo) {
			projectContractService.projectContractDigitalError(code, msg, userId, projectNo, contractNo);
		}
		/**
		 * 전자계약 수입인지 전자서명 파일 업로드
		 * @param _projectContractVO
		 * @param _request
		 * @return
		 */
		@PostMapping("/project/contract/file/upload.do")
		public HashMap<String, Object> projectContractFileUploadAJAX(ProjectContractVO _projectContractVO, HttpServletRequest _request){
			return projectContractService.projectContractFileUpload(_projectContractVO, _request);
		}


		
		
		/**
		 * 부적합 처리
		 * @param _projectBidCnoVO
		 * @param _fileTempVO
		 * @param _fileVO
		 * @param _bindingResult
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/project/bidding/inappropriate/upd.do")
		public HashMap<String, Object> projectOngoingBiddingInappropriateInsAJAX(ProjectBidCnoEstimateVO _projectBidCnoEstimateVO, BindingResult _bindingResult, @AuthenticationPrincipal SecurityUser _securityUser){

			int result = 0;

			_projectBidCnoEstimateVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
			_projectBidCnoEstimateVO.setReguser(_securityUser.getUserInfoVO().getUserKey());
			result += projectBidCnoEstimateService.projectBidCnoEstimateInappropriateUpd(_projectBidCnoEstimateVO);
			
			return ValidatorUtil.resultSuccess(result);
		}


		/**
		 * 프로젝트 목록 조회
		 * @param _projectVO
		 * @return
		 */
		@PostMapping("/project/lst.do")
		public List<ProjectVO> projectLstAJAX(ProjectVO _projectVO) {
			return projectService.projectLst(_projectVO);
		}

		/**
		 * 담당자 목록 조회
		 * @param _projectCnoManagerVO
		 * @return
		 */
		@PostMapping("/project/cno/manager/lst.do")
		public List<UserCompanyManagerVO> projectCnoManagerLstAJAX(UserCompanyManagerVO _projectCnoManagerVO, @AuthenticationPrincipal SecurityUser _securityUser) {
			
			UserCompanyManagerVO userCompanyManagerVO = new UserCompanyManagerVO();
			if(Optional.ofNullable(_projectCnoManagerVO.getUserKey()).isPresent()) {
				userCompanyManagerVO.setUserKey(_projectCnoManagerVO.getUserKey());
			} else {
				userCompanyManagerVO.setUserKey(_securityUser.getUserInfoVO().getUserKey());
			}

			return userCompanyManagerService.userCompanyManagerLst(userCompanyManagerVO);
		}
		
	}
	
}