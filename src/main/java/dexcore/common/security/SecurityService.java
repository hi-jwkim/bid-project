package dexcore.common.security;


import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import dexcore.member.dao.UserDAO;
import dexcore.member.vo.UserAuthVO;
import dexcore.member.vo.UserCompanyVO;
import dexcore.member.vo.UserInfoVO;
import dexcore.member.vo.UserRoleVO;
import dexcore.member.vo.UserVO;

@Service
public class SecurityService implements UserDetailsService{

	private UserVO userVO = null;

	@Autowired
	private UserDAO userDAO;

	public UserDetails loadUserByUsername(UserVO _userVO) throws UsernameNotFoundException {
		
		this.userVO = _userVO;
		
		return loadUserByUsername(_userVO.getUserId());
	}
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

		
		UserInfoVO userInfoVO	= new UserInfoVO();

		/**
		 * 사용자 ROLE 정보 조회
		 */
		UserRoleVO userRoleVO = new UserRoleVO();
		userRoleVO.setUserKey(userVO.getUserKey());

		List<UserRoleVO> userRoleLst = null;

		if(StringUtils.defaultString(this.userVO.getStaff()).equals("Y")) {
			userRoleLst = new ArrayList<UserRoleVO>();
			userRoleVO.setRoleCd(this.userVO.getStaffRole());	
			userRoleLst.add(userRoleVO);
		}else {
			userRoleLst = userDAO.userRoleLst(userRoleVO);
		}
		
		int userRoleSize = userRoleLst.size(); 
		if(userRoleSize > 0) {
			userRoleVO	= new UserRoleVO();
			String[] roles = new String[userRoleSize];
			for(int i=0;i<userRoleLst.size();i++) {
				userRoleVO = userRoleLst.get(i); 
				roles[i] = userRoleVO.getRoleCd();
			}
			userInfoVO.setArrUserRole(roles);
		}
		
		/**
		 * 관리자 및 사용자 존재 유무 확인
		 */
		if(StringUtils.defaultString(this.userVO.getStaff()).equals("Y")) {
			// 본사 직원
			UserAuthVO userAuthVO = new UserAuthVO();
			userAuthVO.setUserId(this.userVO.getUserId());
			UserAuthVO userAuthSel = userDAO.userAuthSel(userAuthVO);
			if(userAuthSel!=null) {
				userInfoVO.setUsernm(userAuthSel.getUserName());
				userInfoVO.setUno(userAuthSel.getUno());
				userInfoVO.setTel(userAuthSel.getTel());
				userInfoVO.setEmail(userAuthSel.getEmail());
			}
			
		}else {
			// 협력업체
			UserCompanyVO userCompanyVO = new UserCompanyVO();
			userCompanyVO.setUserKey(this.userVO.getUserKey());
			UserCompanyVO userCompanySel = userDAO.userCompanySel(userCompanyVO);
			if(userCompanySel != null) {
				userInfoVO.setUsernm(userCompanySel.getCompanyKor());
				userInfoVO.setCno(userCompanySel.getCno());
			}

		}
		
		userInfoVO.setUserKey(userVO.getUserKey());
		userInfoVO.setUserId(username);
		
		return new SecurityUser(userVO, userRoleLst, userInfoVO);
	}
	
}