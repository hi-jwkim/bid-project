package dexcore.common.security;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;

import dexcore.member.vo.UserInfoVO;
import dexcore.member.vo.UserRoleVO;
import dexcore.member.vo.UserVO;


public class SecurityUser extends User{

	private static final long serialVersionUID = -4193109686699772492L;
	private static final String ROLE_PREFIX = "ROLE_";
	private UserInfoVO userInfoVO;
	
	public SecurityUser(UserVO userVO, List<UserRoleVO> userRoleLst, UserInfoVO _userInfoVO) {
		super(userVO.getUserId(), userVO.getPasswd(), makeGrantedAuthority(userRoleLst));
		this.userInfoVO = _userInfoVO;
	}
	
	private static List<GrantedAuthority> makeGrantedAuthority(List<UserRoleVO> _userRoleLst){

		List<GrantedAuthority> list = new ArrayList<GrantedAuthority>();
		for(int i=0;i<_userRoleLst.size();i++) {
			list.add(new SimpleGrantedAuthority(ROLE_PREFIX + _userRoleLst.get(i).getRoleCd()));
		}
		
		return list;
	}
	
	public UserInfoVO getUserInfoVO() {
		return this.userInfoVO;
	}

}
