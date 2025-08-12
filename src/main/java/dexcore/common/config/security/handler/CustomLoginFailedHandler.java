package dexcore.common.config.security.handler;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.WebAttributes;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;

import dexcore.member.vo.UserLoginHistoryVO;

public class CustomLoginFailedHandler implements AuthenticationFailureHandler {

	private String failedUrl = "/cmmn/error.do?error=loginFailed";
	
	public CustomLoginFailedHandler(String _failedUrl) {
		this.failedUrl = _failedUrl;
	}
	
	@Override
	public void onAuthenticationFailure(HttpServletRequest _req, HttpServletResponse _res, AuthenticationException _exec) throws IOException, ServletException {
		
		HttpSession session = _req.getSession(false);
		
        UserLoginHistoryVO userLoginHistoryVO	= new UserLoginHistoryVO();
        userLoginHistoryVO.setUserId(_req.getParameter("userId"));
        userLoginHistoryVO.setIp(_req.getRemoteAddr());
    	userLoginHistoryVO.setLoginSuccess("N");
		
		/**
		 * 로그인 실패했을 경우, Exception에 따라 분기
		 */
		
		if(_exec.getMessage().equals("loginNumberFailed")) {
	    	userLoginHistoryVO.setLoginFailed("03");
			this.failedUrl = "/cmmn/error.do?error=loginNumberFailed";
		}else if(_exec.getMessage().equals("notMatchPasswdFailed")) {
	    	userLoginHistoryVO.setLoginFailed("02");
			this.failedUrl = "/cmmn/error.do?error=notMatchPasswdFailed";
		}else if(_exec.getMessage().equals("notMatchUserFailed")) {
	    	userLoginHistoryVO.setLoginFailed("01");
			this.failedUrl = "/cmmn/error.do?error=notMatchUserFailed";
		}
		
		session.removeAttribute(WebAttributes.AUTHENTICATION_EXCEPTION);	// 변수 이름으로 정의된 세션 값 삭제
		
	    // HttpServletResponse 설정
	    _res.setContentType("application/json");
	    _res.setCharacterEncoding("UTF-8");
	    PrintWriter out = _res.getWriter();
	    out.print("{\"error\":\"error\",\"errorMessage\":\""+_exec.getMessage()+"\",\"failedUrl\":\""+this.failedUrl+"\"}");
	    out.flush();
	    out.close();

	}

}
