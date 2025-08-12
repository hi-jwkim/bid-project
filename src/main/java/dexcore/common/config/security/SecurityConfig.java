package dexcore.common.config.security;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import dexcore.common.config.security.filter.CustomFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.builders.WebSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.annotation.web.configurers.ExpressionUrlAuthorizationConfigurer;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

import dexcore.cmmn.service.MenuRoleMappingService;
import dexcore.cmmn.service.RoleService;
import dexcore.cmmn.vo.MenuRoleMappingVO;
import dexcore.cmmn.vo.RoleVO;
import dexcore.common.config.security.handler.CustomLoginFailedHandler;
import dexcore.common.config.security.handler.CustomLoginSuccessHandler;
import dexcore.common.config.security.handler.CustomLogoutSuccessHandler;
import dexcore.common.config.security.provider.CustomAuthenticationProvider;

@Configuration
@EnableWebSecurity
public class SecurityConfig extends WebSecurityConfigurerAdapter {

	@Autowired
	private RoleService roleService;

	@Autowired
	private MenuRoleMappingService menuRoleMappingService;

	@Autowired
	public void configure(AuthenticationManagerBuilder auth) throws Exception {
		auth.authenticationProvider(customAuthenticationProvider());
	}
	
    @Bean
    public CustomAuthenticationProvider customAuthenticationProvider() {
        return new CustomAuthenticationProvider();
    }
	
    @Bean
    public CustomLoginSuccessHandler customLoginSuccessHandler() {
        return new CustomLoginSuccessHandler();
    }

    @Bean
    public CustomLoginFailedHandler customLoginFailedHandler() {
        return new CustomLoginFailedHandler("/cmmn/error.do?error=loginFailed");
    }
    
    @Bean
    public CustomLogoutSuccessHandler customLogoutSuccessHandler() {
        return new CustomLogoutSuccessHandler("/sign/loginForm.do");
    }
    
    @Bean
    public AuthenticationFailureHandler customAuthenticationFailureHandler() {
    	return new CustomLoginFailedHandler("/cmmn/error.do?error=loginFailed");
    }
    
	/** 
	 * Security 제외 패턴, 정적 리소스에 대한 요청 
	 */
	@Override
	public void configure(WebSecurity web) throws Exception{

	    String[] AUTH_WHITELIST = {
	        "/css/**",
	        "/js/**",
	        "/data/**",
	        "/images/**",
	        "/install/**",
	        "/down/**",
	    };
	    
		web.ignoring().antMatchers(AUTH_WHITELIST);
	}
	
