package dexcore.common.config.security.provider;

import java.util.HashMap;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;

import dexcore.common.security.SecurityService;
import dexcore.common.util.HttpUtil;
import dexcore.common.util.SecurityUtil;
import dexcore.member.service.UserAuthService;
import dexcore.member.service.UserService;
import dexcore.member.vo.UserAuthVO;
import dexcore.member.vo.UserVO;

public class CustomAuthenticationProvider implements AuthenticationProvider {

	@Autowired
	private SecurityService securityService;

	@Autowired
	private UserService userService;

	@Autowired
	private UserAuthService userAuthService;

	
	@Override
    public Authentication authenticate(Authentication _auth) throws AuthenticationException {
    	
    	UsernamePasswordAuthenticationToken token = (UsernamePasswordAuthenticationToken) _auth;
    	
    	boolean staffCheck = false;
    	String userId = token.getName();
        String passwd = (String) token.getCredentials();

        String[] user = userId.split("@_@");
        
    	if(user.length > 1) {
    		// 협력업체
    		staffCheck = true;
    		userId = user[0]; 
    	}
    	
        /**
         * 사용자 기본 정보 호출
         */
        
        UserVO userSel = null;
        
        if(staffCheck) {
        	
    		/**
    		 * 본사 직원 로그인 처리
    		 */
            UserAuthVO userAuthVO = new UserAuthVO();
            userAuthVO.setUserId(userId);

            UserAuthVO userAuthSel = userAuthService.userAuthSel(userAuthVO);

            if(userAuthSel!=null) {
            
            	if(user.length == 4) {
            		/**
            		 * SSO 로그인
            		 */
            		if(user[2].equals("sso")) {
	            		HashMap<String, Object> map = HttpUtil.sso(userId, user[3]);
	                    if(!String.valueOf(map.get("ResultType")).equals("Success")) {
	    		        	throw new BadCredentialsException("notMatchSsoFailed");
	                    }
            		}else {
            			throw new BadCredentialsException("notMatchSsoFailed");
            		}
            	}else {
			        if(!StringUtils.lowerCase(SecurityUtil.getSecurityMd5(passwd)).equals(userAuthSel.getUserPwd())) {
			        	/**
			        	 * 입력한 비번하고 저장된 비번이 같은지 비교, 틀린 경우 오류 처리
			        	 * 1. LoginHistory [실패] 저장
			        	 * 2. CustomLoginFailedHandler 호출
			        	 */
			        	throw new BadCredentialsException("notMatchPasswdFailed");
			        }
            	}

	        	userSel = new UserVO();
	        	userSel.setUserKey(String.valueOf(userAuthSel.getUno()));
	        	userSel.setUserId(userAuthSel.getUserId());
	        	userSel.setPasswd("X");
	        	
	        	userSel.setStaff("Y");
	        	if(userAuthSel.getAuth() == null) {
	        		// 일반직원
	            	userSel.setStaffRole("USER");
	        	}else {
	        		// 일반직원 외
	            	userSel.setStaffRole(userAuthSel.getAuth());
	        	}
	            
            }else {
            	throw new BadCredentialsException("notMatchUserFailed");
            }
    	}else {
        	/**
        	 * 본사직원 정보가 없을 경우 : 협력업체 로그인
        	 */
        	UserVO userVO	= new UserVO();
            userVO.setUserId(userId);
            
            userSel = userService.userSel(userVO);
        	
    		if(userSel==null) {
    			/**
    			 * 사용자 정보가 없을 경우 Exception 발생
    			 */
    			throw new BadCredentialsException("notMatchUserFailed");
    		}else {
    			
    			/**
    			 * 사용자 정보가 있을 경우, 로그인 실패 횟수 체크 [ 5회 이상은 잠김 ]
    			 */
    			if(userSel.getLoginFailedCnt() >= 5) {
    	        	throw new BadCredentialsException("loginNumberFailed");
    			}

    			/**
    	         * 여기서 아이디 및 패스워드 확인
    	         */
    	        if(!StringUtils.lowerCase(SecurityUtil.getSecurityMd5(passwd)).equals(userSel.getPasswd())) {
    		        /**
    		         * 로그인 실패 카운트 증가
    		         */
    	        	userService.userLoginFailedCntUpd(userSel);
    	        	throw new BadCredentialsException("notMatchPasswdFailed");
    	        }else {
    		        /**
    		         * 로그인 성공시 실패 횟수 초기화
    		         */
    	        	userService.userLoginFailedCntInitUpd(userSel);
    	        }
    	        
    		}
    		
    	}

        UserDetails userDetails = securityService.loadUserByUsername(userSel);
        
        return new UsernamePasswordAuthenticationToken(userDetails, userDetails.getPassword(), userDetails.getAuthorities());
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return authentication.equals(UsernamePasswordAuthenticationToken.class);
    }

}
