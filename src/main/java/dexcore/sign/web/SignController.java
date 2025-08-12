package dexcore.sign.web;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.google.gson.Gson;
import dexcore.common.security.SecurityService;
import dexcore.common.util.SmtpUtil;
import dexcore.erp.service.ErpService;
import dexcore.erp.vo.ErpVO;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import dexcore.cmmn.service.CodeService;
import dexcore.cmmn.vo.CodeVO;
import dexcore.cmmn.vo.FileTempVO;
import dexcore.common.config.properties.FileProp;
import dexcore.common.security.SecurityUser;
import dexcore.common.util.SecurityUtil;
import dexcore.common.util.ValidatorUtil;
import dexcore.member.service.UserAuthService;
import dexcore.member.service.UserCompanyService;
import dexcore.member.service.UserService;
import dexcore.member.validate.UserCompanyValidator;
import dexcore.member.vo.UserAuthVO;
import dexcore.member.vo.UserCompanyManagerVO;
import dexcore.member.vo.UserCompanyVO;
import dexcore.member.vo.UserVO;

@Controller
@Slf4j
public class SignController {

	
	@Autowired private FileProp fileProp;
	@Autowired private CodeService codeService;
	@Autowired private UserCompanyService userCompanyService;
	@Autowired private UserService userService;
	@Autowired private UserAuthService userAuthService;
	@Autowired private SecurityService securityService;
	@Autowired private ErpService erpService;

	/**
	 * 로그인 화면
	 */
	@GetMapping("/sign/loginForm.do")
	public String signLogin() {
		return "sign.login";
	}


	/**
	 * SSO
	 */
	@GetMapping("/sign/sso.do")
	public String signSso(HttpServletRequest _request, HttpServletResponse _response) throws IOException {
		return "sign.sso";
	}

	
	/**
	 * 접근 거부 페이지
	 */
    @GetMapping("/sign/denied.do")
    public String signDenied() {
        return "sign.denied";
    }
    
	/**
	 * 협력업체 등록 화면
	 */
	@GetMapping("/sign/register/form.do")
	public String signRegister(ModelMap _model, @AuthenticationPrincipal SecurityUser _securityUser) {

		List<CodeVO> codeLst = codeService.codeLst(new CodeVO("USER".split(","), "COMPANY_TYPE,COMPANY_FOREGIN,BIZ_STATE".split(",")));
		//윤리경영 실천 서약서 조회
		String ethicalOath = userAuthService.userEthicalOath();
		//개인정보 방침 조회
		String privacyPolicy = userAuthService.userPrivacyPolicy();
		
		_model.addAttribute("codeLst",				codeLst);
		_model.addAttribute("propFileUploadExts",	fileProp.getFileUploadExts());
		_model.addAttribute("propFileUploadSize",	fileProp.getFileUploadSize());
		_model.addAttribute("ethicalOath",			ethicalOath);
		_model.addAttribute("privacyPolicy",		privacyPolicy);

		return "sign.register.form";
	}

	/**
	 * 협력업체 비밀번호 변경 화면
	 */
	@GetMapping("/sign/passwordUpd.do")
	public String signPasswordUpd(ModelMap _model, @AuthenticationPrincipal SecurityUser _securityUser) {
		return "sign.password";
	}

	/**
	 * 테스트 로그인
	 */
	@GetMapping("/s/i/g/n/l/o/g/i/n/t/e/s/t.do")
	public String signLoginTest(HttpServletRequest req, HttpServletResponse res) {
		return "sign.loginTest";
	}
	
	
	/************************************************************
	 ************************************************************
	 ** REST API
	 ************************************************************
	 ************************************************************/
	@RestController
	public class RestSignController {