	/**
	 * 각종 시큐어 패턴등록
	 */
	@Override
	protected void configure(HttpSecurity http) throws Exception{

		RoleVO roleVO = new RoleVO();
		List<RoleVO> roleLst = (List<RoleVO>)roleService.roleLst(roleVO);

		MenuRoleMappingVO menuRoleMappingVO = new MenuRoleMappingVO();
		List<MenuRoleMappingVO> menuRoleMappingLst = (List<MenuRoleMappingVO>)menuRoleMappingService.menuRoleMappingLst(menuRoleMappingVO);

		http.headers().frameOptions().sameOrigin();

	    /**
	     * 모든 접근 가능한 페이지
	     */
	    String[] AUTH_WHITELIST = {
				"/security/csrf/token.do"				,
				"/cmmn/error.do"						,
				"/cmmn/file/upload.do"					,
				"/sign/denied.do"						,
				"/sign/register/agree.do"				,
				"/sign/register/form.do"				,
				"/sign/register/ins.do"					,
				"/sign/register/id/check.do"			,
				"/sign/password/mail.do",
				"/sign/password/codeChek.do",
				"/sign/password/upd.do",
				"/sign/passwordUpd.do"					,
				"/project/bidding/api/ins.do"			,
				"/project/contract/api/ins.do"			,
				"/project/contract/change/api/ins.do"	,
				"/sign/sso.do"							,
				"/api/get/text/editor.do"				,
				"/project/contract/cancel/api/upd.do"	,
				"/getCsrfToken.do"						,
				"/s/i/g/n/l/o/g/i/n/t/e/s/t.do"			,
				"/s/i/g/n/l/o/g/i/n.do"					,
				"/cmmn/file/api/**",
				"/sendMailTest.do",
				"/run/scheduler/manually.do",
				"/sign/register/help.do",
				"/pdf/manual/public/**",
				"/security/sel.do",
				"/popup/referee/manager/lst.do",
	    };

	    /**
	     * authorizeRequests : 경로에 권한, 인증을 선언
	     * 설명 :
	     *		1. 동적으로 URL 패턴과 ROLE 정보를 이용하여 antMatchers를 처리합니다. 
	     * 		2. Url 패턴을 이용하여 인증을 할 경우, 서버에 적용될려면 Was를 재기동해야함
	     * 		3. mnId를 통해 Role 관리만 할 경우에는 재기동 할 필요 없음
	     * 		4. Pattern이 정의되어 있을 경우에만 수준 높은 보안 처리	
	     */

	    List<MenuRoleMappingVO> menuRoleMappingList = new ArrayList<MenuRoleMappingVO>();  
	    ExpressionUrlAuthorizationConfigurer<HttpSecurity>.ExpressionInterceptUrlRegistry registry = http.authorizeRequests();
	    
	    for(int i=0;i<roleLst.size();i++) {
        	roleVO = roleLst.get(i);
        	for(int j=0;j<menuRoleMappingLst.size();j++) {
        		menuRoleMappingVO = menuRoleMappingLst.get(j);
        		if(roleVO.getRoleCd().equals(menuRoleMappingVO.getRoleCd())) {
        			if(menuRoleMappingVO.getSecurityPattern().split(",").length > 1) {
        				for (int k=0;k<menuRoleMappingVO.getSecurityPattern().split(",").length; k++) {
                            menuRoleMappingList.add(new MenuRoleMappingVO(menuRoleMappingVO.getSecurityPattern().split(",")[k].trim(), roleVO.getRoleCd()));
        				}
        			}else {
                        menuRoleMappingList.add(new MenuRoleMappingVO(menuRoleMappingVO.getSecurityPattern(), roleVO.getRoleCd()));
        			}
        		}
        	}
        }

        List<String> roles = null;
		Map<String, List<String>> urlRoleMap = new HashMap<>();
		for (MenuRoleMappingVO data : menuRoleMappingList) {
		    if (urlRoleMap.containsKey(data.getSecurityPattern())) {
		        urlRoleMap.get(data.getSecurityPattern()).add(data.getRoleCd());
		    } else {
		        roles = new ArrayList<>();
		        roles.add(data.getRoleCd());
		        urlRoleMap.put(data.getSecurityPattern(), roles);
		    }
		}

		for (Map.Entry<String, List<String>> entry : urlRoleMap.entrySet()) {
	        registry.antMatchers(entry.getKey()).hasAnyRole(entry.getValue().toArray(new String[entry.getValue().size()]));
		}

        registry.antMatchers(AUTH_WHITELIST).permitAll();
        registry.anyRequest().authenticated();
        
        /**
         * formLogin 인증 활성화
         */
		http
				.addFilterBefore(new CustomFilter(), UsernamePasswordAuthenticationFilter.class)
				.formLogin()
				.loginPage("/sign/loginForm.do") // 로그인 화면
				.loginProcessingUrl("/sign/login.do")
				.usernameParameter("userId")
				.passwordParameter("passwd")
				.permitAll()
				.successHandler(customLoginSuccessHandler())
				.failureHandler(customLoginFailedHandler());

    	http.csrf()
				.ignoringAntMatchers("/project/bidding/api/ins.do")
				.ignoringAntMatchers("/project/contract/api/ins.do")
				.ignoringAntMatchers("/project/contract/change/api/ins.do")
				.ignoringAntMatchers("/sign/sso.do")
				.ignoringAntMatchers("/api/get/text/editor.do")
				.ignoringAntMatchers("/project/contract/cancel/api/upd.do")
				.ignoringAntMatchers("/getCsrfToken.do")
				.ignoringAntMatchers("/s/i/g/n/l/o/g/i/n/t/e/s/t.do")
				.ignoringAntMatchers("/s/i/g/n/l/o/g/i/n.do")
				.ignoringAntMatchers("/cmmn/file/api/**")
				.ignoringAntMatchers("/sendMailTest.do")
				.ignoringAntMatchers("/run/scheduler/manually.do")
				.ignoringAntMatchers("/sign/register/help.do")
				.ignoringAntMatchers("/pdf/manual/public/**")
				.ignoringAntMatchers("/security/sel.do")
				.ignoringAntMatchers("/popup/referee/manager/lst.do");

        /**
         * 로그아웃 처리
         */
    	http.logout()
        	.logoutRequestMatcher(new AntPathRequestMatcher("/sign/logout.do"))
        	.logoutSuccessHandler(customLogoutSuccessHandler())
        	.deleteCookies("JSESSIONID")
        	.invalidateHttpSession(true);

        // 403 예외처리 핸들링
        http.exceptionHandling().accessDeniedPage("/sign/denied.do");
        
	}

}
