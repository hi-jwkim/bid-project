package dexcore.cmmn.service.impl;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import dexcore.cmmn.dao.MenuRoleDAO;
import dexcore.cmmn.service.MenuRoleService;
import dexcore.cmmn.vo.MenuRoleVO;

@Service("menuRoleService")
public class MenuRoleServiceImpl  extends EgovAbstractServiceImpl implements MenuRoleService{

	@Autowired
	private MenuRoleDAO menuRoleDAO;

	@Override
	public List<MenuRoleVO> menuRoleLst(MenuRoleVO _menuRoleVO){
		return menuRoleDAO.menuRoleLst(_menuRoleVO);
	}
	
	@Override
	public int menuRoleCnt(MenuRoleVO _menuRoleVO){
		return menuRoleDAO.menuRoleCnt(_menuRoleVO);
	}
	
	@Override
	public int menuRoleSave(MenuRoleVO _menuRoleVO){

		int result = 0;
		if(StringUtils.isNotEmpty(_menuRoleVO.getRoleCd())) {
			result += menuRoleDAO.menuRoleCdDel(_menuRoleVO);
			if(_menuRoleVO.getArrUseYn()!=null) {
				MenuRoleVO menuRoleVO = null;
				for(int i=0;i<_menuRoleVO.getArrUseYn().length;i++) {
					menuRoleVO = new MenuRoleVO();
					menuRoleVO.setMenuId(_menuRoleVO.getArrUseYn()[i]);
					menuRoleVO.setRoleCd(_menuRoleVO.getRoleCd());
					menuRoleVO.setReguser(_menuRoleVO.getReguser());
					result += menuRoleDAO.menuRoleIns(menuRoleVO);
				}
			}
		}
		
		return result;
	}
}