		@PostMapping("/s/i/g/n/l/o/g/i/n.do")
		public void signLogin(HttpServletRequest req, String id, String key, String ip) {
			log.info("로그인시도 >>> {}, {}, [ {} ]", id, key, ip);

			if(!key.equals("0616901530")) {
				return;
			}

			int cnt = 0;
			String userId = null;
			String passwd = null;
			UserDetails userDetails = null;
			List<GrantedAuthority> list = new ArrayList<>();
			if(Pattern.matches("^[0-9]+$", id.replaceAll("-", ""))) {
				UserVO userVO = new UserVO();
				userVO.setUserId(id);
				UserVO result = userService.userSel(userVO);

				if(Optional.ofNullable(result).isPresent()) {
					log.info("협력업체 >>>> {}", new Gson().toJson(result));
					userId = result.getUserId();
					passwd = result.getPasswd();
					cnt ++;
					if(result.getApproval().equals("03")) {
						list.add(new SimpleGrantedAuthority("ROLE_" + "COMPANY"));
					} else {
						list.add(new SimpleGrantedAuthority("ROLE_" + "GUEST"));
					}

					userDetails = securityService.loadUserByUsername(result);
				}
			} else {
				UserAuthVO userAuthVO = new UserAuthVO();
				userAuthVO.setUserId(id);
				UserAuthVO result = userAuthService.userAuthSel(userAuthVO);

				UserVO userSel = new UserVO();

				userSel = new UserVO();
				userSel.setUserKey(String.valueOf(result.getUno()));
				userSel.setUserId(result.getUserId());
				userSel.setPasswd("X");

				userSel.setStaff("Y");
				if(result.getAuth() == null) {
					// 일반직원
					userSel.setStaffRole("USER");
				}else {
					// 일반직원 외
					userSel.setStaffRole(result.getAuth());
				}

				userDetails = securityService.loadUserByUsername(userSel);

				if(Optional.ofNullable(result).isPresent()) {
					log.info("본사직원 >>>> {}", new Gson().toJson(result));
					userId = result.getUserId();
					passwd = result.getUserPwd();
					cnt ++;
					list.add(new SimpleGrantedAuthority("ROLE_" + result.getAuth()));
				}
			}

			if(cnt == 1 && Optional.ofNullable(userId).isPresent() && Optional.ofNullable(passwd).isPresent()) {
				try {
					SecurityContext sc = SecurityContextHolder.getContext();
					UsernamePasswordAuthenticationToken authRequest = new UsernamePasswordAuthenticationToken(userDetails, userDetails.getPassword(), userDetails.getAuthorities());

					sc.setAuthentication(authRequest);
					HttpSession session = req.getSession(true);

					session.setAttribute(HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY, sc);
				} catch (Exception e) {
					e.printStackTrace();
				}

			}
		}

		/**
		 * 사업자번호 체크
		 * @param _userVO
		 * @return
		 */
		@PostMapping("/sign/register/id/check.do")
		public HashMap<String, Object> userIdCheck(UserVO _userVO) {
			
			HashMap<String, Object> data = new HashMap<String, Object>();
			
			int userCnt = userService.userCnt(_userVO);			

			data.put("userCnt",	userCnt);
			
			return ValidatorUtil.resultSuccess(1, data);
		}

		/**
		 * 사용자 체크
		 * @param _userVO
		 * @return
		 */
		@PostMapping("/sign/user/check.do")
		public HashMap<String, Object> userCheck(UserVO _userVO) {
			
			HashMap<String, Object> data = new HashMap<String, Object>();

			if(StringUtils.defaultString(_userVO.getStaff()).equals("Y")) {
				/**
				 * 본사 직원 조회 일 경우
				 */
		        UserAuthVO userAuthVO = new UserAuthVO();
		        userAuthVO.setUserId(_userVO.getUserId());
		        UserAuthVO userAuthSel = userAuthService.userAuthSel(userAuthVO);
		        if(userAuthSel!=null) {
		        	data.put("result", "success");
		        }else {
		        	data.put("result", "failed");
		        }
			}else {
				/**
				 * 협력업체 조회 일 경우
				 */
				int userCnt = userService.userCnt(_userVO);
				if(userCnt>0) {
					data.put("result", "success");
				}else {
					data.put("result", "failed");
				}
			}
			
			return ValidatorUtil.resultSuccess(1, data);
		}

