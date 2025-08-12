package dexcore.common.config.security.handler;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.StringUtils;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.logout.LogoutSuccessHandler;

public class CustomLogoutSuccessHandler implements LogoutSuccessHandler{

	private String successUrl = "/main/main.do";
	
	public CustomLogoutSuccessHandler() {
		super();
	}
		
	public CustomLogoutSuccessHandler(String _successUrl) {
		this.successUrl = _successUrl;
	}

    @Override
    public void onLogoutSuccess(HttpServletRequest _req, HttpServletResponse _res, Authentication _auth) throws IOException, ServletException {
    	
		String duplicate = _req.getParameter("duplicate");
		
		if(StringUtils.isNotEmpty(duplicate)) {
			/**
			 * 중복 로그인 했을 때
			 */
		}

        // 추가 로직 실행 후 리다이렉트할 페이지 또는 뷰의 경로를 설정합니다.
        _res.sendRedirect(this.successUrl);

    }
    
}
