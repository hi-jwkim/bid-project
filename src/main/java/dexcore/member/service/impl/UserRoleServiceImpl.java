package dexcore.member.service.impl;

import java.util.List;

import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import dexcore.member.dao.UserDAO;
import dexcore.member.service.UserRoleService;
import dexcore.member.vo.UserRoleVO;

	
@Service("userRoleService")
public class UserRoleServiceImpl extends EgovAbstractServiceImpl implements UserRoleService{
	
	
	@Autowired
	private UserDAO userDAO;
	
	@Override
	public List<UserRoleVO> userRoleLst(UserRoleVO _userRoleVO){
		return userDAO.userRoleLst(_userRoleVO);
	}
	
	@Override
	public int userRoleSave(UserRoleVO _userRoleVO){
		UserRoleVO userRoleSel = userDAO.userRoleSel(_userRoleVO);
		if(userRoleSel==null) {
			return userDAO.userRoleIns(_userRoleVO);
		}else {
			return userDAO.userRoleDel(_userRoleVO);
		}
	}
	
}
