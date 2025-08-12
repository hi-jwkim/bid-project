package dexcore.common.config.security.filter;

import com.google.gson.Gson;
import dexcore.common.security.SecurityUser;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.filter.GenericFilterBean;
import org.springframework.web.util.UriComponentsBuilder;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletRequestWrapper;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Slf4j
public class CustomFilter extends GenericFilterBean {
    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest hReq = (HttpServletRequest) req;
        HttpServletResponse hRes = (HttpServletResponse) res;

        String reqURI = hReq.getRequestURI().toString();
        String reqQueryString = hReq.getQueryString();

        // 현재 인증정보, detail에 sessionId가 들어있음
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        // 이쪽에 APi필터 추가
        if (reqURI.contains("project/bidding/sel.do") && Optional.ofNullable(reqQueryString).isPresent()) {
            String[] paramList = reqQueryString.split("&");
            Map<String, String> paramObj = new HashMap<>();

            for (String param : paramList) {
                String[] paramKV = param.split("=");
                paramObj.put(paramKV[0], paramKV[1]);
            }
            if (Optional.ofNullable(paramObj.get("mail")).isPresent()) {
                // 메일에서 타고올경우
                String redirectUrl = reqURI + "?" + reqQueryString.replace("&mail=1", "");
                if (Optional.ofNullable(auth).isEmpty()) {
                    // 사용자 정보가 없을경우에만 쿠키에 저장
                    Cookie cookie = new Cookie("redUrl", redirectUrl);
                    cookie.setPath("/sign");
                    hRes.addCookie(cookie);
                } else {
                    // 사용자 정보가 있을경우 그대로 이동
                    hRes.sendRedirect(redirectUrl);
                    return;
                }
            }
        }
        filterChain.doFilter(req, res);
    }
}
