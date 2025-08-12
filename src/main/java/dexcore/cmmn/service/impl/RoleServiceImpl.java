package dexcore.cmmn.service.impl;

import java.util.List;

import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import dexcore.cmmn.dao.MenuRoleDAO;
import dexcore.cmmn.dao.RoleDAO;
import dexcore.cmmn.service.RoleService;
import dexcore.cmmn.vo.MenuRoleVO;
import dexcore.cmmn.vo.RoleVO;
import dexcore.common.util.SecurityUtil;
import dexcore.member.dao.UserDAO;
import dexcore.member.vo.UserRoleVO;

@Service("roleService")
public class RoleServiceImpl  extends EgovAbstractServiceImpl implements RoleService{	

	@Autowired
	private MenuRoleDAO menuRoleDAO;

	@Autowired
	private RoleDAO roleDAO;

	@Autowired
	private UserDAO userDAO;
	
	@Override
	public List<RoleVO> roleLst(RoleVO _roleVO){
		return roleDAO.roleLst(_roleVO);
	}
	
	@Override
	public RoleVO roleSel(RoleVO _roleVO){
		return roleDAO.roleSel(_roleVO);
	}
	
	@Override
	public int roleIns(RoleVO _roleVO){
		_roleVO.setRoleKey(SecurityUtil.getUuid());
		return roleDAO.roleIns(_roleVO);
	}
	
	@Override
	public int roleCnt(RoleVO _roleVO){
		return roleDAO.roleCnt(_roleVO);
	}
	
	@Override
	public int roleUpd(RoleVO _roleVO){
		return roleDAO.roleUpd(_roleVO);
	}
	
	@Override
	public int roleDel(RoleVO _roleVO){
		
		/**
		 * Role 삭제시, Role과 관련된 테이블에 데이터 삭제
		 */

		int result = 0;
		
		RoleVO roleSel = roleDAO.roleSel(_roleVO);
		
		MenuRoleVO menuRoleVO = new MenuRoleVO();
		UserRoleVO userRoleVO = new UserRoleVO();
		
		menuRoleVO.setRoleCd(roleSel.getRoleCd());
		userRoleVO.setRoleCd(roleSel.getRoleCd());
		
		result += menuRoleDAO.menuRoleCdDel(menuRoleVO);
		result += userDAO.userRoleCdDel(userRoleVO);
		result += roleDAO.roleDel(_roleVO);
		
		return result; 
	}
	
}
