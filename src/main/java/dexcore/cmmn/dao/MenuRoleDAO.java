package dexcore.cmmn.dao;


import java.util.List;

import org.springframework.stereotype.Repository;

import dexcore.cmmn.vo.MenuRoleMappingVO;
import dexcore.cmmn.vo.MenuRoleVO;
import dexcore.common.dao.DefualtAbstractMapper;


@Repository("menuRoleDAO")
public class MenuRoleDAO extends DefualtAbstractMapper{

	public List<MenuRoleVO> menuRoleLst(MenuRoleVO _vo1){
		return selectList("MenuRoleDAO.menuRoleLst", _vo1);
	}

	public int menuRoleCnt(MenuRoleVO _vo1){
		return selectOne("MenuRoleDAO.menuRoleCnt", _vo1);
	}

	public int menuRoleIns(MenuRoleVO _vo1){
		return insert("MenuRoleDAO.menuRoleIns", _vo1);
	}
	
	public int menuRoleDel(MenuRoleVO _vo1){
		return delete("MenuRoleDAO.menuRoleDel", _vo1);
	}

	public int menuRoleCdDel(MenuRoleVO _vo1){
		return delete("MenuRoleDAO.menuRoleCdDel", _vo1);
	}

	
	public List<MenuRoleMappingVO> menuRoleMappingLst(MenuRoleMappingVO _vo1){
		return selectList("MenuRoleDAO.menuRoleMappingLst", _vo1);
	}
	
}