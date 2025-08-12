package dexcore.common.config.security.handler;


import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

import dexcore.member.dao.UserDAO;
import dexcore.member.vo.UserLoginHistoryVO;
import dexcore.member.vo.UserVO;

@Slf4j
public class CustomLoginSuccessHandler implements AuthenticationSuccessHandler {

	@Autowired
	private UserDAO userDAO;
    
	private String successUrl = "/main/main.do";

    @Override
    public void onAuthenticationSuccess(HttpServletRequest _req, HttpServletResponse _res, Authentication _auth) throws IOException {

		HttpSession session = _req.getSession(); // 세션 객체 얻기

    	String userId	= StringUtils.defaultString(_req.getParameter("userId"));

        String[] user = userId.split("@_@"); // [dikim,Y]

		Cookie[] cookies = _req.getCookies();

		Map<String, Cookie> cookieMap = new HashMap<>();

		for(Cookie cookie : cookies) {
			cookieMap.put(cookie.getName(), cookie);
		}

		if(user.length > 1) {
			userId = user[0];
		}
		// 기본 URL 설정, mnId: DC_CMMN_MENU 테이블의 MENU_ID
		this.successUrl = "/main/main.do?mnId=4790960b-be7d-4ff1-888d-79edc8e09ba3";

		if(Optional.ofNullable(cookieMap.get("redUrl")).isPresent()) {
			this.successUrl = cookieMap.get("redUrl").getValue();
		}

    	/**
    	 * 로그인 내역 저장
    	 */
        UserLoginHistoryVO userLoginHistoryVO	= new UserLoginHistoryVO();
        userLoginHistoryVO.setUserId(userId);
		String Ip = _req.getHeader("X-Forwarded-For");
		if(Optional.ofNullable(Ip).isEmpty()) {
			Ip = _req.getHeader("X-Real-IP");
		}
        userLoginHistoryVO.setIp(Ip);
    	userLoginHistoryVO.setLoginSuccess("Y");

		UserVO userVO = new UserVO();
		userVO.setUserId(userLoginHistoryVO.getUserId());
		userVO = userDAO.userSel(userVO);
		if(userVO!=null) {
			userLoginHistoryVO.setUserKey(userVO.getUserKey());

			// 윤리경영서약서 동의 여부
			int ethicalOathAgree = userDAO.userEthicalOathChk(userVO.getUserKey());
			// 0이면 미동의, 1 이상이면 동의
			boolean userEthicalAgree = ethicalOathAgree > 0;

			// 개인정보 방침 동의 여부
			int privacyPolicyAgree = userDAO.userPrivacyPolicyChk(userVO.getUserKey());
			boolean userPrivacyAgree = privacyPolicyAgree > 0;

			// 세션에 저장
			session.setAttribute("userEthicalAgree", userEthicalAgree);
			session.setAttribute("userPrivacyAgree", userPrivacyAgree);
			session.setAttribute("userKey", userVO.getUserKey());

			if(!userVO.getApproval().equals("03") || !userEthicalAgree || !userPrivacyAgree) {
				// 유저 승인 상태가 '03' x ||  윤리경영서약서 미동의 || 개인정보방침 미동의시 마이페이지로 강제 이동
				this.successUrl = "/mypage/company/info.do?mnId=09ceda90-41ca-42aa-b656-32110ae08cf6";
			}
		}

        userDAO.userLoginHistoryIns(userLoginHistoryVO);
    	
	    // HttpServletResponse 설정
	    _res.setContentType("application/json");
	    _res.setCharacterEncoding("UTF-8");
	    PrintWriter out = _res.getWriter();
	    out.print("{\"success\":\"success\",\"successUrl\":\""+successUrl+"\"}");
	    out.flush();
	    out.close();
		
    }

    
}