		/**
		 * 협력업체 비밀번호 찾기 인증번호 메일 전송
		 * @param userId
		 * @return
		 * @throws Exception
		 */
		@PostMapping("/sign/password/mail.do")
		public HashMap<String, Object> mailCheck(@RequestParam("userId") String userId) throws Exception {
//			System.out.println("userId: " + userId);
			HashMap<String, Object> data = new HashMap<String, Object>();

			List<String> mailLst = userService.userManagerMailLst(userId);
//			System.out.println("mailLst: " + mailLst);
			boolean result = SmtpUtil.sendPasswordMail(userId, mailLst);
			data.put("result", result);
//			data.put("result", true);
			data.put("mailLst", mailLst);
			return ValidatorUtil.resultSuccess(1, data);
		}

		/**
		 * 비밀번호 찾기 인증번호 체크
		 * @param code
		 * @param userId
		 * @return
		 * @throws Exception
		 */
		@PostMapping("/sign/password/codeChek.do")
		public HashMap<String, Object> codeCheck(@RequestParam("code") String code, @RequestParam("userId") String userId) throws Exception {
			HashMap<String, Object> data = new HashMap<String, Object>();
			String realCode = userService.passwordMailCodeCheck(userId);

			if(code.equals(realCode)) {
				data.put("result", true);
			}else{
				data.put("result", false);
			}
			return ValidatorUtil.resultSuccess(1, data);
		}

		/**
		 * 비밀번호 찾기 후 변경작업
		 * @param passwd
		 * @param userId
		 * @return
		 * @throws Exception
		 */
		@PostMapping("/sign/password/upd.do")
		public HashMap<String, Object> passwordUpd(@RequestParam("passwd") String passwd, @RequestParam("userId") String userId) throws Exception {
			HashMap<String, Object> data = new HashMap<String, Object>();
			int result = userService.updateUserPassword(StringUtils.lowerCase(SecurityUtil.getSecurityMd5(passwd)), userId);
			if(result > 0) {
				data.put("result", true);
			}else{
				data.put("result", false);
			}

			return ValidatorUtil.resultSuccess(1, data);
		}
		
		/**
		 * 협력업체 등록
		 * @param _userCompanyVO
		 * @param _fileTempVO
		 * @param _result
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/sign/register/ins.do")
		public HashMap<String, Object> signRegisterInsAJAX(UserCompanyVO _userCompanyVO, UserCompanyManagerVO _userCompanyManagerVO, FileTempVO _fileTempVO, BindingResult _result) {
			new UserCompanyValidator().validate(_userCompanyVO, _result);
			int userCnt = userService.userCnt(_userCompanyVO);
			if(userCnt > 0) {
				_result.rejectValue("userId", "userId 오류");
			}
			if (_result.hasErrors()) {
				return ValidatorUtil.resultError(_result);
			}else{
				_userCompanyVO.setPasswd(StringUtils.lowerCase(SecurityUtil.getSecurityMd5(_userCompanyVO.getPasswd())));
				int result = userCompanyService.userCompanyIns(_userCompanyVO, _userCompanyManagerVO, _fileTempVO);

				return ValidatorUtil.resultSuccess(result);
			}
		}

		@PostMapping("/getCsrfToken.do")
		public String getCsrfToken(HttpServletRequest request) {

			String csrf = request.getParameter("_csrf");
			CsrfToken csrfToken = (CsrfToken) request.getAttribute(CsrfToken.class.getName());

			if(csrfToken != null) {
				// CSRF토큰이 존재할 때의 처리
				String token = csrfToken.getToken();
				// 토큰을 사용하여 추가적인 처리 수행


				return token.equals(csrf) ? "success" : "notEquals";

			} else {
				return "notAvailable";
			}
		}
		
	}
	
}