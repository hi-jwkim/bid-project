package dexcore.common.config.interceptor;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.ModelAndViewDefiningException;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@Slf4j
@Service
// 윤리경영 실천 서약서 동의 여부 인터셉터
public class EthicalAgreeInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest _req, HttpServletResponse _res, Object _handler) throws Exception {

        HttpSession session = _req.getSession(false);

        // 세션 또는 사용자 식별 정보가 없는 경우 통과
        if (session == null || session.getAttribute("userKey") == null) {
            return true;
        }

        Boolean userEthicalAgree = (Boolean) session.getAttribute("userEthicalAgree");

        String uri = _req.getRequestURI();

        // 예외 처리할 URI
        String[] EXCLUDE_URI = {
                "/mypage/company/info.do",
                "/mypage/company/ethical/oath/agree.do",
                "/mypage/company/privacy/policy/agree.do",
                "/sign/",
                "/css/",
                "/js/",
                "/images/",
                "/agreement/"
        };

        for (String exclude : EXCLUDE_URI) {
            if (uri.startsWith(exclude)) {
                return true;
            }
        }

        // 동의하지 않은 경우
        if (userEthicalAgree == null || !userEthicalAgree) {
            if (_req.getMethod().equalsIgnoreCase("GET")) {
                throw new ModelAndViewDefiningException(new ModelAndView("redirect:/mypage/company/info.do?mnId=09ceda90-41ca-42aa-b656-32110ae08cf6"));
            } else {
                ModelAndView mav = new ModelAndView("jsonView");
                mav.addObject("ResultType", "Error");
                mav.addObject("ValueType", "String");
                mav.addObject("Value", "윤리경영 서약서에 동의하지 않았습니다.");
                throw new ModelAndViewDefiningException(mav);
            }
        }

        return true;
    }

    @Override
    public void postHandle(HttpServletRequest _req, HttpServletResponse _res, Object _handler, ModelAndView modelAndView) throws Exception {
        // 후처리는 필요 없음
        HandlerInterceptor.super.postHandle(_req, _res, _handler, modelAndView);
    }
}