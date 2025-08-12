package dexcore.common.config.security.filter;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;


public class CustomAuthenticationFilter extends UsernamePasswordAuthenticationFilter {
	  
	
	
    @Override
    public Authentication attemptAuthentication(HttpServletRequest _req, HttpServletResponse _res) throws AuthenticationException {

    	UsernamePasswordAuthenticationToken authRequest = new UsernamePasswordAuthenticationToken(_req.getParameter("userId"), _req.getParameter("passwd"));

    	setDetails(_req, authRequest);

        return authRequest;
    }

}
