package dexcore.cmmn.service.impl;

import java.util.List;

import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import dexcore.cmmn.dao.MenuRoleDAO;
import dexcore.cmmn.service.MenuRoleMappingService;
import dexcore.cmmn.vo.MenuRoleMappingVO;

@Service("menuRoleMappingService")
public class MenuRoleMappingServiceImpl  extends EgovAbstractServiceImpl implements MenuRoleMappingService{

	@Autowired
	private MenuRoleDAO menuRoleDAO;

	@Override
	public List<MenuRoleMappingVO> menuRoleMappingLst(MenuRoleMappingVO _menuRoleMappingVO){
		return menuRoleDAO.menuRoleMappingLst(_menuRoleMappingVO);
	}
	
}
